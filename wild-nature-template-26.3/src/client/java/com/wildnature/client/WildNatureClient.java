package com.wildnature.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.wildnature.ModContent;
import com.wildnature.WildAnimals;
import com.wildnature.WildNature;
import com.wildnature.client.model.BirdModel;
import com.wildnature.client.model.FishModel;
import com.wildnature.client.model.WildLayers;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

public class WildNatureClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRenderers.register(ModContent.BROWN_BEAR, BrownBearRenderer::new);
		add(WildAnimals.DUCK, "duck", WildLayers::duck, BirdModel::new, 0.9F);
		add(WildAnimals.EAGLE, "eagle", WildLayers::eagle, BirdModel::new, 1.1F);
		add(WildAnimals.OWL, "owl", WildLayers::owl, BirdModel::new, 0.9F);
		add(WildAnimals.BULLFINCH, "bullfinch", WildLayers::bullfinch, BirdModel::new, 0.5F);
		add(WildAnimals.PIKE, "pike", WildLayers::pike, FishModel::new, 1.0F);
		add(WildAnimals.CATFISH, "catfish", WildLayers::catfish, FishModel::new, 1.2F);
		add(WildAnimals.PERCH, "perch", WildLayers::perch, FishModel::new, 0.8F);
		add(WildAnimals.CARP, "carp", WildLayers::carp, FishModel::new, 1.0F);
		add(WildAnimals.STURGEON, "sturgeon", WildLayers::sturgeon, FishModel::new, 1.3F);
		add(WildAnimals.TUNA, "tuna", WildLayers::tuna, FishModel::new, 1.4F);
		add(WildAnimals.SHARK, "shark", WildLayers::shark, FishModel::new, 1.8F);
	}

	private static <T extends Mob> void add(EntityType<T> type, String name, Supplier<LayerDefinition> mesh,
			Function<ModelPart, EntityModel<LivingEntityRenderState>> model, float size) {
		ModelLayerLocation layer = new ModelLayerLocation(WildNature.id(name), "main");
		ModelLayerRegistry.registerModelLayer(layer, mesh::get);
		EntityRenderers.register(type, context -> new WildRenderer<T>(context, model.apply(context.bakeLayer(layer)),
				WildNature.id("textures/entity/" + name + ".png"), size));
	}
}
