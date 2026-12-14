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
				.texOffs(0, 0).addBox(-6F, -6F, -7F, 12F, 12F, 13F)
				.texOffs(50, 0).addBox(-5F, -5F, -9F, 10F, 10F, 2F)
				.texOffs(74, 0).addBox(-5F, -7F, -5F, 10F, 1F, 10F)
				.texOffs(114, 0).addBox(-5F, 6F, -5F, 10F, 1F, 10F)
				.texOffs(154, 0).addBox(-5F, -5F, 6F, 10F, 9F, 3F)
				.texOffs(180, 0).addBox(-4F, -4F, 9F, 8F, 6F, 3F),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(202, 0).addBox(-4F, -7F, -6F, 8F, 9F, 8F)
				.texOffs(0, 25).addBox(-3F, -8F, -5F, 6F, 1F, 6F)
				.texOffs(24, 25).addBox(-3F, 2F, -3F, 6F, 4F, 6F)
				.texOffs(48, 25).addBox(-3F, -2F, -11F, 6F, 2F, 5F)
				.texOffs(70, 25).addBox(-2F, -3F, -8F, 4F, 1F, 2F)
				.texOffs(82, 25).addBox(-1F, -2.2F, -11.5F, 2F, 1F, 1F)
				.texOffs(88, 25).addBox(-2.5F, 0F, -10F, 5F, 1F, 4F)
				.texOffs(106, 25).addBox(-4.25F, -5F, -4F, 1F, 3F, 3F)
				.texOffs(114, 25).addBox(3.25F, -5F, -4F, 1F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 8F, -7F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(122, 25).addBox(-4F, -1F, 0F, 2F, 1F, 2F)
				.texOffs(130, 25).addBox(-2F, -0.8F, 0F, 2F, 1F, 4F)
				.texOffs(142, 25).addBox(0F, -1F, 0F, 2F, 1F, 4F)
				.texOffs(154, 25).addBox(2F, -0.8F, 0F, 2F, 1F, 2F),
				PartPose.offsetAndRotation(0F, 13F, 7F, 0.3F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(162, 25).addBox(-2F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(180, 25).addBox(-1F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(190, 25).addBox(-1F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(206, 25).addBox(-1F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(214, 25).addBox(-1F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(-6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(222, 25).addBox(0F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(240, 25).addBox(0F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(0, 39).addBox(0F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(16, 39).addBox(0F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(24, 39).addBox(0F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(32, 39).addBox(-0.5F, 0F, -0.5F, 1F, 6F, 1F)
				.texOffs(36, 39).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(44, 39).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(54, 39).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(62, 39).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F)
				.texOffs(68, 39).addBox(-1.5F, 6.3F, -3F, 1F, 1F, 2F)
				.texOffs(74, 39).addBox(0.5F, 6.3F, -3F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(80, 39).addBox(-0.5F, 0F, -0.5F, 1F, 6F, 1F)
				.texOffs(84, 39).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(92, 39).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(102, 39).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(110, 39).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F)
				.texOffs(116, 39).addBox(-1.5F, 6.3F, -3F, 1F, 1F, 2F)
				.texOffs(122, 39).addBox(0.5F, 6.3F, -3F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition owl() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7F, -7F, -5F, 14F, 14F, 10F)
				.texOffs(48, 0).addBox(-6F, -8F, -4F, 12F, 1F, 8F)
				.texOffs(88, 0).addBox(-6F, 7F, -4F, 12F, 2F, 8F)
				.texOffs(128, 0).addBox(-5F, -5F, 5F, 10F, 10F, 3F)
				.texOffs(154, 0).addBox(-5F, -5F, -7F, 10F, 11F, 2F),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(178, 0).addBox(-7F, -12F, -6F, 14F, 12F, 11F)
				.texOffs(0, 24).addBox(-6F, -13F, -5F, 12F, 1F, 9F)
				.texOffs(42, 24).addBox(-5.5F, -8F, -6.3F, 4F, 4F, 1F)
				.texOffs(52, 24).addBox(-6.5F, -15F, -3F, 3F, 3F, 3F)
				.texOffs(64, 24).addBox(-6.5F, -17F, -2F, 1F, 2F, 2F)
				.texOffs(70, 24).addBox(1.5F, -8F, -6.3F, 4F, 4F, 1F)
				.texOffs(80, 24).addBox(3.5F, -15F, -3F, 3F, 3F, 3F)
				.texOffs(92, 24).addBox(5.5F, -17F, -2F, 1F, 2F, 2F)
				.texOffs(98, 24).addBox(-1.5F, -5F, -8F, 3F, 3F, 2F)
				.texOffs(108, 24).addBox(-0.5F, -2F, -8F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 4F, -2F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 24).addBox(-4F, -1F, 0F, 2F, 1F, 5F)
				.texOffs(126, 24).addBox(-2F, -0.8F, 0F, 2F, 1F, 7F)
				.texOffs(144, 24).addBox(0F, -1F, 0F, 2F, 1F, 7F)
				.texOffs(162, 24).addBox(2F, -0.8F, 0F, 2F, 1F, 5F),
				PartPose.offsetAndRotation(0F, 17F, 6F, 0.7F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(176, 24).addBox(-2F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(194, 24).addBox(-1F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(204, 24).addBox(-1F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(220, 24).addBox(-1F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(228, 24).addBox(-1F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(-7F, 8F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(236, 24).addBox(0F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(0, 38).addBox(0F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(10, 38).addBox(0F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(26, 38).addBox(0F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(34, 38).addBox(0F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(7F, 8F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(42, 38).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F)
				.texOffs(54, 38).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(62, 38).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(72, 38).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(80, 38).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(86, 38).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F)
				.texOffs(98, 38).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(106, 38).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(116, 38).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(124, 38).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_collar = p_head.addOrReplaceChild("collar", CubeListBuilder.create()
				.texOffs(130, 38).addBox(-7.5F, -1F, -6.5F, 15F, 2F, 12F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition bullfinch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-6F, -6F, -7F, 12F, 12F, 13F)
				.texOffs(50, 0).addBox(-5F, -5F, -9F, 10F, 10F, 2F)
				.texOffs(74, 0).addBox(-5F, -7F, -5F, 10F, 1F, 10F)
				.texOffs(114, 0).addBox(-5F, 6F, -5F, 10F, 1F, 10F)
				.texOffs(154, 0).addBox(-5F, -5F, 6F, 10F, 9F, 3F),
				PartPose.offsetAndRotation(0F, 12F, 0F, -0.22F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(180, 0).addBox(-4F, -7F, -6F, 8F, 9F, 8F)
				.texOffs(212, 0).addBox(-3F, -8F, -5F, 6F, 1F, 6F)
				.texOffs(236, 0).addBox(-2F, -3F, -8F, 4F, 2F, 2F)
				.texOffs(248, 0).addBox(-1F, -2F, -9F, 2F, 1F, 1F)
				.texOffs(0, 25).addBox(-1.5F, -1F, -7F, 3F, 1F, 1F)
				.texOffs(8, 25).addBox(-4.25F, -5F, -4F, 1F, 3F, 3F)
				.texOffs(16, 25).addBox(3.25F, -5F, -4F, 1F, 3F, 3F),
				PartPose.offsetAndRotation(0F, 9F, -7F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(24, 25).addBox(-4F, -1F, 0F, 2F, 1F, 8F)
				.texOffs(44, 25).addBox(-2F, -0.8F, 0F, 2F, 1F, 10F)
				.texOffs(68, 25).addBox(0F, -1F, 0F, 2F, 1F, 10F)
				.texOffs(92, 25).addBox(2F, -0.8F, 0F, 2F, 1F, 8F),
				PartPose.offsetAndRotation(0F, 13F, 7F, 0.3F, 0F, 0F));
		PartDefinition p_right_wing = root.addOrReplaceChild("right_wing", CubeListBuilder.create()
				.texOffs(112, 25).addBox(-2F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(130, 25).addBox(-1F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(140, 25).addBox(-1F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(156, 25).addBox(-1F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(164, 25).addBox(-1F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(-6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_left_wing = root.addOrReplaceChild("left_wing", CubeListBuilder.create()
				.texOffs(172, 25).addBox(0F, 0F, -1F, 2F, 7F, 7F)
				.texOffs(190, 25).addBox(0F, 1F, 6F, 1F, 5F, 4F)
				.texOffs(200, 25).addBox(0F, 7F, 1F, 1F, 2F, 7F)
				.texOffs(216, 25).addBox(0F, 3F, 10F, 1F, 2F, 3F)
				.texOffs(224, 25).addBox(0F, 5F, 8F, 1F, 2F, 3F),
				PartPose.offsetAndRotation(6F, 7F, -4F, 0F, 0F, 0F));
		PartDefinition p_right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
				.texOffs(232, 25).addBox(-0.5F, 0F, -0.5F, 1F, 6F, 1F)
				.texOffs(236, 25).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(244, 25).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(0, 39).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(8, 39).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3F, 17F, 0F, 0F, 0F, 0F));
		PartDefinition p_left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
				.texOffs(14, 39).addBox(-0.5F, 0F, -0.5F, 1F, 6F, 1F)
				.texOffs(18, 39).addBox(-2.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(26, 39).addBox(-0.5F, 6F, -4F, 1F, 1F, 4F)
				.texOffs(36, 39).addBox(1.5F, 6F, -3F, 1F, 1F, 3F)
				.texOffs(44, 39).addBox(-0.5F, 6F, 0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3F, 17F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition pike() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -1.5F, -17F, 4F, 3F, 5F)
				.texOffs(18, 0).addBox(-2.5F, -2.0F, -12F, 5F, 4F, 4F)
				.texOffs(36, 0).addBox(-3.0F, -3.5F, -8F, 6F, 7F, 4F)
				.texOffs(56, 0).addBox(-3.0F, -4.0F, -4F, 6F, 8F, 8F)
				.texOffs(84, 0).addBox(-3.0F, -3.5F, 4F, 6F, 7F, 6F)
				.texOffs(108, 0).addBox(-2.0F, -3.0F, 10F, 4F, 6F, 5F)
				.texOffs(126, 0).addBox(-1.5F, -2.0F, 15F, 3F, 4F, 3F)
				.texOffs(138, 0).addBox(-2.75F, -2.0F, -11.5F, 1F, 3F, 3F)
				.texOffs(146, 0).addBox(1.75F, -2.0F, -11.5F, 1F, 3F, 3F)
				.texOffs(154, 0).addBox(-0.5F, -8.0F, 0F, 1F, 4F, 1F)
				.texOffs(158, 0).addBox(-0.5F, -9.0F, 1F, 1F, 5F, 1F)
				.texOffs(162, 0).addBox(-0.5F, -10.0F, 2F, 1F, 6F, 1F)
				.texOffs(166, 0).addBox(-0.5F, -11.0F, 3F, 1F, 7F, 1F)
				.texOffs(170, 0).addBox(-0.5F, -9.5F, 4F, 1F, 6F, 1F)
				.texOffs(174, 0).addBox(-0.5F, -8.5F, 5F, 1F, 5F, 1F)
				.texOffs(178, 0).addBox(-0.5F, -7.5F, 6F, 1F, 4F, 1F)
				.texOffs(182, 0).addBox(-0.5F, -6.5F, 7F, 1F, 3F, 1F)
				.texOffs(186, 0).addBox(-0.5F, -5.5F, 8F, 1F, 2F, 1F)
				.texOffs(190, 0).addBox(-0.5F, 3.5F, 6F, 1F, 3F, 1F)
				.texOffs(194, 0).addBox(-0.5F, 3.5F, 7F, 1F, 4F, 1F)
				.texOffs(198, 0).addBox(-0.5F, 3.5F, 8F, 1F, 3F, 1F)
				.texOffs(202, 0).addBox(-0.5F, 3.5F, 9F, 1F, 2F, 1F)
				.texOffs(206, 0).addBox(-0.5F, 3.0F, 10F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(210, 0).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(220, 0).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(232, 0).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(242, 0).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(250, 0).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3.0F, 19.5F, -6F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 16).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(10, 16).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(22, 16).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(32, 16).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(40, 16).addBox(4F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3.0F, 19.5F, -6F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 16).addBox(-1F, -1.5F, 0F, 2F, 3F, 3F)
				.texOffs(56, 16).addBox(-0.5F, -4F, 2F, 1F, 5F, 1F)
				.texOffs(60, 16).addBox(-0.5F, -1F, 2F, 1F, 5F, 1F)
				.texOffs(64, 16).addBox(-0.5F, -4F, 3F, 1F, 5F, 1F)
				.texOffs(68, 16).addBox(-0.5F, -1F, 3F, 1F, 5F, 1F)
				.texOffs(72, 16).addBox(-0.5F, -4F, 4F, 1F, 4F, 1F)
				.texOffs(76, 16).addBox(-0.5F, 0F, 4F, 1F, 4F, 1F)
				.texOffs(80, 16).addBox(-0.5F, -5F, 5F, 1F, 4F, 1F)
				.texOffs(84, 16).addBox(-0.5F, 1F, 5F, 1F, 4F, 1F)
				.texOffs(88, 16).addBox(-0.5F, -5F, 6F, 1F, 2F, 1F)
				.texOffs(92, 16).addBox(-0.5F, 3F, 6F, 1F, 2F, 1F)
				.texOffs(96, 16).addBox(-0.5F, -6F, 7F, 1F, 2F, 1F)
				.texOffs(100, 16).addBox(-0.5F, 4F, 7F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 18F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition catfish() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-5.0F, -2.5F, -14F, 10F, 5F, 3F)
				.texOffs(26, 0).addBox(-5.5F, -3.5F, -11F, 11F, 7F, 5F)
				.texOffs(58, 0).addBox(-5.0F, -4.0F, -6F, 10F, 8F, 4F)
				.texOffs(86, 0).addBox(-4.0F, -4.0F, -2F, 8F, 8F, 5F)
				.texOffs(112, 0).addBox(-3.0F, -3.5F, 3F, 6F, 7F, 5F)
				.texOffs(134, 0).addBox(-2.0F, -3.0F, 8F, 4F, 6F, 4F)
				.texOffs(150, 0).addBox(-1.5F, -2.0F, 12F, 3F, 4F, 3F)
				.texOffs(162, 0).addBox(-5.75F, -3.5F, -10.5F, 1F, 3F, 3F)
				.texOffs(170, 0).addBox(4.75F, -3.5F, -10.5F, 1F, 3F, 3F)
				.texOffs(178, 0).addBox(-0.5F, -6.0F, -4F, 1F, 2F, 1F)
				.texOffs(182, 0).addBox(-0.5F, -6.0F, -3F, 1F, 2F, 1F)
				.texOffs(186, 0).addBox(-0.5F, -7.0F, -2F, 1F, 3F, 1F)
				.texOffs(190, 0).addBox(-0.5F, -6.0F, -1F, 1F, 2F, 1F)
				.texOffs(194, 0).addBox(-0.5F, -6.0F, 0F, 1F, 2F, 1F)
				.texOffs(198, 0).addBox(-0.5F, -5.0F, 1F, 1F, 1F, 1F)
				.texOffs(202, 0).addBox(-0.5F, 3.5F, 3F, 1F, 3F, 1F)
				.texOffs(206, 0).addBox(-0.5F, 3.5F, 4F, 1F, 4F, 1F)
				.texOffs(210, 0).addBox(-0.5F, 3.5F, 5F, 1F, 3F, 1F)
				.texOffs(214, 0).addBox(-0.5F, 3.5F, 6F, 1F, 2F, 1F)
				.texOffs(218, 0).addBox(-0.5F, 3.5F, 7F, 1F, 1F, 1F)
				.texOffs(222, 0).addBox(-8.0F, 0F, -13F, 3F, 1F, 1F)
				.texOffs(230, 0).addBox(-11.0F, 1F, -12F, 3F, 1F, 1F)
				.texOffs(238, 0).addBox(-13.0F, 2F, -11F, 2F, 1F, 1F)
				.texOffs(244, 0).addBox(-14.0F, 3F, -10F, 1F, 2F, 1F)
				.texOffs(248, 0).addBox(-3.5F, 2.5F, -13F, 1F, 3F, 1F)
				.texOffs(252, 0).addBox(-2.0F, 2.5F, -11F, 1F, 2F, 1F)
				.texOffs(0, 13).addBox(5.0F, 0F, -13F, 3F, 1F, 1F)
				.texOffs(8, 13).addBox(8.0F, 1F, -12F, 3F, 1F, 1F)
				.texOffs(16, 13).addBox(11.0F, 2F, -11F, 2F, 1F, 1F)
				.texOffs(22, 13).addBox(13.0F, 3F, -10F, 1F, 2F, 1F)
				.texOffs(26, 13).addBox(2.5F, 2.5F, -13F, 1F, 3F, 1F)
				.texOffs(30, 13).addBox(1.0F, 2.5F, -11F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(34, 13).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(44, 13).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(56, 13).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(66, 13).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(74, 13).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(80, 13).addBox(-6F, 0F, 2.0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-5.0F, 20.0F, -4F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(86, 13).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(96, 13).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(108, 13).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(118, 13).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(126, 13).addBox(4F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(132, 13).addBox(5F, 0F, 2.0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(5.0F, 20.0F, -4F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(138, 13).addBox(-1F, -1.5F, 0F, 2F, 3F, 3F)
				.texOffs(148, 13).addBox(-0.5F, -1.6F, 2F, 1F, 3F, 1F)
				.texOffs(152, 13).addBox(-0.5F, -1.6F, 3F, 1F, 3F, 1F)
				.texOffs(156, 13).addBox(-0.5F, -2.4000000000000004F, 4F, 1F, 4F, 1F)
				.texOffs(160, 13).addBox(-0.5F, -3.2F, 5F, 1F, 6F, 1F)
				.texOffs(164, 13).addBox(-0.5F, -4.0F, 6F, 1F, 7F, 1F)
				.texOffs(168, 13).addBox(-0.5F, -4.800000000000001F, 7F, 1F, 8F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 15F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition perch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -2.0F, -11F, 3F, 4F, 2F)
				.texOffs(10, 0).addBox(-2.5F, -3.5F, -9F, 5F, 7F, 3F)
				.texOffs(26, 0).addBox(-3.0F, -5.0F, -6F, 6F, 10F, 3F)
				.texOffs(44, 0).addBox(-3.0F, -6.0F, -3F, 6F, 12F, 6F)
				.texOffs(68, 0).addBox(-2.5F, -5.0F, 3F, 5F, 10F, 3F)
				.texOffs(84, 0).addBox(-2.0F, -3.5F, 6F, 4F, 7F, 3F)
				.texOffs(98, 0).addBox(-1.5F, -2.5F, 9F, 3F, 5F, 2F)
				.texOffs(108, 0).addBox(-2.75F, -3.5F, -8.5F, 1F, 3F, 3F)
				.texOffs(116, 0).addBox(1.75F, -3.5F, -8.5F, 1F, 3F, 3F)
				.texOffs(124, 0).addBox(-0.5F, -8.0F, -5F, 1F, 3F, 1F)
				.texOffs(128, 0).addBox(-0.5F, -7.0F, -4F, 1F, 2F, 1F)
				.texOffs(132, 0).addBox(-0.5F, -11.0F, -3F, 1F, 5F, 1F)
				.texOffs(136, 0).addBox(-0.5F, -9.0F, -2F, 1F, 3F, 1F)
				.texOffs(140, 0).addBox(-0.5F, -10.0F, -1F, 1F, 4F, 1F)
				.texOffs(144, 0).addBox(-0.5F, -7.0F, 0F, 1F, 1F, 1F)
				.texOffs(148, 0).addBox(-0.5F, -8.0F, 1F, 1F, 2F, 1F)
				.texOffs(152, 0).addBox(-0.5F, -7.0F, 2F, 1F, 1F, 1F)
				.texOffs(156, 0).addBox(-0.5F, 6.0F, -1F, 1F, 3F, 1F)
				.texOffs(160, 0).addBox(-0.5F, 6.0F, 0F, 1F, 4F, 1F)
				.texOffs(164, 0).addBox(-0.5F, 6.0F, 1F, 1F, 3F, 1F)
				.texOffs(168, 0).addBox(-0.5F, 6.0F, 2F, 1F, 2F, 1F)
				.texOffs(172, 0).addBox(-0.5F, 5.0F, 3F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 16.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(176, 0).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(186, 0).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(198, 0).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(208, 0).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(216, 0).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3.0F, 19.0F, -4F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(222, 0).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(232, 0).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(244, 0).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(0, 18).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(8, 18).addBox(4F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3.0F, 19.0F, -4F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(14, 18).addBox(-1F, -2.0F, 0F, 2F, 4F, 3F)
				.texOffs(24, 18).addBox(-0.5F, -4F, 2F, 1F, 5F, 1F)
				.texOffs(28, 18).addBox(-0.5F, -1F, 2F, 1F, 5F, 1F)
				.texOffs(32, 18).addBox(-0.5F, -4F, 3F, 1F, 5F, 1F)
				.texOffs(36, 18).addBox(-0.5F, -1F, 3F, 1F, 5F, 1F)
				.texOffs(40, 18).addBox(-0.5F, -4F, 4F, 1F, 4F, 1F)
				.texOffs(44, 18).addBox(-0.5F, 0F, 4F, 1F, 4F, 1F)
				.texOffs(48, 18).addBox(-0.5F, -5F, 5F, 1F, 4F, 1F)
				.texOffs(52, 18).addBox(-0.5F, 1F, 5F, 1F, 4F, 1F)
				.texOffs(56, 18).addBox(-0.5F, -5F, 6F, 1F, 2F, 1F)
				.texOffs(60, 18).addBox(-0.5F, 3F, 6F, 1F, 2F, 1F)
				.texOffs(64, 18).addBox(-0.5F, -6F, 7F, 1F, 2F, 1F)
				.texOffs(68, 18).addBox(-0.5F, 4F, 7F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 16.0F, 11F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition carp() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.5F, -12F, 4F, 5F, 2F)
				.texOffs(12, 0).addBox(-3.0F, -4.5F, -10F, 6F, 9F, 3F)
				.texOffs(30, 0).addBox(-4.0F, -6.5F, -7F, 8F, 13F, 4F)
				.texOffs(54, 0).addBox(-4.0F, -7.0F, -3F, 8F, 14F, 6F)
				.texOffs(82, 0).addBox(-3.5F, -5.5F, 3F, 7F, 11F, 4F)
				.texOffs(104, 0).addBox(-2.0F, -3.5F, 7F, 4F, 7F, 3F)
				.texOffs(118, 0).addBox(-1.5F, -2.5F, 10F, 3F, 5F, 2F)
				.texOffs(128, 0).addBox(-3.25F, -2.5F, -9.5F, 1F, 3F, 3F)
				.texOffs(136, 0).addBox(2.25F, -2.5F, -9.5F, 1F, 3F, 3F)
				.texOffs(144, 0).addBox(-0.5F, -8.5F, -4F, 1F, 2F, 1F)
				.texOffs(148, 0).addBox(-0.5F, -10.0F, -3F, 1F, 3F, 1F)
				.texOffs(152, 0).addBox(-0.5F, -10.0F, -2F, 1F, 3F, 1F)
				.texOffs(156, 0).addBox(-0.5F, -11.0F, -1F, 1F, 4F, 1F)
				.texOffs(160, 0).addBox(-0.5F, -11.0F, 0F, 1F, 4F, 1F)
				.texOffs(164, 0).addBox(-0.5F, -10.0F, 1F, 1F, 3F, 1F)
				.texOffs(168, 0).addBox(-0.5F, -10.0F, 2F, 1F, 3F, 1F)
				.texOffs(172, 0).addBox(-0.5F, -7.5F, 3F, 1F, 2F, 1F)
				.texOffs(176, 0).addBox(-0.5F, -7.5F, 4F, 1F, 2F, 1F)
				.texOffs(180, 0).addBox(-0.5F, -6.5F, 5F, 1F, 1F, 1F)
				.texOffs(184, 0).addBox(-0.5F, -6.5F, 6F, 1F, 1F, 1F)
				.texOffs(188, 0).addBox(-0.5F, 7.0F, 0F, 1F, 3F, 1F)
				.texOffs(192, 0).addBox(-0.5F, 7.0F, 1F, 1F, 4F, 1F)
				.texOffs(196, 0).addBox(-0.5F, 7.0F, 2F, 1F, 3F, 1F)
				.texOffs(200, 0).addBox(-0.5F, 5.5F, 3F, 1F, 2F, 1F)
				.texOffs(204, 0).addBox(-0.5F, 5.5F, 4F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 15.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(208, 0).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(218, 0).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(230, 0).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(240, 0).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(248, 0).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-4.0F, 19.5F, -5F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(0, 20).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(10, 20).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(22, 20).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(32, 20).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(40, 20).addBox(4F, 0F, 1.6F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(4.0F, 19.5F, -5F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(46, 20).addBox(-1F, -2.0F, 0F, 2F, 4F, 3F)
				.texOffs(56, 20).addBox(-0.5F, -4F, 2F, 1F, 5F, 1F)
				.texOffs(60, 20).addBox(-0.5F, -1F, 2F, 1F, 5F, 1F)
				.texOffs(64, 20).addBox(-0.5F, -4F, 3F, 1F, 5F, 1F)
				.texOffs(68, 20).addBox(-0.5F, -1F, 3F, 1F, 5F, 1F)
				.texOffs(72, 20).addBox(-0.5F, -4F, 4F, 1F, 4F, 1F)
				.texOffs(76, 20).addBox(-0.5F, 0F, 4F, 1F, 4F, 1F)
				.texOffs(80, 20).addBox(-0.5F, -5F, 5F, 1F, 4F, 1F)
				.texOffs(84, 20).addBox(-0.5F, 1F, 5F, 1F, 4F, 1F)
				.texOffs(88, 20).addBox(-0.5F, -5F, 6F, 1F, 2F, 1F)
				.texOffs(92, 20).addBox(-0.5F, 3F, 6F, 1F, 2F, 1F)
				.texOffs(96, 20).addBox(-0.5F, -6F, 7F, 1F, 2F, 1F)
				.texOffs(100, 20).addBox(-0.5F, 4F, 7F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 15.0F, 12F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition sturgeon() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-1.5F, -1.0F, -19F, 3F, 2F, 7F)
				.texOffs(20, 0).addBox(-2.5F, -2.0F, -12F, 5F, 4F, 3F)
				.texOffs(36, 0).addBox(-3.5F, -3.5F, -9F, 7F, 7F, 4F)
				.texOffs(58, 0).addBox(-4.0F, -4.0F, -5F, 8F, 8F, 9F)
				.texOffs(92, 0).addBox(-3.5F, -3.5F, 4F, 7F, 7F, 6F)
				.texOffs(118, 0).addBox(-2.5F, -2.5F, 10F, 5F, 5F, 5F)
				.texOffs(138, 0).addBox(-1.5F, -2.0F, 15F, 3F, 4F, 5F)
				.texOffs(154, 0).addBox(-2.75F, -2.0F, -11.5F, 1F, 3F, 3F)
				.texOffs(162, 0).addBox(1.75F, -2.0F, -11.5F, 1F, 3F, 3F)
				.texOffs(170, 0).addBox(-1F, -4.5F, -8F, 2F, 1F, 2F)
				.texOffs(178, 0).addBox(-1F, -5.0F, -5F, 2F, 1F, 2F)
				.texOffs(186, 0).addBox(-1F, -5.0F, -2F, 2F, 1F, 2F)
				.texOffs(194, 0).addBox(-1F, -5.0F, 1F, 2F, 1F, 2F)
				.texOffs(202, 0).addBox(-1F, -4.5F, 4F, 2F, 1F, 2F)
				.texOffs(210, 0).addBox(-1F, -4.5F, 7F, 2F, 1F, 2F)
				.texOffs(218, 0).addBox(-0.5F, -6.5F, 8F, 1F, 3F, 1F)
				.texOffs(222, 0).addBox(-0.5F, -7.5F, 9F, 1F, 4F, 1F)
				.texOffs(226, 0).addBox(-0.5F, -7.5F, 10F, 1F, 5F, 1F)
				.texOffs(230, 0).addBox(-0.5F, -6.5F, 11F, 1F, 4F, 1F)
				.texOffs(234, 0).addBox(-0.5F, -5.5F, 12F, 1F, 3F, 1F)
				.texOffs(238, 0).addBox(-0.5F, -4.5F, 13F, 1F, 2F, 1F)
				.texOffs(242, 0).addBox(-0.5F, 3.5F, 8F, 1F, 3F, 1F)
				.texOffs(246, 0).addBox(-0.5F, 3.5F, 9F, 1F, 4F, 1F)
				.texOffs(250, 0).addBox(-0.5F, 2.5F, 10F, 1F, 3F, 1F)
				.texOffs(0, 17).addBox(-0.5F, 2.5F, 11F, 1F, 2F, 1F)
				.texOffs(4, 17).addBox(-0.5F, 2.5F, 12F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(8, 17).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(18, 17).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(30, 17).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(40, 17).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(48, 17).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(54, 17).addBox(-6F, 0F, 2.0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-3.5F, 19.5F, -7F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(60, 17).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(70, 17).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(82, 17).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(92, 17).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(100, 17).addBox(4F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(106, 17).addBox(5F, 0F, 2.0F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(3.5F, 19.5F, -7F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(112, 17).addBox(-1F, -1.5F, 0F, 2F, 3F, 3F)
				.texOffs(122, 17).addBox(-0.5F, -3.2F, 2F, 1F, 4F, 1F)
				.texOffs(126, 17).addBox(-0.5F, -4.0F, 3F, 1F, 5F, 1F)
				.texOffs(130, 17).addBox(-0.5F, -4.800000000000001F, 4F, 1F, 7F, 1F)
				.texOffs(134, 17).addBox(-0.5F, -6.4F, 5F, 1F, 9F, 1F)
				.texOffs(138, 17).addBox(-0.5F, -8.0F, 6F, 1F, 12F, 1F)
				.texOffs(142, 17).addBox(-0.5F, -8.8F, 7F, 1F, 14F, 1F),
				PartPose.offsetAndRotation(0F, 18.0F, 20F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition tuna() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-2.0F, -2.5F, -17F, 4F, 5F, 3F)
				.texOffs(14, 0).addBox(-3.5F, -4.5F, -14F, 7F, 9F, 4F)
				.texOffs(36, 0).addBox(-5.0F, -6.5F, -10F, 10F, 13F, 4F)
				.texOffs(64, 0).addBox(-5.5F, -7.5F, -6F, 11F, 15F, 7F)
				.texOffs(100, 0).addBox(-4.5F, -6.0F, 1F, 9F, 12F, 5F)
				.texOffs(128, 0).addBox(-3.0F, -4.0F, 6F, 6F, 8F, 4F)
				.texOffs(148, 0).addBox(-1.5F, -2.0F, 10F, 3F, 4F, 4F)
				.texOffs(162, 0).addBox(-1.0F, -1.5F, 14F, 2F, 3F, 3F)
				.texOffs(172, 0).addBox(-3.75F, -4.5F, -13.5F, 1F, 3F, 3F)
				.texOffs(180, 0).addBox(2.75F, -4.5F, -13.5F, 1F, 3F, 3F)
				.texOffs(188, 0).addBox(-0.5F, -10.5F, -8F, 1F, 4F, 1F)
				.texOffs(192, 0).addBox(-0.5F, -11.5F, -7F, 1F, 5F, 1F)
				.texOffs(196, 0).addBox(-0.5F, -14.5F, -6F, 1F, 7F, 1F)
				.texOffs(200, 0).addBox(-0.5F, -13.5F, -5F, 1F, 6F, 1F)
				.texOffs(204, 0).addBox(-0.5F, -12.5F, -4F, 1F, 5F, 1F)
				.texOffs(208, 0).addBox(-0.5F, -11.5F, -3F, 1F, 4F, 1F)
				.texOffs(212, 0).addBox(-0.5F, -10.5F, -2F, 1F, 3F, 1F)
				.texOffs(216, 0).addBox(-0.5F, -9.5F, -1F, 1F, 2F, 1F)
				.texOffs(220, 0).addBox(-0.5F, 6.0F, 5F, 1F, 3F, 1F)
				.texOffs(224, 0).addBox(-0.5F, 4.0F, 6F, 1F, 4F, 1F)
				.texOffs(228, 0).addBox(-0.5F, 4.0F, 7F, 1F, 3F, 1F)
				.texOffs(232, 0).addBox(-0.5F, 4.0F, 8F, 1F, 2F, 1F)
				.texOffs(236, 0).addBox(-0.5F, 4.0F, 9F, 1F, 1F, 1F)
				.texOffs(240, 0).addBox(-0.5F, -5.0F, 7F, 1F, 1F, 1F)
				.texOffs(244, 0).addBox(-0.5F, 4.0F, 7F, 1F, 1F, 1F)
				.texOffs(248, 0).addBox(-0.5F, -5.0F, 9F, 1F, 1F, 1F)
				.texOffs(252, 0).addBox(-0.5F, 4.0F, 9F, 1F, 1F, 1F)
				.texOffs(0, 22).addBox(-0.5F, -3.0F, 11F, 1F, 1F, 1F)
				.texOffs(4, 22).addBox(-0.5F, 2.0F, 11F, 1F, 1F, 1F)
				.texOffs(8, 22).addBox(-0.5F, -3.0F, 13F, 1F, 1F, 1F)
				.texOffs(12, 22).addBox(-0.5F, 2.0F, 13F, 1F, 1F, 1F),
				PartPose.offsetAndRotation(0F, 14.5F, 0F, 0F, 0F, 0F));
		PartDefinition p_right_fin = root.addOrReplaceChild("right_fin", CubeListBuilder.create()
				.texOffs(16, 22).addBox(-1F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(26, 22).addBox(-2F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(38, 22).addBox(-3F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(48, 22).addBox(-4F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(56, 22).addBox(-5F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(62, 22).addBox(-6F, 0F, 2.0F, 1F, 1F, 2F)
				.texOffs(68, 22).addBox(-7F, 0F, 2.4000000000000004F, 1F, 1F, 2F)
				.texOffs(74, 22).addBox(-8F, 0F, 2.8000000000000003F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(-5.0F, 19.0F, -8F, 0F, 0.55F, -0.45F));
		PartDefinition p_left_fin = root.addOrReplaceChild("left_fin", CubeListBuilder.create()
				.texOffs(80, 22).addBox(0F, 0F, 0.0F, 1F, 1F, 4F)
				.texOffs(90, 22).addBox(1F, 0F, 0.4F, 1F, 1F, 5F)
				.texOffs(102, 22).addBox(2F, 0F, 0.8F, 1F, 1F, 4F)
				.texOffs(112, 22).addBox(3F, 0F, 1.2000000000000002F, 1F, 1F, 3F)
				.texOffs(120, 22).addBox(4F, 0F, 1.6F, 1F, 1F, 2F)
				.texOffs(126, 22).addBox(5F, 0F, 2.0F, 1F, 1F, 2F)
				.texOffs(132, 22).addBox(6F, 0F, 2.4000000000000004F, 1F, 1F, 2F)
				.texOffs(138, 22).addBox(7F, 0F, 2.8000000000000003F, 1F, 1F, 2F),
				PartPose.offsetAndRotation(5.0F, 19.0F, -8F, 0F, -0.55F, 0.45F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(144, 22).addBox(-1F, -1.0F, 0F, 2F, 2F, 3F)
				.texOffs(154, 22).addBox(-0.5F, -4F, 2F, 1F, 5F, 1F)
				.texOffs(158, 22).addBox(-0.5F, -1F, 2F, 1F, 5F, 1F)
				.texOffs(162, 22).addBox(-0.5F, -4F, 3F, 1F, 5F, 1F)
				.texOffs(166, 22).addBox(-0.5F, -1F, 3F, 1F, 5F, 1F)
				.texOffs(170, 22).addBox(-0.5F, -4F, 4F, 1F, 4F, 1F)
				.texOffs(174, 22).addBox(-0.5F, 0F, 4F, 1F, 4F, 1F)
				.texOffs(178, 22).addBox(-0.5F, -5F, 5F, 1F, 4F, 1F)
				.texOffs(182, 22).addBox(-0.5F, 1F, 5F, 1F, 4F, 1F)
				.texOffs(186, 22).addBox(-0.5F, -5F, 6F, 1F, 2F, 1F)
				.texOffs(190, 22).addBox(-0.5F, 3F, 6F, 1F, 2F, 1F)
				.texOffs(194, 22).addBox(-0.5F, -6F, 7F, 1F, 2F, 1F)
				.texOffs(198, 22).addBox(-0.5F, 4F, 7F, 1F, 2F, 1F),
				PartPose.offsetAndRotation(0F, 14.5F, 17F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}

	public static LayerDefinition red_panda() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		PartDefinition p_body = root.addOrReplaceChild("body", CubeListBuilder.create()
				.texOffs(0, 0).addBox(-7F, -6F, -10F, 14F, 12F, 20F),
				PartPose.offsetAndRotation(0F, 12F, 0F, 0F, 0F, 0F));
		PartDefinition p_head = root.addOrReplaceChild("head", CubeListBuilder.create()
				.texOffs(68, 0).addBox(-8F, -7F, -9F, 16F, 13F, 10F)
				.texOffs(120, 0).addBox(-3F, 1F, -12F, 6F, 5F, 3F)
				.texOffs(138, 0).addBox(-9F, -11F, -5F, 5F, 5F, 2F)
				.texOffs(152, 0).addBox(4F, -11F, -5F, 5F, 5F, 2F),
				PartPose.offsetAndRotation(0F, 9F, -10F, 0F, 0F, 0F));
		PartDefinition p_tail = root.addOrReplaceChild("tail", CubeListBuilder.create()
				.texOffs(166, 0).addBox(-4F, -4F, 0F, 8F, 8F, 12F)
				.texOffs(206, 0).addBox(-3.5F, -3.5F, 12F, 7F, 7F, 10F),
				PartPose.offsetAndRotation(0F, 9F, 9F, 0.3F, 0F, 0F));
		PartDefinition p_right_front_leg = root.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
				.texOffs(0, 32).addBox(-3F, 0F, -3F, 6F, 7F, 6F),
				PartPose.offsetAndRotation(-4.5F, 17F, -6F, 0F, 0F, 0F));
		PartDefinition p_left_front_leg = root.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
				.texOffs(24, 32).addBox(-3F, 0F, -3F, 6F, 7F, 6F),
				PartPose.offsetAndRotation(4.5F, 17F, -6F, 0F, 0F, 0F));
		PartDefinition p_right_hind_leg = root.addOrReplaceChild("right_hind_leg", CubeListBuilder.create()
				.texOffs(48, 32).addBox(-3F, 0F, -3F, 6F, 7F, 6F),
				PartPose.offsetAndRotation(-4.5F, 17F, 6F, 0F, 0F, 0F));
		PartDefinition p_left_hind_leg = root.addOrReplaceChild("left_hind_leg", CubeListBuilder.create()
				.texOffs(72, 32).addBox(-3F, 0F, -3F, 6F, 7F, 6F),
				PartPose.offsetAndRotation(4.5F, 17F, 6F, 0F, 0F, 0F));
		PartDefinition p_collar = p_head.addOrReplaceChild("collar", CubeListBuilder.create()
				.texOffs(96, 32).addBox(-8.5F, 4F, -1.5F, 17F, 3F, 2F),
				PartPose.offsetAndRotation(0F, 0F, 0F, 0F, 0F, 0F));
		return LayerDefinition.create(mesh, 256, 256);
	}
}
