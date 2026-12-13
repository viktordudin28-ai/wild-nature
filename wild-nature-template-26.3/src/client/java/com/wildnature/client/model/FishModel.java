package com.wildnature.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class FishModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart tail;

	public FishModel(ModelPart root) {
		super(root);
		this.tail = root.getChild("tail");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.tail.yRot = Mth.sin(state.ageInTicks * 0.5F) * 0.4F;
	}
}
