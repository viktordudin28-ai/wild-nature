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
				.texOffs(0, 0).addBox(-6, -5, -4, 12, 11, 14)
				.texOffs(52, 0).addBox(-7, -8, -11, 14, 14, 8),
				PartPose.offsetAndRotation(0F, 12F, 2F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(96, 0).addBox(-5, -4, -7, 10, 9, 7)
				.texOffs(130, 0).addBox(-3, 1, -12, 6, 4, 5)
				.texOffs(152, 0).addBox(-6, -7, -4, 3, 3, 2)
				.texOffs(162, 0).addBox(3, -7, -4, 3, 3, 2),
				PartPose.offsetAndRotation(0F, 10F, -9F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(172, 0).addBox(-2, -1, -1, 4, 4, 3),
				PartPose.offsetAndRotation(0F, 9F, 12F, -0.3F, 0F, 0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(186, 0).addBox(-3, 0, -3, 5, 8, 6),
				PartPose.offsetAndRotation(-5F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(208, 0).addBox(-3, 0, -3, 5, 8, 6),
				PartPose.offsetAndRotation(5F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(230, 0).addBox(-3, 0, -3, 5, 8, 6),
				PartPose.offsetAndRotation(-4F, 16F, 9F, 0F, 0F, 0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(0, 25).addBox(-3, 0, -3, 5, 8, 6),
				PartPose.offsetAndRotation(4F, 16F, 9F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition eagle() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-4, -4, -5, 8, 8, 11),
				PartPose.offsetAndRotation(0F, 15F, 0F, -0.35F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(38, 0).addBox(-2, -3, -2, 4, 5, 4)
				.texOffs(54, 0).addBox(-3, -8, -4, 6, 5, 6)
				.texOffs(78, 0).addBox(-1, -6, -7, 2, 2, 3)
				.texOffs(88, 0).addBox(-1, -4, -7, 2, 1, 1)
				.texOffs(94, 0).addBox(-1, -4, -6, 2, 1, 2),
				PartPose.offsetAndRotation(0F, 11F, -4F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(102, 0).addBox(-3, -1, 0, 6, 1, 6)
				.texOffs(126, 0).addBox(-4, -1, 4, 8, 1, 3),
				PartPose.offsetAndRotation(0F, 18F, 5F, -0.15F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(148, 0).addBox(-1, -1, -1, 2, 3, 2)
				.texOffs(156, 0).addBox(-1, 2, -1, 2, 3, 1)
				.texOffs(162, 0).addBox(-2, 4, -3, 1, 1, 3)
				.texOffs(170, 0).addBox(0, 4, -3, 1, 1, 3)
				.texOffs(178, 0).addBox(-1, 4, 0, 1, 1, 2),
				PartPose.offsetAndRotation(-2F, 19F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(184, 0).addBox(-1, -1, -1, 2, 3, 2)
				.texOffs(192, 0).addBox(-1, 2, -1, 2, 3, 1)
				.texOffs(198, 0).addBox(-2, 4, -3, 1, 1, 3)
				.texOffs(206, 0).addBox(0, 4, -3, 1, 1, 3)
				.texOffs(214, 0).addBox(-1, 4, 0, 1, 1, 2),
				PartPose.offsetAndRotation(2F, 19F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(220, 0).addBox(-8, 0, -3, 8, 1, 8),
				PartPose.offsetAndRotation(-4F, 12F, -1F, 0F, 0F, 0F));
		PartDefinition p_right_tip = p_right_wing.addOrReplaceChild("right_tip", CubeListBuilder.create()
				.texOffs(0, 19).addBox(-6, 0, -2, 6, 1, 6)
				.texOffs(24, 19).addBox(-11, 0, -2, 5, 1, 1)
				.texOffs(36, 19).addBox(-10, 0, 0, 4, 1, 1)
				.texOffs(46, 19).addBox(-9, 0, 2, 3, 1, 1),
				PartPose.offsetAndRotation(-8F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_folded = root.addOrReplaceChild("right_folded", CubeListBuilder.create()
				.texOffs(54, 19).addBox(-1, -1, 0, 1, 6, 9)
				.texOffs(74, 19).addBox(-1, 1, 9, 1, 3, 4),
				PartPose.offsetAndRotation(-4F, 13F, -3F, -0.3F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(84, 19).addBox(0, 0, -3, 8, 1, 8),
				PartPose.offsetAndRotation(4F, 12F, -1F, 0F, 0F, 0F));
		PartDefinition p_left_tip = p_left_wing.addOrReplaceChild("left_tip", CubeListBuilder.create()
				.texOffs(116, 19).addBox(0, 0, -2, 6, 1, 6)
				.texOffs(140, 19).addBox(6, 0, -2, 5, 1, 1)
				.texOffs(152, 19).addBox(6, 0, 0, 4, 1, 1)
				.texOffs(162, 19).addBox(6, 0, 2, 3, 1, 1),
				PartPose.offsetAndRotation(8F, 0F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_folded = root.addOrReplaceChild("left_folded", CubeListBuilder.create()
				.texOffs(170, 19).addBox(0, -1, 0, 1, 6, 9)
				.texOffs(190, 19).addBox(0, 1, 9, 1, 3, 4),
				PartPose.offsetAndRotation(4F, 13F, -3F, -0.3F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition shark() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5, -5, -6, 10, 10, 13),
				PartPose.offsetAndRotation(0F, 16F, 0F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(46, 0).addBox(-5, -5, -9, 10, 6, 9)
				.texOffs(84, 0).addBox(-3, -3, -12, 6, 3, 3)
				.texOffs(102, 0).addBox(-5, 1, -9, 1, 2, 1)
				.texOffs(106, 0).addBox(-3, 1, -9, 1, 2, 1)
				.texOffs(110, 0).addBox(-1, 1, -9, 1, 2, 1)
				.texOffs(114, 0).addBox(1, 1, -9, 1, 2, 1)
				.texOffs(118, 0).addBox(3, 1, -9, 1, 2, 1)
				.texOffs(122, 0).addBox(-5, 1, -7, 1, 2, 1)
				.texOffs(126, 0).addBox(4, 1, -7, 1, 2, 1)
				.texOffs(130, 0).addBox(-5, 1, -5, 1, 2, 1)
				.texOffs(134, 0).addBox(4, 1, -5, 1, 2, 1)
				.texOffs(138, 0).addBox(-5, 1, -3, 1, 2, 1)
				.texOffs(142, 0).addBox(4, 1, -3, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 16F, -6F, 0F, 0F, 0F));
		PartDefinition p_jaw = root.addOrReplaceChild("jaw", CubeListBuilder.create()
				.texOffs(146, 0).addBox(-4, 0, -8, 8, 2, 8)
				.texOffs(178, 0).addBox(-4, -2, -8, 1, 2, 1)
				.texOffs(182, 0).addBox(-2, -2, -8, 1, 2, 1)
				.texOffs(186, 0).addBox(1, -2, -8, 1, 2, 1)
				.texOffs(190, 0).addBox(3, -2, -8, 1, 2, 1)
				.texOffs(194, 0).addBox(-4, -1, -6, 1, 1, 1)
				.texOffs(198, 0).addBox(3, -1, -6, 1, 1, 1)
				.texOffs(202, 0).addBox(-4, -1, -4, 1, 1, 1)
				.texOffs(206, 0).addBox(3, -1, -4, 1, 1, 1)
				.texOffs(210, 0).addBox(-4, -1, -2, 1, 1, 1)
				.texOffs(214, 0).addBox(3, -1, -2, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 19F, -6F, 0.4F, 0F, 0F));
		PartDefinition p_dorsal = root.addOrReplaceChild("dorsal", CubeListBuilder.create()
				.texOffs(218, 0).addBox(-1, -8, -2, 2, 9, 6),
				PartPose.offsetAndRotation(0F, 11F, -1F, -0.55F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(0, 23).addBox(-9, 0, -2, 9, 1, 5),
				PartPose.offsetAndRotation(-5F, 19F, -3F, 0F, 0.45F, -0.4F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(28, 23).addBox(0, 0, -2, 9, 1, 5),
				PartPose.offsetAndRotation(5F, 19F, -3F, 0F, -0.45F, 0.4F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(56, 23).addBox(-3, -3, 0, 6, 7, 7)
				.texOffs(82, 23).addBox(-2, -2, 7, 4, 4, 4),
				PartPose.offsetAndRotation(0F, 16F, 7F, 0F, 0F, 0F));
		PartDefinition p_fluke_up = p_tail.addOrReplaceChild("fluke_up", CubeListBuilder.create()
				.texOffs(98, 23).addBox(-1, -10, -2, 1, 11, 5),
				PartPose.offsetAndRotation(0F, -1F, 10F, -0.75F, 0F, 0F));
		PartDefinition p_fluke_down = p_tail.addOrReplaceChild("fluke_down", CubeListBuilder.create()
				.texOffs(110, 23).addBox(-1, 0, -2, 1, 7, 4),
				PartPose.offsetAndRotation(0F, 1F, 10F, 0.8F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
