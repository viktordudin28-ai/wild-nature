package com.wildnature.client.model;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

// олень и лось: шея наклонена вперед, четыре ноги
public class HerdModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart rightFrontLeg;
	private final ModelPart leftFrontLeg;
	private final ModelPart rightHindLeg;
	private final ModelPart leftHindLeg;
	private final float neckTilt;

	public HerdModel(ModelPart root, float neckTilt) {
		super(root);
		this.head = root.getChild("head");
		this.rightFrontLeg = root.getChild("right_front_leg");
		this.leftFrontLeg = root.getChild("left_front_leg");
		this.rightHindLeg = root.getChild("right_hind_leg");
		this.leftHindLeg = root.getChild("left_hind_leg");
		this.neckTilt = neckTilt;
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
		this.head.xRot = this.neckTilt + state.xRot * Mth.DEG_TO_RAD;
		float step = Mth.cos(state.walkAnimationPos * 0.6F) * 1.0F * state.walkAnimationSpeed;
		this.rightFrontLeg.xRot = step;
		this.leftHindLeg.xRot = step;
		this.leftFrontLeg.xRot = -step;
		this.rightHindLeg.xRot = -step;
	}
}
