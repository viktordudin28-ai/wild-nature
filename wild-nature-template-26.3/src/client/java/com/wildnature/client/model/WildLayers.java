package com.wildnature.client.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class WildLayers {
	public static LayerDefinition duck() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -4, 6, 6, 8), PartPose.offset(0, 18, 0));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0).addBox(-2, -4, -3, 4, 4, 4), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(44, 0).addBox(-1, -2, -5, 2, 1, 2), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 0).addBox(-2, -1, 0, 4, 1, 3), PartPose.offset(0, 16, 4));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(66, 0).addBox(-1, 0, -1, 1, 3, 2), PartPose.offset(-1, 21, 0));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(72, 0).addBox(0, 0, -1, 1, 3, 2), PartPose.offset(1, 21, 0));
		root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(78, 0).addBox(-1, 0, -3, 1, 5, 6), PartPose.offset(-3, 16, 0));
		root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(92, 0).addBox(0, 0, -3, 1, 5, 6), PartPose.offset(3, 16, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition eagle() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -4, 6, 6, 8), PartPose.offset(0, 18, 0));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0).addBox(-2, -4, -3, 4, 4, 4), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(44, 0).addBox(-1, -2, -5, 2, 2, 2), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 0).addBox(-2, -1, 0, 4, 1, 5), PartPose.offset(0, 16, 4));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(70, 0).addBox(-1, 0, -1, 1, 3, 2), PartPose.offset(-1, 21, 0));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(76, 0).addBox(0, 0, -1, 1, 3, 2), PartPose.offset(1, 21, 0));
		root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(82, 0).addBox(-9, 0, -3, 9, 1, 6), PartPose.offset(-3, 16, 0));
		root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(0, 14).addBox(0, 0, -3, 9, 1, 6), PartPose.offset(3, 16, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition owl() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -4, 6, 6, 8), PartPose.offset(0, 18, 0));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0).addBox(-3, -6, -4, 6, 6, 6), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(52, 0).addBox(-1, -3, -6, 2, 2, 2), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(60, 0).addBox(-2, -1, 0, 4, 1, 3), PartPose.offset(0, 16, 4));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(74, 0).addBox(-1, 0, -1, 1, 3, 2), PartPose.offset(-1, 21, 0));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(80, 0).addBox(0, 0, -1, 1, 3, 2), PartPose.offset(1, 21, 0));
		root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(86, 0).addBox(-1, 0, -3, 1, 5, 6), PartPose.offset(-3, 16, 0));
		root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(100, 0).addBox(0, 0, -3, 1, 5, 6), PartPose.offset(3, 16, 0));
		root.addOrReplaceChild("ear_r", CubeListBuilder.create().texOffs(114, 0).addBox(-3, -8, -3, 1, 2, 2), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("ear_l", CubeListBuilder.create().texOffs(120, 0).addBox(2, -8, -3, 1, 2, 2), PartPose.offset(0, 16, -3));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition bullfinch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -4, 6, 6, 8), PartPose.offset(0, 18, 0));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0).addBox(-2, -4, -3, 4, 4, 4), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("beak", CubeListBuilder.create().texOffs(44, 0).addBox(-1, -2, -5, 2, 2, 2), PartPose.offset(0, 16, -3));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(52, 0).addBox(-2, -1, 0, 4, 1, 3), PartPose.offset(0, 16, 4));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(66, 0).addBox(-1, 0, -1, 1, 3, 2), PartPose.offset(-1, 21, 0));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(72, 0).addBox(0, 0, -1, 1, 3, 2), PartPose.offset(1, 21, 0));
		root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(78, 0).addBox(-1, 0, -3, 1, 5, 6), PartPose.offset(-3, 16, 0));
		root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(92, 0).addBox(0, 0, -3, 1, 5, 6), PartPose.offset(3, 16, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition pike() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -1, -6, 2, 3, 12), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(28, 0).addBox(-1, 0, -10, 2, 1, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(40, 0).addBox(0, -3, -2, 1, 2, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(50, 0).addBox(-3, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(60, 0).addBox(1, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(70, 0).addBox(0, -2, 0, 1, 5, 4), PartPose.offset(0, 21, 6));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition catfish() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -2, -6, 4, 4, 12), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(32, 0).addBox(-2, -1, -7, 4, 2, 1), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(42, 0).addBox(0, -4, -2, 1, 2, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(52, 0).addBox(-4, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(62, 0).addBox(2, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(72, 0).addBox(0, -3, 0, 1, 6, 4), PartPose.offset(0, 21, 6));
		root.addOrReplaceChild("whisker_r", CubeListBuilder.create().texOffs(82, 0).addBox(-5, 1, -7, 3, 1, 1), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("whisker_l", CubeListBuilder.create().texOffs(90, 0).addBox(2, 1, -7, 3, 1, 1), PartPose.offset(0, 21, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition perch() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -2, -3, 2, 4, 7), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(18, 0).addBox(-1, -1, -5, 2, 2, 2), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(26, 0).addBox(0, -5, -2, 1, 3, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(36, 0).addBox(-3, 1, -1, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(46, 0).addBox(1, 1, -1, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(56, 0).addBox(0, -3, 0, 1, 6, 4), PartPose.offset(0, 21, 4));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition carp() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -2, -4, 3, 5, 9), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(24, 0).addBox(-1, -1, -6, 3, 3, 2), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(34, 0).addBox(0, -4, -2, 1, 2, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(44, 0).addBox(-3, 1, -2, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(54, 0).addBox(2, 1, -2, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(64, 0).addBox(0, -3, 0, 1, 7, 4), PartPose.offset(0, 21, 5));
		root.addOrReplaceChild("whisker_r", CubeListBuilder.create().texOffs(74, 0).addBox(-4, 1, -6, 3, 1, 1), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("whisker_l", CubeListBuilder.create().texOffs(82, 0).addBox(2, 1, -6, 3, 1, 1), PartPose.offset(0, 21, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition sturgeon() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-1, -1, -7, 3, 3, 15), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(36, 0).addBox(-1, 0, -12, 3, 1, 5), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(52, 0).addBox(0, -3, -2, 1, 2, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(62, 0).addBox(-3, 1, -5, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(72, 0).addBox(2, 1, -5, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(82, 0).addBox(0, -2, 0, 1, 5, 4), PartPose.offset(0, 21, 8));
		root.addOrReplaceChild("whisker_r", CubeListBuilder.create().texOffs(92, 0).addBox(-4, 1, -12, 3, 1, 1), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("whisker_l", CubeListBuilder.create().texOffs(100, 0).addBox(2, 1, -12, 3, 1, 1), PartPose.offset(0, 21, 0));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition tuna() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2, -3, -6, 5, 6, 13), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(36, 0).addBox(-2, -2, -8, 5, 4, 2), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(50, 0).addBox(0, -6, -2, 1, 3, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(60, 0).addBox(-4, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(70, 0).addBox(3, 1, -4, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(80, 0).addBox(0, -4, 0, 1, 8, 4), PartPose.offset(0, 21, 7));
		return LayerDefinition.create(mesh, 128, 128);
	}

	public static LayerDefinition shark() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3, -3, -9, 6, 6, 18), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(48, 0).addBox(-3, -2, -12, 6, 4, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("dorsal", CubeListBuilder.create().texOffs(66, 0).addBox(0, -9, -2, 1, 6, 4), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_r", CubeListBuilder.create().texOffs(76, 0).addBox(-5, 1, -7, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("side_l", CubeListBuilder.create().texOffs(86, 0).addBox(3, 1, -7, 2, 1, 3), PartPose.offset(0, 21, 0));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(96, 0).addBox(0, -4, 0, 1, 8, 4), PartPose.offset(0, 21, 9));
		return LayerDefinition.create(mesh, 128, 128);
	}
}
