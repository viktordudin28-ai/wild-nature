package com.wildnature.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class MoreLayers {
	public static LayerDefinition duck() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6, -6, -7, 12, 12, 13)
				.texOffs(50, 0).addBox(-5, -5, -9, 10, 10, 2)
				.texOffs(74, 0).addBox(-5, -7, -5, 10, 1, 10)
				.texOffs(114, 0).addBox(-5, 6, -5, 10, 1, 10)
				.texOffs(154, 0).addBox(-5, -5, 6, 10, 9, 3)
				.texOffs(180, 0).addBox(-4, -4, 9, 8, 6, 3),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(202, 0).addBox(-4, -7, -6, 8, 9, 8)
				.texOffs(0, 25).addBox(-3, -8, -5, 6, 1, 6)
				.texOffs(24, 25).addBox(-3, 2, -3, 6, 4, 6)
				.texOffs(48, 25).addBox(-3, -2, -11, 6, 2, 5)
				.texOffs(70, 25).addBox(-2, -3, -8, 4, 1, 2)
				.texOffs(82, 25).addBox(-1, -2.2, -11.5, 2, 1, 1)
				.texOffs(88, 25).addBox(-2.5, 0, -10, 5, 1, 4)
				.texOffs(106, 25).addBox(-4.25, -5, -4, 1, 3, 3)
				.texOffs(114, 25).addBox(3.25, -5, -4, 1, 3, 3),
				PartPose.offsetAndRotation(0F, 8F, -7F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(122, 25).addBox(-4, -1, 0, 2, 1, 2)
				.texOffs(130, 25).addBox(-2, -0.8, 0, 2, 1, 4)
				.texOffs(142, 25).addBox(0, -1, 0, 2, 1, 4)
				.texOffs(154, 25).addBox(2, -0.8, 0, 2, 1, 2),
				PartPose.offsetAndRotation(0F, 13F, 7F, 0.3F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(162, 25).addBox(-2, 0, -1, 2, 7, 7)
				.texOffs(180, 25).addBox(-1, 1, 6, 1, 5, 4)
				.texOffs(190, 25).addBox(-1, 7, 1, 1, 2, 7)
				.texOffs(206, 25).addBox(-1, 3, 10, 1, 2, 3)
				.texOffs(214, 25).addBox(-1, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(-6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(222, 25).addBox(0, 0, -1, 2, 7, 7)
				.texOffs(240, 25).addBox(0, 1, 6, 1, 5, 4)
				.texOffs(0, 39).addBox(0, 7, 1, 1, 2, 7)
				.texOffs(16, 39).addBox(0, 3, 10, 1, 2, 3)
				.texOffs(24, 39).addBox(0, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(32, 39).addBox(-0.5, 0, -0.5, 1, 6, 1)
				.texOffs(36, 39).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(44, 39).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(54, 39).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(62, 39).addBox(-0.5, 6, 0, 1, 1, 2)
				.texOffs(68, 39).addBox(-1.5, 6.3, -3, 1, 1, 2)
				.texOffs(74, 39).addBox(0.5, 6.3, -3, 1, 1, 2),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(80, 39).addBox(-0.5, 0, -0.5, 1, 6, 1)
				.texOffs(84, 39).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(92, 39).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(102, 39).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(110, 39).addBox(-0.5, 6, 0, 1, 1, 2)
				.texOffs(116, 39).addBox(-1.5, 6.3, -3, 1, 1, 2)
				.texOffs(122, 39).addBox(0.5, 6.3, -3, 1, 1, 2),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition owl() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7, -7, -5, 14, 14, 10)
				.texOffs(48, 0).addBox(-6, -8, -4, 12, 1, 8)
				.texOffs(88, 0).addBox(-6, 7, -4, 12, 2, 8)
				.texOffs(128, 0).addBox(-5, -5, 5, 10, 10, 3)
				.texOffs(154, 0).addBox(-5, -5, -7, 10, 11, 2),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(178, 0).addBox(-7, -12, -6, 14, 12, 11)
				.texOffs(0, 24).addBox(-6, -13, -5, 12, 1, 9)
				.texOffs(42, 24).addBox(-5.5, -8, -6.3, 4, 4, 1)
				.texOffs(52, 24).addBox(-6.5, -15, -3, 3, 3, 3)
				.texOffs(64, 24).addBox(-6.5, -17, -2, 1, 2, 2)
				.texOffs(70, 24).addBox(1.5, -8, -6.3, 4, 4, 1)
				.texOffs(80, 24).addBox(3.5, -15, -3, 3, 3, 3)
				.texOffs(92, 24).addBox(5.5, -17, -2, 1, 2, 2)
				.texOffs(98, 24).addBox(-1.5, -5, -8, 3, 3, 2)
				.texOffs(108, 24).addBox(-0.5, -2, -8, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 4F, -2F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 24).addBox(-4, -1, 0, 2, 1, 5)
				.texOffs(126, 24).addBox(-2, -0.8, 0, 2, 1, 7)
				.texOffs(144, 24).addBox(0, -1, 0, 2, 1, 7)
				.texOffs(162, 24).addBox(2, -0.8, 0, 2, 1, 5),
				PartPose.offsetAndRotation(0F, 17F, 6F, 0.7F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(176, 24).addBox(-2, 0, -1, 2, 7, 7)
				.texOffs(194, 24).addBox(-1, 1, 6, 1, 5, 4)
				.texOffs(204, 24).addBox(-1, 7, 1, 1, 2, 7)
				.texOffs(220, 24).addBox(-1, 3, 10, 1, 2, 3)
				.texOffs(228, 24).addBox(-1, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(-7F, 8F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(236, 24).addBox(0, 0, -1, 2, 7, 7)
				.texOffs(0, 38).addBox(0, 1, 6, 1, 5, 4)
				.texOffs(10, 38).addBox(0, 7, 1, 1, 2, 7)
				.texOffs(26, 38).addBox(0, 3, 10, 1, 2, 3)
				.texOffs(34, 38).addBox(0, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(7F, 8F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(42, 38).addBox(-1.5, 0, -1.5, 3, 5, 3)
				.texOffs(54, 38).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(62, 38).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(72, 38).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(80, 38).addBox(-0.5, 6, 0, 1, 1, 2),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(86, 38).addBox(-1.5, 0, -1.5, 3, 5, 3)
				.texOffs(98, 38).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(106, 38).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(116, 38).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(124, 38).addBox(-0.5, 6, 0, 1, 1, 2),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition bullfinch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6, -6, -7, 12, 12, 13)
				.texOffs(50, 0).addBox(-5, -5, -9, 10, 10, 2)
				.texOffs(74, 0).addBox(-5, -7, -5, 10, 1, 10)
				.texOffs(114, 0).addBox(-5, 6, -5, 10, 1, 10)
				.texOffs(154, 0).addBox(-5, -5, 6, 10, 9, 3),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(180, 0).addBox(-4, -7, -6, 8, 9, 8)
				.texOffs(212, 0).addBox(-3, -8, -5, 6, 1, 6)
				.texOffs(236, 0).addBox(-2, -3, -8, 4, 2, 2)
				.texOffs(248, 0).addBox(-1, -2, -9, 2, 1, 1)
				.texOffs(0, 25).addBox(-1.5, -1, -7, 3, 1, 1)
				.texOffs(8, 25).addBox(-4.25, -5, -4, 1, 3, 3)
				.texOffs(16, 25).addBox(3.25, -5, -4, 1, 3, 3),
				PartPose.offsetAndRotation(0F, 9F, -7F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 25).addBox(-4, -1, 0, 2, 1, 8)
				.texOffs(44, 25).addBox(-2, -0.8, 0, 2, 1, 10)
				.texOffs(68, 25).addBox(0, -1, 0, 2, 1, 10)
				.texOffs(92, 25).addBox(2, -0.8, 0, 2, 1, 8),
				PartPose.offsetAndRotation(0F, 13F, 7F, 0.3F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(112, 25).addBox(-2, 0, -1, 2, 7, 7)
				.texOffs(130, 25).addBox(-1, 1, 6, 1, 5, 4)
				.texOffs(140, 25).addBox(-1, 7, 1, 1, 2, 7)
				.texOffs(156, 25).addBox(-1, 3, 10, 1, 2, 3)
				.texOffs(164, 25).addBox(-1, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(-6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(172, 25).addBox(0, 0, -1, 2, 7, 7)
				.texOffs(190, 25).addBox(0, 1, 6, 1, 5, 4)
				.texOffs(200, 25).addBox(0, 7, 1, 1, 2, 7)
				.texOffs(216, 25).addBox(0, 3, 10, 1, 2, 3)
				.texOffs(224, 25).addBox(0, 5, 8, 1, 2, 3),
				PartPose.offsetAndRotation(6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(232, 25).addBox(-0.5, 0, -0.5, 1, 6, 1)
				.texOffs(236, 25).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(244, 25).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(0, 39).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(8, 39).addBox(-0.5, 6, 0, 1, 1, 2),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(14, 39).addBox(-0.5, 0, -0.5, 1, 6, 1)
				.texOffs(18, 39).addBox(-2.5, 6, -3, 1, 1, 3)
				.texOffs(26, 39).addBox(-0.5, 6, -4, 1, 1, 4)
				.texOffs(36, 39).addBox(1.5, 6, -3, 1, 1, 3)
				.texOffs(44, 39).addBox(-0.5, 6, 0, 1, 1, 2),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition pike() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0, -1.5, -17, 4, 3, 5)
				.texOffs(18, 0).addBox(-2.5, -2.0, -12, 5, 4, 4)
				.texOffs(36, 0).addBox(-3.0, -3.5, -8, 6, 7, 4)
				.texOffs(56, 0).addBox(-3.0, -4.0, -4, 6, 8, 8)
				.texOffs(84, 0).addBox(-3.0, -3.5, 4, 6, 7, 6)
				.texOffs(108, 0).addBox(-2.0, -3.0, 10, 4, 6, 5)
				.texOffs(126, 0).addBox(-1.5, -2.0, 15, 3, 4, 3)
				.texOffs(138, 0).addBox(-2.75, -2.0, -11.5, 1, 3, 3)
				.texOffs(146, 0).addBox(1.75, -2.0, -11.5, 1, 3, 3)
				.texOffs(154, 0).addBox(-0.5, -8.0, 0, 1, 4, 1)
				.texOffs(158, 0).addBox(-0.5, -9.0, 1, 1, 5, 1)
				.texOffs(162, 0).addBox(-0.5, -10.0, 2, 1, 6, 1)
				.texOffs(166, 0).addBox(-0.5, -11.0, 3, 1, 7, 1)
				.texOffs(170, 0).addBox(-0.5, -9.5, 4, 1, 6, 1)
				.texOffs(174, 0).addBox(-0.5, -8.5, 5, 1, 5, 1)
				.texOffs(178, 0).addBox(-0.5, -7.5, 6, 1, 4, 1)
				.texOffs(182, 0).addBox(-0.5, -6.5, 7, 1, 3, 1)
				.texOffs(186, 0).addBox(-0.5, -5.5, 8, 1, 2, 1)
				.texOffs(190, 0).addBox(-0.5, 3.5, 6, 1, 3, 1)
				.texOffs(194, 0).addBox(-0.5, 3.5, 7, 1, 4, 1)
				.texOffs(198, 0).addBox(-0.5, 3.5, 8, 1, 3, 1)
				.texOffs(202, 0).addBox(-0.5, 3.5, 9, 1, 2, 1)
				.texOffs(206, 0).addBox(-0.5, 3.0, 10, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(210, 0).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(220, 0).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(232, 0).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(242, 0).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(250, 0).addBox(-5, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(-3.0F, 19.5F, -6F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(10, 16).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(22, 16).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(32, 16).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(40, 16).addBox(4, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(3.0F, 19.5F, -6F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 16).addBox(-1, -1.5, 0, 2, 3, 3)
				.texOffs(56, 16).addBox(-0.5, -4, 2, 1, 5, 1)
				.texOffs(60, 16).addBox(-0.5, -1, 2, 1, 5, 1)
				.texOffs(64, 16).addBox(-0.5, -4, 3, 1, 5, 1)
				.texOffs(68, 16).addBox(-0.5, -1, 3, 1, 5, 1)
				.texOffs(72, 16).addBox(-0.5, -4, 4, 1, 4, 1)
				.texOffs(76, 16).addBox(-0.5, 0, 4, 1, 4, 1)
				.texOffs(80, 16).addBox(-0.5, -5, 5, 1, 4, 1)
				.texOffs(84, 16).addBox(-0.5, 1, 5, 1, 4, 1)
				.texOffs(88, 16).addBox(-0.5, -5, 6, 1, 2, 1)
				.texOffs(92, 16).addBox(-0.5, 3, 6, 1, 2, 1)
				.texOffs(96, 16).addBox(-0.5, -6, 7, 1, 2, 1)
				.texOffs(100, 16).addBox(-0.5, 4, 7, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 18F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition catfish() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0, -2.5, -14, 10, 5, 3)
				.texOffs(26, 0).addBox(-5.5, -3.5, -11, 11, 7, 5)
				.texOffs(58, 0).addBox(-5.0, -4.0, -6, 10, 8, 4)
				.texOffs(86, 0).addBox(-4.0, -4.0, -2, 8, 8, 5)
				.texOffs(112, 0).addBox(-3.0, -3.5, 3, 6, 7, 5)
				.texOffs(134, 0).addBox(-2.0, -3.0, 8, 4, 6, 4)
				.texOffs(150, 0).addBox(-1.5, -2.0, 12, 3, 4, 3)
				.texOffs(162, 0).addBox(-5.75, -3.5, -10.5, 1, 3, 3)
				.texOffs(170, 0).addBox(4.75, -3.5, -10.5, 1, 3, 3)
				.texOffs(178, 0).addBox(-0.5, -6.0, -4, 1, 2, 1)
				.texOffs(182, 0).addBox(-0.5, -6.0, -3, 1, 2, 1)
				.texOffs(186, 0).addBox(-0.5, -7.0, -2, 1, 3, 1)
				.texOffs(190, 0).addBox(-0.5, -6.0, -1, 1, 2, 1)
				.texOffs(194, 0).addBox(-0.5, -6.0, 0, 1, 2, 1)
				.texOffs(198, 0).addBox(-0.5, -5.0, 1, 1, 1, 1)
				.texOffs(202, 0).addBox(-0.5, 3.5, 3, 1, 3, 1)
				.texOffs(206, 0).addBox(-0.5, 3.5, 4, 1, 4, 1)
				.texOffs(210, 0).addBox(-0.5, 3.5, 5, 1, 3, 1)
				.texOffs(214, 0).addBox(-0.5, 3.5, 6, 1, 2, 1)
				.texOffs(218, 0).addBox(-0.5, 3.5, 7, 1, 1, 1)
				.texOffs(222, 0).addBox(-8.0, 0, -13, 3, 1, 1)
				.texOffs(230, 0).addBox(-11.0, 1, -12, 3, 1, 1)
				.texOffs(238, 0).addBox(-13.0, 2, -11, 2, 1, 1)
				.texOffs(244, 0).addBox(-14.0, 3, -10, 1, 2, 1)
				.texOffs(248, 0).addBox(-3.5, 2.5, -13, 1, 3, 1)
				.texOffs(252, 0).addBox(-2.0, 2.5, -11, 1, 2, 1)
				.texOffs(0, 13).addBox(5.0, 0, -13, 3, 1, 1)
				.texOffs(8, 13).addBox(8.0, 1, -12, 3, 1, 1)
				.texOffs(16, 13).addBox(11.0, 2, -11, 2, 1, 1)
				.texOffs(22, 13).addBox(13.0, 3, -10, 1, 2, 1)
				.texOffs(26, 13).addBox(2.5, 2.5, -13, 1, 3, 1)
				.texOffs(30, 13).addBox(1.0, 2.5, -11, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(34, 13).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(44, 13).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(56, 13).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(66, 13).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(74, 13).addBox(-5, 0, 1.6, 1, 1, 2)
				.texOffs(80, 13).addBox(-6, 0, 2.0, 1, 1, 2),
				PartPose.offsetAndRotation(-5.0F, 20.0F, -4F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(86, 13).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(96, 13).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(108, 13).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(118, 13).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(126, 13).addBox(4, 0, 1.6, 1, 1, 2)
				.texOffs(132, 13).addBox(5, 0, 2.0, 1, 1, 2),
				PartPose.offsetAndRotation(5.0F, 20.0F, -4F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(138, 13).addBox(-1, -1.5, 0, 2, 3, 3)
				.texOffs(148, 13).addBox(-0.5, -1.6, 2, 1, 3, 1)
				.texOffs(152, 13).addBox(-0.5, -1.6, 3, 1, 3, 1)
				.texOffs(156, 13).addBox(-0.5, -2.4000000000000004, 4, 1, 4, 1)
				.texOffs(160, 13).addBox(-0.5, -3.2, 5, 1, 6, 1)
				.texOffs(164, 13).addBox(-0.5, -4.0, 6, 1, 7, 1)
				.texOffs(168, 13).addBox(-0.5, -4.800000000000001, 7, 1, 8, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 15F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition perch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5, -2.0, -11, 3, 4, 2)
				.texOffs(10, 0).addBox(-2.5, -3.5, -9, 5, 7, 3)
				.texOffs(26, 0).addBox(-3.0, -5.0, -6, 6, 10, 3)
				.texOffs(44, 0).addBox(-3.0, -6.0, -3, 6, 12, 6)
				.texOffs(68, 0).addBox(-2.5, -5.0, 3, 5, 10, 3)
				.texOffs(84, 0).addBox(-2.0, -3.5, 6, 4, 7, 3)
				.texOffs(98, 0).addBox(-1.5, -2.5, 9, 3, 5, 2)
				.texOffs(108, 0).addBox(-2.75, -3.5, -8.5, 1, 3, 3)
				.texOffs(116, 0).addBox(1.75, -3.5, -8.5, 1, 3, 3)
				.texOffs(124, 0).addBox(-0.5, -8.0, -5, 1, 3, 1)
				.texOffs(128, 0).addBox(-0.5, -7.0, -4, 1, 2, 1)
				.texOffs(132, 0).addBox(-0.5, -11.0, -3, 1, 5, 1)
				.texOffs(136, 0).addBox(-0.5, -9.0, -2, 1, 3, 1)
				.texOffs(140, 0).addBox(-0.5, -10.0, -1, 1, 4, 1)
				.texOffs(144, 0).addBox(-0.5, -7.0, 0, 1, 1, 1)
				.texOffs(148, 0).addBox(-0.5, -8.0, 1, 1, 2, 1)
				.texOffs(152, 0).addBox(-0.5, -7.0, 2, 1, 1, 1)
				.texOffs(156, 0).addBox(-0.5, 6.0, -1, 1, 3, 1)
				.texOffs(160, 0).addBox(-0.5, 6.0, 0, 1, 4, 1)
				.texOffs(164, 0).addBox(-0.5, 6.0, 1, 1, 3, 1)
				.texOffs(168, 0).addBox(-0.5, 6.0, 2, 1, 2, 1)
				.texOffs(172, 0).addBox(-0.5, 5.0, 3, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 16.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(176, 0).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(186, 0).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(198, 0).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(208, 0).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(216, 0).addBox(-5, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(-3.0F, 19.0F, -4F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(222, 0).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(232, 0).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(244, 0).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(0, 18).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(8, 18).addBox(4, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(3.0F, 19.0F, -4F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 18).addBox(-1, -2.0, 0, 2, 4, 3)
				.texOffs(24, 18).addBox(-0.5, -4, 2, 1, 5, 1)
				.texOffs(28, 18).addBox(-0.5, -1, 2, 1, 5, 1)
				.texOffs(32, 18).addBox(-0.5, -4, 3, 1, 5, 1)
				.texOffs(36, 18).addBox(-0.5, -1, 3, 1, 5, 1)
				.texOffs(40, 18).addBox(-0.5, -4, 4, 1, 4, 1)
				.texOffs(44, 18).addBox(-0.5, 0, 4, 1, 4, 1)
				.texOffs(48, 18).addBox(-0.5, -5, 5, 1, 4, 1)
				.texOffs(52, 18).addBox(-0.5, 1, 5, 1, 4, 1)
				.texOffs(56, 18).addBox(-0.5, -5, 6, 1, 2, 1)
				.texOffs(60, 18).addBox(-0.5, 3, 6, 1, 2, 1)
				.texOffs(64, 18).addBox(-0.5, -6, 7, 1, 2, 1)
				.texOffs(68, 18).addBox(-0.5, 4, 7, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 16.0F, 11F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition carp() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0, -2.5, -12, 4, 5, 2)
				.texOffs(12, 0).addBox(-3.0, -4.5, -10, 6, 9, 3)
				.texOffs(30, 0).addBox(-4.0, -6.5, -7, 8, 13, 4)
				.texOffs(54, 0).addBox(-4.0, -7.0, -3, 8, 14, 6)
				.texOffs(82, 0).addBox(-3.5, -5.5, 3, 7, 11, 4)
				.texOffs(104, 0).addBox(-2.0, -3.5, 7, 4, 7, 3)
				.texOffs(118, 0).addBox(-1.5, -2.5, 10, 3, 5, 2)
				.texOffs(128, 0).addBox(-3.25, -2.5, -9.5, 1, 3, 3)
				.texOffs(136, 0).addBox(2.25, -2.5, -9.5, 1, 3, 3)
				.texOffs(144, 0).addBox(-0.5, -8.5, -4, 1, 2, 1)
				.texOffs(148, 0).addBox(-0.5, -10.0, -3, 1, 3, 1)
				.texOffs(152, 0).addBox(-0.5, -10.0, -2, 1, 3, 1)
				.texOffs(156, 0).addBox(-0.5, -11.0, -1, 1, 4, 1)
				.texOffs(160, 0).addBox(-0.5, -11.0, 0, 1, 4, 1)
				.texOffs(164, 0).addBox(-0.5, -10.0, 1, 1, 3, 1)
				.texOffs(168, 0).addBox(-0.5, -10.0, 2, 1, 3, 1)
				.texOffs(172, 0).addBox(-0.5, -7.5, 3, 1, 2, 1)
				.texOffs(176, 0).addBox(-0.5, -7.5, 4, 1, 2, 1)
				.texOffs(180, 0).addBox(-0.5, -6.5, 5, 1, 1, 1)
				.texOffs(184, 0).addBox(-0.5, -6.5, 6, 1, 1, 1)
				.texOffs(188, 0).addBox(-0.5, 7.0, 0, 1, 3, 1)
				.texOffs(192, 0).addBox(-0.5, 7.0, 1, 1, 4, 1)
				.texOffs(196, 0).addBox(-0.5, 7.0, 2, 1, 3, 1)
				.texOffs(200, 0).addBox(-0.5, 5.5, 3, 1, 2, 1)
				.texOffs(204, 0).addBox(-0.5, 5.5, 4, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 15.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(208, 0).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(218, 0).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(230, 0).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(240, 0).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(248, 0).addBox(-5, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(-4.0F, 19.5F, -5F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 20).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(10, 20).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(22, 20).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(32, 20).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(40, 20).addBox(4, 0, 1.6, 1, 1, 2),
				PartPose.offsetAndRotation(4.0F, 19.5F, -5F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 20).addBox(-1, -2.0, 0, 2, 4, 3)
				.texOffs(56, 20).addBox(-0.5, -4, 2, 1, 5, 1)
				.texOffs(60, 20).addBox(-0.5, -1, 2, 1, 5, 1)
				.texOffs(64, 20).addBox(-0.5, -4, 3, 1, 5, 1)
				.texOffs(68, 20).addBox(-0.5, -1, 3, 1, 5, 1)
				.texOffs(72, 20).addBox(-0.5, -4, 4, 1, 4, 1)
				.texOffs(76, 20).addBox(-0.5, 0, 4, 1, 4, 1)
				.texOffs(80, 20).addBox(-0.5, -5, 5, 1, 4, 1)
				.texOffs(84, 20).addBox(-0.5, 1, 5, 1, 4, 1)
				.texOffs(88, 20).addBox(-0.5, -5, 6, 1, 2, 1)
				.texOffs(92, 20).addBox(-0.5, 3, 6, 1, 2, 1)
				.texOffs(96, 20).addBox(-0.5, -6, 7, 1, 2, 1)
				.texOffs(100, 20).addBox(-0.5, 4, 7, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 15.0F, 12F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition sturgeon() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5, -1.0, -19, 3, 2, 7)
				.texOffs(20, 0).addBox(-2.5, -2.0, -12, 5, 4, 3)
				.texOffs(36, 0).addBox(-3.5, -3.5, -9, 7, 7, 4)
				.texOffs(58, 0).addBox(-4.0, -4.0, -5, 8, 8, 9)
				.texOffs(92, 0).addBox(-3.5, -3.5, 4, 7, 7, 6)
				.texOffs(118, 0).addBox(-2.5, -2.5, 10, 5, 5, 5)
				.texOffs(138, 0).addBox(-1.5, -2.0, 15, 3, 4, 5)
				.texOffs(154, 0).addBox(-2.75, -2.0, -11.5, 1, 3, 3)
				.texOffs(162, 0).addBox(1.75, -2.0, -11.5, 1, 3, 3)
				.texOffs(170, 0).addBox(-1, -4.5, -8, 2, 1, 2)
				.texOffs(178, 0).addBox(-1, -5.0, -5, 2, 1, 2)
				.texOffs(186, 0).addBox(-1, -5.0, -2, 2, 1, 2)
				.texOffs(194, 0).addBox(-1, -5.0, 1, 2, 1, 2)
				.texOffs(202, 0).addBox(-1, -4.5, 4, 2, 1, 2)
				.texOffs(210, 0).addBox(-1, -4.5, 7, 2, 1, 2)
				.texOffs(218, 0).addBox(-0.5, -6.5, 8, 1, 3, 1)
				.texOffs(222, 0).addBox(-0.5, -7.5, 9, 1, 4, 1)
				.texOffs(226, 0).addBox(-0.5, -7.5, 10, 1, 5, 1)
				.texOffs(230, 0).addBox(-0.5, -6.5, 11, 1, 4, 1)
				.texOffs(234, 0).addBox(-0.5, -5.5, 12, 1, 3, 1)
				.texOffs(238, 0).addBox(-0.5, -4.5, 13, 1, 2, 1)
				.texOffs(242, 0).addBox(-0.5, 3.5, 8, 1, 3, 1)
				.texOffs(246, 0).addBox(-0.5, 3.5, 9, 1, 4, 1)
				.texOffs(250, 0).addBox(-0.5, 2.5, 10, 1, 3, 1)
				.texOffs(0, 17).addBox(-0.5, 2.5, 11, 1, 2, 1)
				.texOffs(4, 17).addBox(-0.5, 2.5, 12, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(8, 17).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(18, 17).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(30, 17).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(40, 17).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(48, 17).addBox(-5, 0, 1.6, 1, 1, 2)
				.texOffs(54, 17).addBox(-6, 0, 2.0, 1, 1, 2),
				PartPose.offsetAndRotation(-3.5F, 19.5F, -7F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(60, 17).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(70, 17).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(82, 17).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(92, 17).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(100, 17).addBox(4, 0, 1.6, 1, 1, 2)
				.texOffs(106, 17).addBox(5, 0, 2.0, 1, 1, 2),
				PartPose.offsetAndRotation(3.5F, 19.5F, -7F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-1, -1.5, 0, 2, 3, 3)
				.texOffs(122, 17).addBox(-0.5, -3.2, 2, 1, 4, 1)
				.texOffs(126, 17).addBox(-0.5, -4.0, 3, 1, 5, 1)
				.texOffs(130, 17).addBox(-0.5, -4.800000000000001, 4, 1, 7, 1)
				.texOffs(134, 17).addBox(-0.5, -6.4, 5, 1, 9, 1)
				.texOffs(138, 17).addBox(-0.5, -8.0, 6, 1, 12, 1)
				.texOffs(142, 17).addBox(-0.5, -8.8, 7, 1, 14, 1),
				PartPose.offsetAndRotation(0F, 18.0F, 20F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition tuna() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0, -2.5, -17, 4, 5, 3)
				.texOffs(14, 0).addBox(-3.5, -4.5, -14, 7, 9, 4)
				.texOffs(36, 0).addBox(-5.0, -6.5, -10, 10, 13, 4)
				.texOffs(64, 0).addBox(-5.5, -7.5, -6, 11, 15, 7)
				.texOffs(100, 0).addBox(-4.5, -6.0, 1, 9, 12, 5)
				.texOffs(128, 0).addBox(-3.0, -4.0, 6, 6, 8, 4)
				.texOffs(148, 0).addBox(-1.5, -2.0, 10, 3, 4, 4)
				.texOffs(162, 0).addBox(-1.0, -1.5, 14, 2, 3, 3)
				.texOffs(172, 0).addBox(-3.75, -4.5, -13.5, 1, 3, 3)
				.texOffs(180, 0).addBox(2.75, -4.5, -13.5, 1, 3, 3)
				.texOffs(188, 0).addBox(-0.5, -10.5, -8, 1, 4, 1)
				.texOffs(192, 0).addBox(-0.5, -11.5, -7, 1, 5, 1)
				.texOffs(196, 0).addBox(-0.5, -14.5, -6, 1, 7, 1)
				.texOffs(200, 0).addBox(-0.5, -13.5, -5, 1, 6, 1)
				.texOffs(204, 0).addBox(-0.5, -12.5, -4, 1, 5, 1)
				.texOffs(208, 0).addBox(-0.5, -11.5, -3, 1, 4, 1)
				.texOffs(212, 0).addBox(-0.5, -10.5, -2, 1, 3, 1)
				.texOffs(216, 0).addBox(-0.5, -9.5, -1, 1, 2, 1)
				.texOffs(220, 0).addBox(-0.5, 6.0, 5, 1, 3, 1)
				.texOffs(224, 0).addBox(-0.5, 4.0, 6, 1, 4, 1)
				.texOffs(228, 0).addBox(-0.5, 4.0, 7, 1, 3, 1)
				.texOffs(232, 0).addBox(-0.5, 4.0, 8, 1, 2, 1)
				.texOffs(236, 0).addBox(-0.5, 4.0, 9, 1, 1, 1)
				.texOffs(240, 0).addBox(-0.5, -5.0, 7, 1, 1, 1)
				.texOffs(244, 0).addBox(-0.5, 4.0, 7, 1, 1, 1)
				.texOffs(248, 0).addBox(-0.5, -5.0, 9, 1, 1, 1)
				.texOffs(252, 0).addBox(-0.5, 4.0, 9, 1, 1, 1)
				.texOffs(0, 22).addBox(-0.5, -3.0, 11, 1, 1, 1)
				.texOffs(4, 22).addBox(-0.5, 2.0, 11, 1, 1, 1)
				.texOffs(8, 22).addBox(-0.5, -3.0, 13, 1, 1, 1)
				.texOffs(12, 22).addBox(-0.5, 2.0, 13, 1, 1, 1),
				PartPose.offsetAndRotation(0F, 14.5F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(16, 22).addBox(-1, 0, 0.0, 1, 1, 4)
				.texOffs(26, 22).addBox(-2, 0, 0.4, 1, 1, 5)
				.texOffs(38, 22).addBox(-3, 0, 0.8, 1, 1, 4)
				.texOffs(48, 22).addBox(-4, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(56, 22).addBox(-5, 0, 1.6, 1, 1, 2)
				.texOffs(62, 22).addBox(-6, 0, 2.0, 1, 1, 2)
				.texOffs(68, 22).addBox(-7, 0, 2.4000000000000004, 1, 1, 2)
				.texOffs(74, 22).addBox(-8, 0, 2.8000000000000003, 1, 1, 2),
				PartPose.offsetAndRotation(-5.0F, 19.0F, -8F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(80, 22).addBox(0, 0, 0.0, 1, 1, 4)
				.texOffs(90, 22).addBox(1, 0, 0.4, 1, 1, 5)
				.texOffs(102, 22).addBox(2, 0, 0.8, 1, 1, 4)
				.texOffs(112, 22).addBox(3, 0, 1.2000000000000002, 1, 1, 3)
				.texOffs(120, 22).addBox(4, 0, 1.6, 1, 1, 2)
				.texOffs(126, 22).addBox(5, 0, 2.0, 1, 1, 2)
				.texOffs(132, 22).addBox(6, 0, 2.4000000000000004, 1, 1, 2)
				.texOffs(138, 22).addBox(7, 0, 2.8000000000000003, 1, 1, 2),
				PartPose.offsetAndRotation(5.0F, 19.0F, -8F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(144, 22).addBox(-1, -1.0, 0, 2, 2, 3)
				.texOffs(154, 22).addBox(-0.5, -4, 2, 1, 5, 1)
				.texOffs(158, 22).addBox(-0.5, -1, 2, 1, 5, 1)
				.texOffs(162, 22).addBox(-0.5, -4, 3, 1, 5, 1)
				.texOffs(166, 22).addBox(-0.5, -1, 3, 1, 5, 1)
				.texOffs(170, 22).addBox(-0.5, -4, 4, 1, 4, 1)
				.texOffs(174, 22).addBox(-0.5, 0, 4, 1, 4, 1)
				.texOffs(178, 22).addBox(-0.5, -5, 5, 1, 4, 1)
				.texOffs(182, 22).addBox(-0.5, 1, 5, 1, 4, 1)
				.texOffs(186, 22).addBox(-0.5, -5, 6, 1, 2, 1)
				.texOffs(190, 22).addBox(-0.5, 3, 6, 1, 2, 1)
				.texOffs(194, 22).addBox(-0.5, -6, 7, 1, 2, 1)
				.texOffs(198, 22).addBox(-0.5, 4, 7, 1, 2, 1),
				PartPose.offsetAndRotation(0F, 14.5F, 17F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
