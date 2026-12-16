package com.wildnature.entity;

import com.wildnature.WildItems;
import com.wildnature.WildSounds;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

import com.wildnature.WildNature;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Бурый медведь: дикий защищает медвежат, ручной защищает хозяина
public class BrownBear extends TamableAnimal {
	private static final TagKey<Item> FOOD = TagKey.create(Registries.ITEM, WildNature.id("bear_food"));

	private static final EntityDataAccessor<Boolean> SADDLED = SynchedEntityData.defineId(BrownBear.class, EntityDataSerializers.BOOLEAN);
	// седло хранится в тегах сущности, они сохраняются вместе с миром
	private static final String SADDLE_TAG = "wn_saddled";

	public BrownBear(EntityType<? extends TamableAnimal> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createBearAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.ATTACK_DAMAGE, 6.0).add(Attributes.FOLLOW_RANGE, 20.0);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.3, true));
		this.goalSelector.addGoal(3, new BreedGoal(this, 1.0));
		this.goalSelector.addGoal(4, new TemptGoal(this, 1.1, this::isFood, false));
		this.goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.2, 8.0F, 2.0F));
		this.goalSelector.addGoal(6, new FollowParentGoal(this, 1.1));
		this.goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0));
		this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Player.class, true) {
			@Override
			public boolean canUse() {
				return !BrownBear.this.isTame() && !BrownBear.this.isBaby() && BrownBear.this.hasCubNearby() && super.canUse();
			}
		});
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(SADDLED, false);
	}

	public boolean isSaddled() {
		return this.entityData.get(SADDLED);
	}

	private void setSaddled(boolean saddled) {
		this.entityData.set(SADDLED, saddled);
		if (saddled) {
			this.addTag(SADDLE_TAG);
		} else {
			this.removeTag(SADDLE_TAG);
		}
	}

	// с седлом и рыбой в руке наездник ведет медведя туда, куда смотрит
	@Override
	public void tick() {
		super.tick();
		if (this.level().isClientSide()) {
			return;
		}
		if (this.tickCount % 10 == 0) {
			// removeTag сообщает, был ли тег, затем возвращаем его на место
			boolean tagged = this.removeTag(SADDLE_TAG);
			if (tagged) {
				this.addTag(SADDLE_TAG);
			}
			if (tagged != this.isSaddled()) {
				this.entityData.set(SADDLED, tagged);
			}
		}
		if (this.isSaddled() && this.isTame() && this.getFirstPassenger() instanceof Player rider) {
			this.getNavigation().stop();
			this.setYRot(rider.getYRot());
			this.yBodyRot = rider.getYRot();
			this.setYHeadRot(rider.getYRot());
			if (this.isFood(rider.getMainHandItem()) || this.isFood(rider.getOffhandItem())) {
				float yaw = rider.getYRot() * Mth.DEG_TO_RAD;
				double speed = this.getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.9;
				this.setDeltaMovement(-Mth.sin(yaw) * speed, this.getDeltaMovement().y, Mth.cos(yaw) * speed);
				if (this.horizontalCollision) {
					this.getJumpControl().jump();
				}
			}
		}
	}

	@Override
	public void die(DamageSource source) {
		if (!this.level().isClientSide() && this.isSaddled()) {
			this.level().addFreshEntity(new ItemEntity(this.level(), this.getX(), this.getY() + 0.5, this.getZ(), new ItemStack(WildItems.BEAR_SADDLE)));
		}
		super.die(source);
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return WildSounds.BEAR_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return WildSounds.BEAR_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return WildSounds.BEAR_DEATH;
	}

	private boolean hasCubNearby() {
		return !this.level().getEntitiesOfClass(BrownBear.class, this.getBoundingBox().inflate(8.0, 4.0, 8.0), BrownBear::isBaby).isEmpty();
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(FOOD);
	}

	// дикого кормим, чтобы приручить; своего лечим, разводим или сажаем
	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (this.level().isClientSide()) {
			return this.isFood(stack) || this.isOwnedBy(player) ? InteractionResult.SUCCESS : InteractionResult.PASS;
		}
		if (!this.isTame()) {
			if (this.isFood(stack) && !this.isBaby()) {
				stack.consume(1, player);
				if (this.random.nextInt(3) == 0) {
					this.tame(player);
					this.setTarget(null);
					this.getNavigation().stop();
					this.setOrderedToSit(true);
					this.level().broadcastEntityEvent(this, (byte) 7);
				} else {
					this.level().broadcastEntityEvent(this, (byte) 6);
				}
				return InteractionResult.SUCCESS;
			}
			return super.mobInteract(player, hand);
		}
		if (this.isOwnedBy(player) && !this.isBaby()) {
			if (!this.isSaddled() && stack.is(WildItems.BEAR_SADDLE)) {
				stack.consume(1, player);
				this.setSaddled(true);
				return InteractionResult.SUCCESS;
			}
			if (this.isSaddled() && !player.isShiftKeyDown() && !this.isFood(stack)) {
				this.setOrderedToSit(false);
				this.setInSittingPose(false);
				player.startRiding(this);
				return InteractionResult.SUCCESS;
			}
		}
		if (this.isFood(stack) && this.getHealth() < this.getMaxHealth()) {
			stack.consume(1, player);
			this.heal(6.0F);
			return InteractionResult.SUCCESS;
		}
		InteractionResult result = super.mobInteract(player, hand);
		if (!result.consumesAction() && this.isOwnedBy(player)) {
			this.setOrderedToSit(!this.isOrderedToSit());
			this.getNavigation().stop();
			this.setTarget(null);
			return InteractionResult.SUCCESS;
		}
		return result;
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
		AgeableMob baby = (AgeableMob) this.getType().create(level, EntitySpawnReason.BREEDING);
		if (baby instanceof TamableAnimal pet && this.getOwner() instanceof Player owner) {
			pet.tame(owner);
		}
		return baby;
	}
}
