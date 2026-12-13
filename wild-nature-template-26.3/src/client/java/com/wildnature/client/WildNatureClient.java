package com.wildnature.client;

import com.wildnature.ModContent;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class WildNatureClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityRenderers.register(ModContent.BROWN_BEAR, BrownBearRenderer::new);
	}
}
