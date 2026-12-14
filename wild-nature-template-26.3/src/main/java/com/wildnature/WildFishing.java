package com.wildnature;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.entries.LootItem;

// добавляем наших рыб в обычный улов; у трески вес 60, у лосося 25
public class WildFishing {
	public static void initialize() {
		LootTableEvents.MODIFY.register((key, table, source, registries) -> {
			if (BuiltInLootTables.FISHING_FISH.equals(key)) {
				table.modifyPools(pool -> pool
						.add(LootItem.lootTableItem(fish("pike")).setWeight(14))
						.add(LootItem.lootTableItem(fish("perch")).setWeight(18))
						.add(LootItem.lootTableItem(fish("carp")).setWeight(18))
						.add(LootItem.lootTableItem(fish("catfish")).setWeight(10))
						.add(LootItem.lootTableItem(fish("tuna")).setWeight(6))
						.add(LootItem.lootTableItem(fish("sturgeon")).setWeight(4)));
			}
		});
	}

	private static Item fish(String name) {
		return BuiltInRegistries.ITEM.getValue(WildNature.id(name + "_meat"));
	}
}
