package com.wildnature.client;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;

// Один рендер на всех: отличаются модель, текстура и размер
public class WildRenderer<T extends Mob> extends MobRenderer<T, LivingEntityRenderState, EntityModel<LivingEntityRenderState>> {
	private final Identifier texture;
	private final float size;

	public WildRenderer(EntityRendererProvider.Context context, EntityModel<LivingEntityRenderState> model, Identifier texture, float size) {
		super(context, model, 0.3F * size);
		this.texture = texture;
		this.size = size;
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new WildRenderState();
	}

	@Override
	public void extractRenderState(T entity, LivingEntityRenderState state, float partialTick) {
		super.extractRenderState(entity, state, partialTick);
		if (state instanceof WildRenderState wild && entity instanceof TamableAnimal pet) {
			wild.sitting = pet.isInSittingPose();
			wild.tamed = pet.isTame();
		}
		if (state instanceof WildRenderState wild && entity instanceof com.wildnature.entity.BrownBear bear) {
			wild.saddled = bear.isSaddled();
		}
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return this.texture;
	}

	@Override
	protected void scale(LivingEntityRenderState state, PoseStack poseStack) {
		float s = state.isBaby ? this.size * 0.5F : this.size;
		poseStack.scale(s, s, s);
	}
}
