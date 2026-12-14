package com.wildnature.client.model;

import com.wildnature.client.WildRenderState;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

// сова с ошейником
public class OwlModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart collar;
	private final ModelPart rightWing;
	private final ModelPart leftWing;
	private final ModelPart rightLeg;
	private final ModelPart leftLeg;

	public OwlModel(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.collar = this.head.getChild("collar");
		this.rightWing = root.getChild("right_wing");
		this.leftWing = root.getChild("left_wing");
		this.rightLeg = root.getChild("right_leg");
		this.leftLeg = root.getChild("left_leg");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.collar.visible = state instanceof WildRenderState pet && pet.tamed;
		this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
		this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
		float step = Mth.cos(state.walkAnimationPos * 0.66F) * 1.3F * state.walkAnimationSpeed;
		this.rightLeg.xRot = step;
		this.leftLeg.xRot = -step;
		float flap = Math.min(1.0F, state.walkAnimationSpeed * 2.0F) * (0.9F + Mth.sin(state.ageInTicks * 1.4F) * 0.8F);
		this.rightWing.zRot = flap;
		this.leftWing.zRot = -flap;
	}
}
