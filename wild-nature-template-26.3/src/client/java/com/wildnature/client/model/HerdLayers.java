package com.wildnature.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class HerdLayers {
	public static LayerDefinition deer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4F, -5F, -8F, 8F, 10F, 7F)
				.texOffs(30, 0).addBox(-3F, -4F, -1F, 6F, 8F, 6F)
				.texOffs(54, 0).addBox(-3F, -5F, 5F, 6F, 9F, 4F),
				PartPose.offsetAndRotation(0F, 9F, 0F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(74, 0).addBox(-3F, -3F, -3F, 6F, 5F, 6F)
				.texOffs(98, 0).addBox(-2F, -9F, -2F, 4F, 7F, 4F),
				PartPose.offsetAndRotation(0F, 4F, -7F, 0.85F, 0F, 0F));
		PartDefinition p_skull = p_head.addOrReplaceChild("skull", CubeListBuilder.create()
				.texOffs(114, 0).addBox(-3F, -3F, -3F, 6F, 6F, 6F)
				.texOffs(138, 0).addBox(-2F, -1F, -8F, 4F, 4F, 5F)
				.texOffs(156, 0).addBox(-1F, -1F, -9F, 2F, 2F, 1F)
				.texOffs(162, 0).addBox(-1.5F, 3F, -7F, 3F, 1F, 4F)
				.texOffs(176, 0).addBox(-3F, -8F, -1F, 2F, 5F, 2F)
				.texOffs(184, 0).addBox(-4F, -12F, -1F, 2F, 5F, 2F)
				.texOffs(192, 0).addBox(-5F, -16F, -1F, 2F, 4F, 2F)
				.texOffs(200, 0).addBox(-3F, -8F, -5F, 2F, 2F, 4F)
				.texOffs(212, 0).addBox(-3F, -11F, -5F, 2F, 3F, 2F)
				.texOffs(220, 0).addBox(-7F, -14F, -1F, 2F, 5F, 2F)
				.texOffs(228, 0).addBox(-4F, -12F, 1F, 2F, 2F, 3F)
				.texOffs(238, 0).addBox(1F, -8F, -1F, 2F, 5F, 2F)
				.texOffs(246, 0).addBox(2F, -12F, -1F, 2F, 5F, 2F)
				.texOffs(0, 17).addBox(3F, -16F, -1F, 2F, 4F, 2F)
				.texOffs(8, 17).addBox(1F, -8F, -5F, 2F, 2F, 4F)
				.texOffs(20, 17).addBox(1F, -11F, -5F, 2F, 3F, 2F)
				.texOffs(28, 17).addBox(5F, -14F, -1F, 2F, 5F, 2F)
				.texOffs(36, 17).addBox(2F, -12F, 1F, 2F, 2F, 3F),
				PartPose.offsetAndRotation(0F, -9F, 0F, -0.85F, 0F, 0F));
		PartDefinition p_ear_r = p_skull.addOrReplaceChild("ear_r", CubeListBuilder.create()
				.texOffs(46, 17).addBox(-4F, -1F, -1F, 4F, 1F, 3F),
				PartPose.offsetAndRotation(-3F, -3F, 1F, 0F, 0F, -0.7F));
		PartDefinition p_ear_l = p_skull.addOrReplaceChild("ear_l", CubeListBuilder.create()
				.texOffs(60, 17).addBox(0F, -1F, -1F, 4F, 1F, 3F),
				PartPose.offsetAndRotation(3F, -3F, 1F, 0F, 0F, 0.7F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(74, 17).addBox(-2F, 0F, -0.5F, 4F, 4F, 2F),
				PartPose.offsetAndRotation(0F, 5F, 9F, 0.5F, 0F, 0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(86, 17).addBox(-2F, 0F, -2F, 4F, 5F, 4F)
				.texOffs(102, 17).addBox(-1.5F, 5F, -1.5F, 3F, 4F, 3F)
				.texOffs(114, 17).addBox(-1.5F, 9F, -1.5F, 3F, 2F, 3F),
				PartPose.offsetAndRotation(-2.5F, 13F, -5.5F, 0F, 0F, 0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(126, 17).addBox(-2F, 0F, -2F, 4F, 5F, 4F)
				.texOffs(142, 17).addBox(-1.5F, 5F, -1.5F, 3F, 4F, 3F)
				.texOffs(154, 17).addBox(-1.5F, 9F, -1.5F, 3F, 2F, 3F),
				PartPose.offsetAndRotation(2.5F, 13F, -5.5F, 0F, 0F, 0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(166, 17).addBox(-2F, 0F, -2F, 4F, 5F, 4F)
				.texOffs(182, 17).addBox(-1.5F, 5F, -1.5F, 3F, 4F, 3F)
				.texOffs(194, 17).addBox(-1.5F, 9F, -1.5F, 3F, 2F, 3F),
				PartPose.offsetAndRotation(-2.5F, 13F, 6.0F, 0F, 0F, 0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(206, 17).addBox(-2F, 0F, -2F, 4F, 5F, 4F)
				.texOffs(222, 17).addBox(-1.5F, 5F, -1.5F, 3F, 4F, 3F)
				.texOffs(234, 17).addBox(-1.5F, 9F, -1.5F, 3F, 2F, 3F),
				PartPose.offsetAndRotation(2.5F, 13F, 6.0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition moose() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5F, -6F, -10F, 10F, 13F, 9F)
				.texOffs(38, 0).addBox(-4F, -4F, -1F, 8F, 10F, 10F)
				.texOffs(74, 0).addBox(-4F, -9F, -9F, 8F, 3F, 7F),
				PartPose.offsetAndRotation(0F, 2F, 0F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(104, 0).addBox(-4F, -4F, -4F, 8F, 8F, 8F)
				.texOffs(136, 0).addBox(-3F, -9F, -3F, 6F, 6F, 6F),
				PartPose.offsetAndRotation(0F, -4F, -10F, 0.75F, 0F, 0F));
		PartDefinition p_skull = p_head.addOrReplaceChild("skull", CubeListBuilder.create()
				.texOffs(160, 0).addBox(-4F, -4F, -4F, 8F, 7F, 7F)
				.texOffs(190, 0).addBox(-2.5F, -1F, -11F, 5F, 5F, 7F)
				.texOffs(214, 0).addBox(-3.5F, 0F, -13F, 7F, 5F, 2F)
				.texOffs(232, 0).addBox(-2F, 4F, -11F, 4F, 1F, 7F)
				.texOffs(0, 22).addBox(-6F, -7F, -1F, 3F, 3F, 3F)
				.texOffs(12, 22).addBox(-8F, -9F, -3F, 3F, 2F, 7F)
				.texOffs(32, 22).addBox(-11F, -11F, -5F, 4F, 2F, 10F)
				.texOffs(60, 22).addBox(-13F, -13F, -6F, 3F, 2F, 12F)
				.texOffs(90, 22).addBox(-14F, -15F, -5F, 2F, 2F, 10F)
				.texOffs(114, 22).addBox(-13F, -16F, -7F, 2F, 3F, 2F)
				.texOffs(122, 22).addBox(-13F, -17F, -4F, 2F, 3F, 2F)
				.texOffs(130, 22).addBox(-13F, -16F, -1F, 2F, 3F, 2F)
				.texOffs(138, 22).addBox(-13F, -17F, 2F, 2F, 3F, 2F)
				.texOffs(146, 22).addBox(-13F, -16F, 5F, 2F, 3F, 2F)
				.texOffs(154, 22).addBox(3F, -7F, -1F, 3F, 3F, 3F)
				.texOffs(166, 22).addBox(5F, -9F, -3F, 3F, 2F, 7F)
				.texOffs(186, 22).addBox(7F, -11F, -5F, 4F, 2F, 10F)
				.texOffs(214, 22).addBox(10F, -13F, -6F, 3F, 2F, 12F)
				.texOffs(0, 36).addBox(12F, -15F, -5F, 2F, 2F, 10F)
				.texOffs(24, 36).addBox(11F, -16F, -7F, 2F, 3F, 2F)
				.texOffs(32, 36).addBox(11F, -17F, -4F, 2F, 3F, 2F)
				.texOffs(40, 36).addBox(11F, -16F, -1F, 2F, 3F, 2F)
				.texOffs(48, 36).addBox(11F, -17F, 2F, 2F, 3F, 2F)
				.texOffs(56, 36).addBox(11F, -16F, 5F, 2F, 3F, 2F),
				PartPose.offsetAndRotation(0F, -9F, 0F, -0.75F, 0F, 0F));
		PartDefinition p_ear_r = p_skull.addOrReplaceChild("ear_r", CubeListBuilder.create()
				.texOffs(64, 36).addBox(-4F, -1F, -1F, 4F, 1F, 3F),
				PartPose.offsetAndRotation(-4F, -4F, 0F, 0F, 0F, -0.7F));
		PartDefinition p_ear_l = p_skull.addOrReplaceChild("ear_l", CubeListBuilder.create()
				.texOffs(78, 36).addBox(0F, -1F, -1F, 4F, 1F, 3F),
				PartPose.offsetAndRotation(4F, -4F, 0F, 0F, 0F, 0.7F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(92, 36).addBox(-1F, 0F, -0.5F, 2F, 3F, 1F),
				PartPose.offsetAndRotation(0F, 3F, 10F, 0.5F, 0F, 0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(98, 36).addBox(-2F, 0F, -2F, 4F, 6F, 4F)
				.texOffs(114, 36).addBox(-1.5F, 6F, -1.5F, 3F, 6F, 3F)
				.texOffs(126, 36).addBox(-2F, 12F, -2F, 4F, 2F, 4F),
				PartPose.offsetAndRotation(-3.0F, 10F, -7.0F, 0F, 0F, 0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(142, 36).addBox(-2F, 0F, -2F, 4F, 6F, 4F)
				.texOffs(158, 36).addBox(-1.5F, 6F, -1.5F, 3F, 6F, 3F)
				.texOffs(170, 36).addBox(-2F, 12F, -2F, 4F, 2F, 4F),
				PartPose.offsetAndRotation(3.0F, 10F, -7.0F, 0F, 0F, 0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(186, 36).addBox(-2F, 0F, -2F, 4F, 6F, 4F)
				.texOffs(202, 36).addBox(-1.5F, 6F, -1.5F, 3F, 6F, 3F)
				.texOffs(214, 36).addBox(-2F, 12F, -2F, 4F, 2F, 4F),
				PartPose.offsetAndRotation(-3.0F, 10F, 7.0F, 0F, 0F, 0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(230, 36).addBox(-2F, 0F, -2F, 4F, 6F, 4F)
				.texOffs(0, 48).addBox(-1.5F, 6F, -1.5F, 3F, 6F, 3F)
				.texOffs(12, 48).addBox(-2F, 12F, -2F, 4F, 2F, 4F),
				PartPose.offsetAndRotation(3.0F, 10F, 7.0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
