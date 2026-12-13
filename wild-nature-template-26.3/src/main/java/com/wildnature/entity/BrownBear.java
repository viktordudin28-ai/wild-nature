package com.wildnature.entity;

import com.wildnature.ModContent;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.level.Level;

// Бурый медведь ведет себя как белый: нападает, защищая медвежат
public class BrownBear extends PolarBear {
	public BrownBear(EntityType<? extends PolarBear> type, Level level) {
		super(type, level);
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob partner) {
		return ModContent.BROWN_BEAR.create(level, EntitySpawnReason.BREEDING);
	}
}
