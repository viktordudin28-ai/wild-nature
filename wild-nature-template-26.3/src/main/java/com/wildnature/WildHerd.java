package com.wildnature;

import com.wildnature.entity.DeerEntity;
import com.wildnature.entity.MooseEntity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;

public class WildHerd {
	public static final EntityType<DeerEntity> DEER = WildAnimals.entity("deer", DeerEntity::new, MobCategory.CREATURE, 0.9F, 1.4F);
	public static final EntityType<MooseEntity> MOOSE = WildAnimals.entity("moose", MooseEntity::new, MobCategory.CREATURE, 1.4F, 2.0F);

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(DEER, DeerEntity.createDeerAttributes());
		SpawnPlacements.register(DEER, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_TAIGA)), MobCategory.CREATURE, DEER, 10, 2, 4);
		WildAnimals.food("deer", DEER, 4, 9);

		FabricDefaultAttributeRegistry.register(MOOSE, MooseEntity.createMooseAttributes());
		SpawnPlacements.register(MOOSE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
		BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_TAIGA), MobCategory.CREATURE, MOOSE, 6, 1, 2);
		WildAnimals.food("moose", MOOSE, 6, 12);
	}
}
