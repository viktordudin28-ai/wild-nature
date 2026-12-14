package com.wildnature.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class SharkModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart jaw;
	private final ModelPart tail;

	public SharkModel(ModelPart root) {
		super(root);
		this.jaw = root.getChild("jaw");
		this.tail = root.getChild("tail");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.jaw.xRot = 0.5F + Mth.sin(state.ageInTicks * 0.15F) * 0.2F;
		this.tail.yRot = Mth.sin(state.ageInTicks * 0.3F) * 0.35F;
	}
}
