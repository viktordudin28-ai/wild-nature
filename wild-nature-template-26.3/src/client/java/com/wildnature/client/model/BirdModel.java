package com.wildnature.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class BirdModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart rightLeg;
	private final ModelPart leftLeg;
	private final ModelPart rightWing;
	private final ModelPart leftWing;

	public BirdModel(ModelPart root) {
		super(root);
		this.rightLeg = root.getChild("right_leg");
		this.leftLeg = root.getChild("left_leg");
		this.rightWing = root.getChild("right_wing");
		this.leftWing = root.getChild("left_wing");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		float step = Mth.cos(state.walkAnimationPos * 0.66F) * 1.4F * state.walkAnimationSpeed;
		this.rightLeg.xRot = step;
		this.leftLeg.xRot = -step;
		float flap = Math.min(1.0F, state.walkAnimationSpeed) * (0.6F + Mth.sin(state.ageInTicks * 1.3F) * 0.6F);
		this.rightWing.zRot = flap;
		this.leftWing.zRot = -flap;
	}
}
