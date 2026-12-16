package com.wildnature.entity;

import com.wildnature.WildSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;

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
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.chicken.Chicken;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// Орёл: дикий охотится на кур, ручной летает за хозяином
public class EagleEntity extends TamableAnimal {
	private static final TagKey<Item> FOOD = TagKey.create(Registries.ITEM, WildNature.id("eagle_food"));

	public EagleEntity(EntityType<? extends TamableAnimal> type, Level level) {
		super(type, level);
		this.moveControl = new FlyingMoveControl(this, 10, false);
	}

	@Override
	protected PathNavigation createNavigation(Level level) {
		return new FlyingPathNavigation(this, level);
	}

	public static AttributeSupplier.Builder createEagleAttributes() {
		return Animal.createAnimalAttributes().add(Attributes.FALL_DAMAGE_MULTIPLIER, 0.0).add(Attributes.MOVEMENT_SPEED, 0.25)
				.add(Attributes.FLYING_SPEED, 0.6).add(Attributes.MAX_HEALTH, 20.0).add(Attributes.ATTACK_DAMAGE, 3.0).add(Attributes.FOLLOW_RANGE, 20.0);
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
		this.goalSelector.addGoal(7, new WaterAvoidingRandomFlyingGoal(this, 1.0));
		this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
		this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
		this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Chicken.class, true) {
			@Override
			public boolean canUse() {
				return !EagleEntity.this.isTame() && super.canUse();
			}
		});
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return WildSounds.EAGLE_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return WildSounds.EAGLE_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return WildSounds.EAGLE_HURT;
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
