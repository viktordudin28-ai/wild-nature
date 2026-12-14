package com.wildnature.client.model;

import com.wildnature.client.WildRenderState;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class RedPandaModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart tail;
	private final ModelPart collar;
	private final ModelPart body;
	private final ModelPart rightFrontLeg;
	private final ModelPart leftFrontLeg;
	private final ModelPart rightHindLeg;
	private final ModelPart leftHindLeg;

	public RedPandaModel(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.tail = root.getChild("tail");
		this.collar = this.head.getChild("collar");
		this.body = root.getChild("body");
		this.rightFrontLeg = root.getChild("right_front_leg");
		this.leftFrontLeg = root.getChild("left_front_leg");
		this.rightHindLeg = root.getChild("right_hind_leg");
		this.leftHindLeg = root.getChild("left_hind_leg");
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.collar.visible = state instanceof WildRenderState pet && pet.tamed;
		this.tail.yRot = Mth.sin(state.ageInTicks * 0.1F) * 0.25F;
		this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
		this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
		float step = Mth.cos(state.walkAnimationPos * 0.6F) * 1.1F * state.walkAnimationSpeed;
		this.rightFrontLeg.xRot = step;
		this.leftHindLeg.xRot = step;
		this.leftFrontLeg.xRot = -step;
		this.rightHindLeg.xRot = -step;
		if (state instanceof WildRenderState wild && wild.sitting) {
			// сидит: задние лапы вперед, зад опущен
			this.body.xRot = -0.4F;
			this.body.y += 3.0F;
			this.tail.xRot = -0.3F;
			this.rightHindLeg.xRot = -1.5F;
			this.leftHindLeg.xRot = -1.5F;
			this.rightHindLeg.y += 4.0F;
			this.leftHindLeg.y += 4.0F;
		}
	}
}
