package com.wildnature;

import java.util.function.Function;

import com.wildnature.item.DuckEggItem;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class WildItems {
	public static final Item DUCK_EGG = register("duck_egg", key -> new DuckEggItem(new Item.Properties().stacksTo(16).setId(key)));
	public static final Item BEAR_SADDLE = register("bear_saddle", key -> new Item(new Item.Properties().stacksTo(1).setId(key)));

	private static Item register(String name, Function<ResourceKey<Item>, Item> factory) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, WildNature.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(key));
	}

	public static void initialize() {
		WildTab.ITEMS.add(DUCK_EGG);
		WildTab.ITEMS.add(BEAR_SADDLE);
	}
}
