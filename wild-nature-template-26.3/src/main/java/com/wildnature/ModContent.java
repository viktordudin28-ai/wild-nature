package com.wildnature;

import java.util.function.Function;

import com.wildnature.entity.BrownBear;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class ModContent {
	private static final ResourceKey<EntityType<?>> BROWN_BEAR_KEY =
			ResourceKey.create(Registries.ENTITY_TYPE, WildNature.id("brown_bear"));

	public static final EntityType<BrownBear> BROWN_BEAR = Registry.register(
			BuiltInRegistries.ENTITY_TYPE, BROWN_BEAR_KEY,
			EntityType.Builder.of(BrownBear::new, MobCategory.CREATURE).sized(1.4F, 1.4F).build(BROWN_BEAR_KEY));

	public static final Item BEAR_MEAT = item("bear_meat", Item::new,
			new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.3F).build()));

	public static final Item COOKED_BEAR_MEAT = item("cooked_bear_meat", Item::new,
			new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationModifier(0.8F).build()));

	public static final Item BROWN_BEAR_SPAWN_EGG = item("brown_bear_spawn_egg", SpawnEggItem::new,
			new Item.Properties().spawnEgg(BROWN_BEAR));

	private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, WildNature.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(BROWN_BEAR, BrownBear.createAttributes());

		// Спавн в лесах и тайге: вес 8, группами по 1-2
		SpawnPlacements.register(BROWN_BEAR, SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_TAIGA).or(BiomeSelectors.tag(BiomeTags.IS_FOREST)),
				MobCategory.CREATURE, BROWN_BEAR, 8, 1, 2);

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tab -> {
			tab.accept(BEAR_MEAT);
			tab.accept(COOKED_BEAR_MEAT);
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(tab -> tab.accept(BROWN_BEAR_SPAWN_EGG));
	}
}
