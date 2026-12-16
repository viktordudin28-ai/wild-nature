package com.wildnature.client;

import java.util.function.Function;
import java.util.function.Supplier;

import com.wildnature.ModContent;
import com.wildnature.WildAnimals;
import com.wildnature.WildNature;
import com.wildnature.WildHerd;
import com.wildnature.WildPanda;
import com.wildnature.client.model.HerdLayers;
import com.wildnature.client.model.HerdModel;
import com.wildnature.client.model.OwlModel;
import com.wildnature.client.model.RedPandaModel;
import com.wildnature.client.model.BearModel;
import com.wildnature.client.model.BigLayers;
import com.wildnature.client.model.EagleModel;
import com.wildnature.client.model.SharkModel;
import com.wildnature.client.model.FishModel;
import com.wildnature.client.model.FlyerModel;
import com.wildnature.client.model.MoreLayers;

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
		add(WildHerd.DEER, "deer", HerdLayers::deer, root -> new HerdModel(root, 0.85F), 0.85F);
		add(WildHerd.MOOSE, "moose", HerdLayers::moose, root -> new HerdModel(root, 0.75F), 1.0F);
		add(WildPanda.RED_PANDA, "red_panda", MoreLayers::red_panda, RedPandaModel::new, 0.45F);
		add(ModContent.BROWN_BEAR, "brown_bear", BigLayers::bear, BearModel::new, 1.15F);
		add(WildAnimals.DUCK, "duck", MoreLayers::duck, FlyerModel::new, 0.45F);
		add(WildAnimals.EAGLE, "eagle", BigLayers::eagle, EagleModel::new, 1.0F);
		add(WildAnimals.OWL, "owl", MoreLayers::owl, OwlModel::new, 0.45F);
		add(WildAnimals.BULLFINCH, "bullfinch", MoreLayers::bullfinch, FlyerModel::new, 0.25F);
		add(WildAnimals.PIKE, "pike", MoreLayers::pike, FishModel::new, 0.5F);
		add(WildAnimals.CATFISH, "catfish", MoreLayers::catfish, FishModel::new, 0.6F);
		add(WildAnimals.PERCH, "perch", MoreLayers::perch, FishModel::new, 0.4F);
		add(WildAnimals.CARP, "carp", MoreLayers::carp, FishModel::new, 0.5F);
		add(WildAnimals.STURGEON, "sturgeon", MoreLayers::sturgeon, FishModel::new, 0.65F);
		add(WildAnimals.TUNA, "tuna", MoreLayers::tuna, FishModel::new, 0.7F);
		add(WildAnimals.SHARK, "shark", BigLayers::shark, SharkModel::new, 1.3F);
	}

	private static <T extends Mob> void add(EntityType<T> type, String name, Supplier<LayerDefinition> mesh,
			Function<ModelPart, EntityModel<LivingEntityRenderState>> model, float size) {
		ModelLayerLocation layer = new ModelLayerLocation(WildNature.id(name), "main");
		ModelLayerRegistry.registerModelLayer(layer, mesh::get);
		EntityRenderers.register(type, context -> new WildRenderer<T>(context, model.apply(context.bakeLayer(layer)),
				WildNature.id("textures/entity/" + name + ".png"), size));
	}
}
