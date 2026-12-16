package com.wildnature.item;

import com.wildnature.WildAnimals;
import com.wildnature.entity.DuckEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

// Утиное яйцо: клик по земле, и вылупляется утёнок
public class DuckEggItem extends Item {
	public DuckEggItem(Item.Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		if (!(level instanceof ServerLevel server)) {
			return InteractionResult.SUCCESS;
		}
		BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
		DuckEntity duck = WildAnimals.DUCK.create(server, EntitySpawnReason.BREEDING);
		if (duck == null) {
			return InteractionResult.FAIL;
		}
		duck.setAge(-24000);
		duck.setPos(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
		server.addFreshEntity(duck);
		context.getItemInHand().shrink(1);
		return InteractionResult.SUCCESS;
	}
}
