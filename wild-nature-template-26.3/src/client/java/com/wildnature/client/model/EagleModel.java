package com.wildnature.client.model;

import com.wildnature.client.WildRenderState;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class EagleModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart collar;
	private final ModelPart rightWing;
	private final ModelPart leftWing;
	private final ModelPart rightTip;
	private final ModelPart leftTip;
	private final ModelPart rightFolded;
	private final ModelPart leftFolded;
	private final ModelPart rightLeg;
	private final ModelPart leftLeg;

	public EagleModel(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.collar = this.head.getChild("collar");
		this.rightWing = root.getChild("right_wing");
		this.leftWing = root.getChild("left_wing");
		this.rightTip = this.rightWing.getChild("right_tip");
		this.leftTip = this.leftWing.getChild("left_tip");
		this.rightFolded = root.getChild("right_folded");
		this.leftFolded = root.getChild("left_folded");
		this.rightLeg = root.getChild("right_leg");
		this.leftLeg = root.getChild("left_leg");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.collar.visible = state instanceof WildRenderState pet && pet.tamed;
		this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
		this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
		// в движении крылья раскрыты и машут, на месте сложены
		boolean flying = state.walkAnimationSpeed > 0.15F;
		this.rightWing.visible = flying;
		this.leftWing.visible = flying;
		this.rightFolded.visible = !flying;
		this.leftFolded.visible = !flying;
		float flap = Mth.sin(state.ageInTicks * 0.7F) * 0.55F;
		this.rightWing.zRot = flap;
		this.leftWing.zRot = -flap;
		this.rightTip.zRot = flap * 0.6F;
		this.leftTip.zRot = -flap * 0.6F;
		float step = flying ? 0.0F : Mth.cos(state.walkAnimationPos * 0.66F) * 1.2F * state.walkAnimationSpeed;
		this.rightLeg.xRot = step;
		this.leftLeg.xRot = -step;
	}
}
