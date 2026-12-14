package com.wildnature.entity;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.Cod;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

// Акула нападает на игроков и время от времени охотится на рыб
public class SharkEntity extends Cod {
	private int nextHunt;

	public SharkEntity(EntityType<? extends Cod> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createSharkAttributes() {
		return AbstractFish.createAttributes().add(Attributes.MAX_HEALTH, 30.0).add(Attributes.ATTACK_DAMAGE, 5.0)
				.add(Attributes.MOVEMENT_SPEED, 1.6).add(Attributes.FOLLOW_RANGE, 20.0);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.6, true));
		this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1.2, 40));
		this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, WildFishEntity.class, true) {
			@Override
			public boolean canUse() {
				return SharkEntity.this.tickCount >= SharkEntity.this.nextHunt && super.canUse();
			}

			@Override
			public void stop() {
				super.stop();
				SharkEntity.this.nextHunt = SharkEntity.this.tickCount + 600; // отдых 30 секунд после охоты
			}
		});
	}

	// в ведро не ловится, чтобы не превращаться в треску
	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		return InteractionResult.PASS;
	}
}
