package com.wildnature.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class BigLayers {
	public static LayerDefinition bear() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6F, -5F, -4F, 12F, 11F, 14F)
				.texOffs(52, 0).addBox(-7F, -8F, -11F, 14F, 14F, 8F),
				PartPose.offsetAndRotation(0F, 12F, 2F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-5F, -4F, -7F, 10F, 9F, 7F)
				.texOffs(130, 0).addBox(-3F, 1F, -12F, 6F, 4F, 5F)
				.texOffs(152, 0).addBox(-6F, -7F, -4F, 3F, 3F, 2F)
				.texOffs(162, 0).addBox(3F, -7F, -4F, 3F, 3F, 2F),
				PartPose.offsetAndRotation(0F, 10F, -9F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(172, 0).addBox(-2F, -1F, -1F, 4F, 4F, 3F),
				PartPose.offsetAndRotation(0F, 9F, 12F, -0.3F, 0F, 0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(186, 0).addBox(-3F, 0F, -3F, 5F, 8F, 6F),
				PartPose.offsetAndRotation(-5F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(208, 0).addBox(-3F, 0F, -3F, 5F, 8F, 6F),
				PartPose.offsetAndRotation(5F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(230, 0).addBox(-3F, 0F, -3F, 5F, 8F, 6F),
				PartPose.offsetAndRotation(-4F, 16F, 9F, 0F, 0F, 0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-3F, 0F, -3F, 5F, 8F, 6F),
				PartPose.offsetAndRotation(4F, 16F, 9F, 0F, 0F, 0F));
		PartDefinition p_collar = p_head.addOrReplaceChild("collar", CubeListBuilder.create()
				.texOffs(22, 25).addBox(-5.5F, -4.5F, -1.5F, 11F, 10F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition p_saddle = p_body.addOrReplaceChild("saddle", CubeListBuilder.create()
				.texOffs(46, 25).addBox(-5F, -10F, -10F, 10F, 2F, 8F)
				.texOffs(82, 25).addBox(-4.5F, -7F, -3F, 9F, 2F, 7F)
				.texOffs(114, 25).addBox(7F, -8F, -9F, 1F, 9F, 7F)
				.texOffs(130, 25).addBox(-8F, -8F, -9F, 1F, 9F, 7F)
				.texOffs(146, 25).addBox(-0.5F, -10.5F, -7F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition eagle() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4F, -4F, -5F, 8F, 8F, 11F),
				PartPose.offsetAndRotation(0F, 15F, 0F, -0.35F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2F, -3F, -2F, 4F, 5F, 4F)
				.texOffs(54, 0).addBox(-3F, -8F, -4F, 6F, 5F, 6F)
				.texOffs(78, 0).addBox(-1F, -6F, -7F, 2F, 2F, 3F)
				.texOffs(88, 0).addBox(-1F, -4F, -7F, 2F, 1F, 1F)
				.texOffs(94, 0).addBox(-1F, -4F, -6F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(0F, 11F, -4F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-3F, -1F, 0F, 6F, 1F, 6F)
				.texOffs(126, 0).addBox(-4F, -1F, 4F, 8F, 1F, 3F),
				PartPose.offsetAndRotation(0F, 18F, 5F, -0.15F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(148, 0).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
				.texOffs(156, 0).addBox(-1F, 2F, -1F, 2F, 3F, 1F)
				.texOffs(162, 0).addBox(-2F, 4F, -3F, 1F, 1F, 3F)
				.texOffs(170, 0).addBox(0F, 4F, -3F, 1F, 1F, 3F)
				.texOffs(178, 0).addBox(-1F, 4F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-2F, 19F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(184, 0).addBox(-1F, -1F, -1F, 2F, 3F, 2F)
				.texOffs(192, 0).addBox(-1F, 2F, -1F, 2F, 3F, 1F)
				.texOffs(198, 0).addBox(-2F, 4F, -3F, 1F, 1F, 3F)
				.texOffs(206, 0).addBox(0F, 4F, -3F, 1F, 1F, 3F)
				.texOffs(214, 0).addBox(-1F, 4F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(2F, 19F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(220, 0).addBox(-8F, 0F, -3F, 8F, 1F, 8F),
				PartPose.offsetAndRotation(-4F, 12F, -1F, 0F, 0F, 0F));
		PartDefinition p_right_tip = p_right_wing.addOrReplaceChild("right_tip", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-6F, 0F, -2F, 6F, 1F, 6F)
				.texOffs(24, 19).addBox(-11F, 0F, -2F, 5F, 1F, 1F)
				.texOffs(36, 19).addBox(-10F, 0F, 0F, 4F, 1F, 1F)
				.texOffs(46, 19).addBox(-9F, 0F, 2F, 3F, 1F, 1F),
				PartPose.offsetAndRotation(-8F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_folded = root.addOrReplaceChild("right_folded", CubeListBuilder.create()
				.texOffs(54, 19).addBox(-1F, -1F, 0F, 1F, 6F, 9F)
				.texOffs(74, 19).addBox(-1F, 1F, 9F, 1F, 3F, 4F),
				PartPose.offsetAndRotation(-4F, 13F, -3F, -0.3F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(84, 19).addBox(0F, 0F, -3F, 8F, 1F, 8F),
				PartPose.offsetAndRotation(4F, 12F, -1F, 0F, 0F, 0F));
		PartDefinition p_left_tip = p_left_wing.addOrReplaceChild("left_tip", CubeListBuilder.create()
				.texOffs(116, 19).addBox(0F, 0F, -2F, 6F, 1F, 6F)
				.texOffs(140, 19).addBox(6F, 0F, -2F, 5F, 1F, 1F)
				.texOffs(152, 19).addBox(6F, 0F, 0F, 4F, 1F, 1F)
				.texOffs(162, 19).addBox(6F, 0F, 2F, 3F, 1F, 1F),
				PartPose.offsetAndRotation(8F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_folded = root.addOrReplaceChild("left_folded", CubeListBuilder.create()
				.texOffs(170, 19).addBox(0F, -1F, 0F, 1F, 6F, 9F)
				.texOffs(190, 19).addBox(0F, 1F, 9F, 1F, 3F, 4F),
				PartPose.offsetAndRotation(4F, 13F, -3F, -0.3F, 0F, 0F));
		PartDefinition p_collar = p_head.addOrReplaceChild("collar", CubeListBuilder.create()
				.texOffs(200, 19).addBox(-2.5F, 0F, -2.5F, 5F, 1F, 5F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition shark() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5F, -5F, -6F, 10F, 10F, 13F),
				PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-5F, -5F, -9F, 10F, 6F, 9F)
				.texOffs(84, 0).addBox(-3F, -3F, -12F, 6F, 3F, 3F)
				.texOffs(102, 0).addBox(-5F, 1F, -9F, 1F, 2F, 1F)
				.texOffs(106, 0).addBox(-3F, 1F, -9F, 1F, 2F, 1F)
				.texOffs(110, 0).addBox(-1F, 1F, -9F, 1F, 2F, 1F)
				.texOffs(114, 0).addBox(1F, 1F, -9F, 1F, 2F, 1F)
				.texOffs(118, 0).addBox(3F, 1F, -9F, 1F, 2F, 1F)
				.texOffs(122, 0).addBox(-5F, 1F, -7F, 1F, 2F, 1F)
				.texOffs(126, 0).addBox(4F, 1F, -7F, 1F, 2F, 1F)
				.texOffs(130, 0).addBox(-5F, 1F, -5F, 1F, 2F, 1F)
				.texOffs(134, 0).addBox(4F, 1F, -5F, 1F, 2F, 1F)
				.texOffs(138, 0).addBox(-5F, 1F, -3F, 1F, 2F, 1F)
				.texOffs(142, 0).addBox(4F, 1F, -3F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_jaw = root.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(146, 0).addBox(-4F, 0F, -8F, 8F, 2F, 8F)
				.texOffs(178, 0).addBox(-4F, -2F, -8F, 1F, 2F, 1F)
				.texOffs(182, 0).addBox(-2F, -2F, -8F, 1F, 2F, 1F)
				.texOffs(186, 0).addBox(1F, -2F, -8F, 1F, 2F, 1F)
				.texOffs(190, 0).addBox(3F, -2F, -8F, 1F, 2F, 1F)
				.texOffs(194, 0).addBox(-4F, -1F, -6F, 1F, 1F, 1F)
				.texOffs(198, 0).addBox(3F, -1F, -6F, 1F, 1F, 1F)
				.texOffs(202, 0).addBox(-4F, -1F, -4F, 1F, 1F, 1F)
				.texOffs(206, 0).addBox(3F, -1F, -4F, 1F, 1F, 1F)
				.texOffs(210, 0).addBox(-4F, -1F, -2F, 1F, 1F, 1F)
				.texOffs(214, 0).addBox(3F, -1F, -2F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 19F, -6F, 0.4F, 0F, 0F));
		PartDefinition p_dorsal = root.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(218, 0).addBox(-1F, -8F, -2F, 2F, 9F, 6F),
				PartPose.offsetAndRotation(0F, 11F, -1F, -0.55F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-9F, 0F, -2F, 9F, 1F, 5F),
				PartPose.offsetAndRotation(-5F, 19F, -3F, 0F, 0.45F, -0.4F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(28, 23).addBox(0F, 0F, -2F, 9F, 1F, 5F),
				PartPose.offsetAndRotation(5F, 19F, -3F, 0F, -0.45F, 0.4F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(56, 23).addBox(-3F, -3F, 0F, 6F, 7F, 7F)
				.texOffs(82, 23).addBox(-2F, -2F, 7F, 4F, 4F, 4F),
				PartPose.offsetAndRotation(0F, 16F, 7F, 0F, 0F, 0F));
		PartDefinition p_fluke_up = p_tail.addOrReplaceChild("fluke_up", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-1F, -10F, -2F, 1F, 11F, 5F),
				PartPose.offsetAndRotation(0F, -1F, 10F, -0.75F, 0F, 0F));
		PartDefinition p_fluke_down = p_tail.addOrReplaceChild("fluke_down", CubeListBuilder.create()
				.texOffs(110, 23).addBox(-1F, 0F, -2F, 1F, 7F, 4F),
				PartPose.offsetAndRotation(0F, 1F, 10F, 0.8F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
