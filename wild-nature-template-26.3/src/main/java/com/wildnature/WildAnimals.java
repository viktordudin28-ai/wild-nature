package com.wildnature;

import com.wildnature.entity.DuckEntity;
import com.wildnature.entity.EagleEntity;
import com.wildnature.entity.SharkEntity;
import com.wildnature.entity.SmallBirdEntity;
import com.wildnature.entity.WildFishEntity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class WildAnimals {
	public static final EntityType<DuckEntity> DUCK = entity("duck", DuckEntity::new, MobCategory.CREATURE, 0.6F, 0.7F);

	public static final EntityType<EagleEntity> EAGLE = entity("eagle", EagleEntity::new, MobCategory.CREATURE, 0.8F, 0.9F);

	public static final EntityType<SmallBirdEntity> OWL = entity("owl", SmallBirdEntity::new, MobCategory.CREATURE, 0.6F, 0.8F);

	public static final EntityType<SmallBirdEntity> BULLFINCH = entity("bullfinch", SmallBirdEntity::new, MobCategory.CREATURE, 0.35F, 0.4F);

	public static final EntityType<WildFishEntity> PIKE = entity("pike", WildFishEntity::new, MobCategory.WATER_AMBIENT, 0.7F, 0.4F);

	public static final EntityType<WildFishEntity> CATFISH = entity("catfish", WildFishEntity::new, MobCategory.WATER_AMBIENT, 0.8F, 0.5F);

	public static final EntityType<WildFishEntity> PERCH = entity("perch", WildFishEntity::new, MobCategory.WATER_AMBIENT, 0.45F, 0.35F);

	public static final EntityType<WildFishEntity> CARP = entity("carp", WildFishEntity::new, MobCategory.WATER_AMBIENT, 0.6F, 0.45F);

	public static final EntityType<WildFishEntity> STURGEON = entity("sturgeon", WildFishEntity::new, MobCategory.WATER_AMBIENT, 0.9F, 0.5F);

	public static final EntityType<WildFishEntity> TUNA = entity("tuna", WildFishEntity::new, MobCategory.WATER_AMBIENT, 1.0F, 0.8F);

	public static final EntityType<SharkEntity> SHARK = entity("shark", SharkEntity::new, MobCategory.WATER_CREATURE, 1.6F, 1.0F);

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(DUCK, DuckEntity.createDuckAttributes());
		SpawnPlacements.register(DUCK, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_RIVER).or(BiomeSelectors.includeByKey(Biomes.SWAMP)), MobCategory.CREATURE, DUCK, 8, 1, 3);
		food("duck", DUCK, 2, 6);
		FabricDefaultAttributeRegistry.register(EAGLE, EagleEntity.createEagleAttributes());
		SpawnPlacements.register(EAGLE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_MOUNTAIN), MobCategory.CREATURE, EAGLE, 6, 1, 1);
		food("eagle", EAGLE, 3, 7);
		FabricDefaultAttributeRegistry.register(OWL, SmallBirdEntity.createSmallBirdAttributes());
		SpawnPlacements.register(OWL, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.DARK_FOREST, Biomes.FOREST), MobCategory.CREATURE, OWL, 6, 1, 2);
		food("owl", OWL, 2, 5);
		FabricDefaultAttributeRegistry.register(BULLFINCH, SmallBirdEntity.createSmallBirdAttributes());
		SpawnPlacements.register(BULLFINCH, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY), MobCategory.CREATURE, BULLFINCH, 8, 1, 3);
		food("bullfinch", BULLFINCH, 1, 3);
		FabricDefaultAttributeRegistry.register(PIKE, WildFishEntity.createFishAttributes(6.0));
		SpawnPlacements.register(PIKE, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_RIVER), MobCategory.WATER_AMBIENT, PIKE, 6, 1, 3);
		food("pike", PIKE, 2, 6);
		FabricDefaultAttributeRegistry.register(CATFISH, WildFishEntity.createFishAttributes(10.0));
		SpawnPlacements.register(CATFISH, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.SWAMP, Biomes.RIVER), MobCategory.WATER_AMBIENT, CATFISH, 6, 1, 3);
		food("catfish", CATFISH, 3, 7);
		FabricDefaultAttributeRegistry.register(PERCH, WildFishEntity.createFishAttributes(4.0));
		SpawnPlacements.register(PERCH, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_RIVER), MobCategory.WATER_AMBIENT, PERCH, 6, 1, 3);
		food("perch", PERCH, 2, 5);
		FabricDefaultAttributeRegistry.register(CARP, WildFishEntity.createFishAttributes(6.0));
		SpawnPlacements.register(CARP, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER, Biomes.SWAMP), MobCategory.WATER_AMBIENT, CARP, 6, 1, 3);
		food("carp", CARP, 2, 6);
		FabricDefaultAttributeRegistry.register(STURGEON, WildFishEntity.createFishAttributes(14.0));
		SpawnPlacements.register(STURGEON, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_RIVER), MobCategory.WATER_AMBIENT, STURGEON, 6, 1, 3);
		food("sturgeon", STURGEON, 3, 8);
		FabricDefaultAttributeRegistry.register(TUNA, WildFishEntity.createFishAttributes(16.0));
		SpawnPlacements.register(TUNA, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.WARM_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN), MobCategory.WATER_AMBIENT, TUNA, 6, 1, 3);
		food("tuna", TUNA, 4, 10);
		FabricDefaultAttributeRegistry.register(SHARK, SharkEntity.createSharkAttributes());
		SpawnPlacements.register(SHARK, SpawnPlacementTypes.IN_WATER, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, WildAnimals::inWater);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OCEAN).or(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN)), MobCategory.WATER_CREATURE, SHARK, 1, 1, 1);
		food("shark", SHARK, 4, 9);
	}

	private static <T extends Mob> EntityType<T> entity(String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, WildNature.id(name));
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, EntityType.Builder.of(factory, category).sized(width, height).build(key));
	}

	private static <T extends Mob> boolean inWater(EntityType<T> type, LevelAccessor level, EntitySpawnReason reason, BlockPos pos, RandomSource random) {
		return level.getFluidState(pos).is(FluidTags.WATER) && level.getFluidState(pos.above()).is(FluidTags.WATER);
	}

	// сырое и жареное мясо и яйцо призыва для одного животного
	private static void food(String name, EntityType<? extends Mob> type, int raw, int cooked) {
		Item meat = item(name + "_meat", new Item.Properties().food(new FoodProperties.Builder().nutrition(raw).saturationModifier(0.3F).build()));
		Item fried = item("cooked_" + name + "_meat", new Item.Properties().food(new FoodProperties.Builder().nutrition(cooked).saturationModifier(0.7F).build()));
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, WildNature.id(name + "_spawn_egg"));
		Item egg = Registry.register(BuiltInRegistries.ITEM, key, new SpawnEggItem(new Item.Properties().spawnEgg(type).setId(key)));
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(tab -> {
			tab.accept(meat);
			tab.accept(fried);
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(tab -> tab.accept(egg));
	}

	private static Item item(String name, Item.Properties properties) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, WildNature.id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
	}
}
