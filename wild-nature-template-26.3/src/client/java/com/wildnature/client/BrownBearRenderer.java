package com.wildnature.client;

import com.wildnature.WildNature;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.PolarBearRenderer;
import net.minecraft.client.renderer.entity.state.PolarBearRenderState;
import net.minecraft.resources.Identifier;

public class BrownBearRenderer extends PolarBearRenderer {
	private static final Identifier TEXTURE = WildNature.id("textures/entity/brown_bear.png");

	public BrownBearRenderer(EntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	public Identifier getTextureLocation(PolarBearRenderState state) {
		return TEXTURE;
	}
}
