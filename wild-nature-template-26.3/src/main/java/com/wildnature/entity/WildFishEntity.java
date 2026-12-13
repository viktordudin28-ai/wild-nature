package com.wildnature.entity;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.Cod;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class WildFishEntity extends Cod {
	public WildFishEntity(EntityType<? extends Cod> type, Level level) {
		super(type, level);
	}

	public static AttributeSupplier.Builder createFishAttributes(double health) {
		return AbstractFish.createAttributes().add(Attributes.MAX_HEALTH, health);
	}

	// в ведро не ловится, чтобы не превращаться в треску
	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		return InteractionResult.PASS;
	}
}
