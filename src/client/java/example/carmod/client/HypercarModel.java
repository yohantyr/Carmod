package com.example.carmod.client;

import com.example.carmod.CarMod;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;

/**
 * Lamborghini Terzo Millennio style hypercar: a low graphite wedge with a raked canopy, raised front
 * wings, big rear haunches, orange accents and red lamp signatures, on orange-spoked wheels.
 * About 60 parts built from rotated boxes. Front of the car is -Z. Texture is 512x256 and was
 * generated together with this class, so the UVs line up.
 */
public class HypercarModel extends EntityModel<CarRenderState> {
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(CarMod.id("hypercar"), "main");

	private final ModelPart[] wheels;

	public HypercarModel(ModelPart root) {
		super(root);
		this.wheels = new ModelPart[] {
			root.getChild("wheel_fl"), root.getChild("wheel_fr"),
			root.getChild("wheel_rl"), root.getChild("wheel_rr")
		};
	}

	private static float rad(float degrees) {
		return degrees * Mth.DEG_TO_RAD;
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		root.addOrReplaceChild("tub", CubeListBuilder.create().texOffs(0, 0).addBox(-10f, -1.5f, -25f, 20f, 3f, 50f), PartPose.offset(0f, 21f, 0f));
		root.addOrReplaceChild("sill_l", CubeListBuilder.create().texOffs(140, 0).addBox(-1f, -1.5f, -11f, 2f, 3f, 22f), PartPose.offset(-11.2f, 20.5f, -1f));
		root.addOrReplaceChild("sill_r", CubeListBuilder.create().texOffs(140, 0).addBox(-1f, -1.5f, -11f, 2f, 3f, 22f), PartPose.offset(11.2f, 20.5f, -1f));
		root.addOrReplaceChild("mid_body", CubeListBuilder.create().texOffs(188, 0).addBox(-11f, -1.5f, -11f, 22f, 3f, 22f), PartPose.offset(0f, 17.8f, -1f));
		root.addOrReplaceChild("shoulder_l", CubeListBuilder.create().texOffs(276, 0).addBox(-1.5f, -0.5f, -11f, 3f, 1f, 22f), PartPose.offsetAndRotation(-9.5f, 15.8f, -1f, rad(0f), rad(0f), rad(-6f)));
		root.addOrReplaceChild("shoulder_r", CubeListBuilder.create().texOffs(276, 0).addBox(-1.5f, -0.5f, -11f, 3f, 1f, 22f), PartPose.offsetAndRotation(9.5f, 15.8f, -1f, rad(0f), rad(0f), rad(6f)));
		root.addOrReplaceChild("intake_l", CubeListBuilder.create().texOffs(406, 53).addBox(-0.5f, -1.5f, -4.5f, 1f, 3f, 9f), PartPose.offset(-11.6f, 17.8f, 3.5f));
		root.addOrReplaceChild("intake_r", CubeListBuilder.create().texOffs(406, 53).addBox(-0.5f, -1.5f, -4.5f, 1f, 3f, 9f), PartPose.offset(11.6f, 17.8f, 3.5f));
		root.addOrReplaceChild("mirror_l", CubeListBuilder.create().texOffs(270, 71).addBox(-1.5f, -1f, -1f, 3f, 2f, 2f), PartPose.offset(-9.6f, 14.4f, -4.5f));
		root.addOrReplaceChild("mirror_r", CubeListBuilder.create().texOffs(270, 71).addBox(-1.5f, -1f, -1f, 3f, 2f, 2f), PartPose.offset(9.6f, 14.4f, -4.5f));
		root.addOrReplaceChild("splitter", CubeListBuilder.create().texOffs(164, 71).addBox(-12f, -0.5f, -2.5f, 24f, 1f, 5f), PartPose.offset(0f, 22.1f, -26.5f));
		root.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(0, 71).addBox(-9f, -1.5f, -3.5f, 18f, 3f, 7f), PartPose.offset(0f, 20f, -24.5f));
		root.addOrReplaceChild("front_core", CubeListBuilder.create().texOffs(210, 53).addBox(-8.5f, -1f, -6f, 17f, 2f, 12f), PartPose.offset(0f, 19.8f, -17f));
		root.addOrReplaceChild("badge", CubeListBuilder.create().texOffs(288, 71).addBox(-1f, -0.5f, -0.5f, 2f, 1f, 1f), PartPose.offset(0f, 18.6f, -28.4f));
		root.addOrReplaceChild("light_f_l", CubeListBuilder.create().texOffs(280, 71).addBox(-0.5f, -1.5f, -0.5f, 1f, 3f, 1f), PartPose.offset(-7.5f, 20f, -28.4f));
		root.addOrReplaceChild("light_f_r", CubeListBuilder.create().texOffs(280, 71).addBox(-0.5f, -1.5f, -0.5f, 1f, 3f, 1f), PartPose.offset(7.5f, 20f, -28.4f));
		root.addOrReplaceChild("light_arm_l", CubeListBuilder.create().texOffs(284, 71).addBox(-0.5f, -1f, -0.5f, 1f, 2f, 1f), PartPose.offsetAndRotation(-8.6f, 19f, -28.3f, rad(0f), rad(0f), rad(-35f)));
		root.addOrReplaceChild("light_arm_r", CubeListBuilder.create().texOffs(284, 71).addBox(-0.5f, -1f, -0.5f, 1f, 2f, 1f), PartPose.offsetAndRotation(8.6f, 19f, -28.3f, rad(0f), rad(0f), rad(35f)));
		root.addOrReplaceChild("front_slot_l", CubeListBuilder.create().texOffs(294, 71).addBox(-2f, -0.5f, -0.5f, 4f, 1f, 1f), PartPose.offset(-4f, 20.8f, -28.5f));
		root.addOrReplaceChild("front_slot_r", CubeListBuilder.create().texOffs(294, 71).addBox(-2f, -0.5f, -0.5f, 4f, 1f, 1f), PartPose.offset(4f, 20.8f, -28.5f));
		root.addOrReplaceChild("hood", CubeListBuilder.create().texOffs(268, 53).addBox(-8f, -0.5f, -6.5f, 16f, 1f, 13f), PartPose.offsetAndRotation(0f, 18.6f, -16.75f, rad(11f), rad(0f), rad(0f)));
		root.addOrReplaceChild("hood_vent", CubeListBuilder.create().texOffs(240, 71).addBox(-3f, -0.5f, -2f, 6f, 1f, 4f), PartPose.offsetAndRotation(0f, 17.2f, -14.5f, rad(11f), rad(0f), rad(0f)));
		root.addOrReplaceChild("wing_top_l", CubeListBuilder.create().texOffs(174, 53).addBox(-2.5f, -1f, -6.5f, 5f, 2f, 13f), PartPose.offset(-11.4f, 14.4f, -14.5f));
		root.addOrReplaceChild("wing_top_r", CubeListBuilder.create().texOffs(174, 53).addBox(-2.5f, -1f, -6.5f, 5f, 2f, 13f), PartPose.offset(11.4f, 14.4f, -14.5f));
		root.addOrReplaceChild("wing_front_l", CubeListBuilder.create().texOffs(50, 71).addBox(-2.5f, -0.5f, -3.5f, 5f, 1f, 7f), PartPose.offsetAndRotation(-11.4f, 15.7f, -24.5f, rad(22f), rad(0f), rad(0f)));
		root.addOrReplaceChild("wing_front_r", CubeListBuilder.create().texOffs(50, 71).addBox(-2.5f, -0.5f, -3.5f, 5f, 1f, 7f), PartPose.offsetAndRotation(11.4f, 15.7f, -24.5f, rad(22f), rad(0f), rad(0f)));
		root.addOrReplaceChild("wing_inner_l", CubeListBuilder.create().texOffs(82, 53).addBox(-0.5f, -2.5f, -6f, 1f, 5f, 12f), PartPose.offset(-8.6f, 17.1f, -16f));
		root.addOrReplaceChild("wing_inner_r", CubeListBuilder.create().texOffs(82, 53).addBox(-0.5f, -2.5f, -6f, 1f, 5f, 12f), PartPose.offset(8.6f, 17.1f, -16f));
		root.addOrReplaceChild("windshield", CubeListBuilder.create().texOffs(326, 53).addBox(-7f, -0.5f, -6f, 14f, 1f, 12f), PartPose.offsetAndRotation(0f, 14.95f, -5f, rad(21.3f), rad(0f), rad(0f)));
		root.addOrReplaceChild("a_pillar_l", CubeListBuilder.create().texOffs(378, 53).addBox(-1f, -0.5f, -6f, 2f, 1f, 12f), PartPose.offsetAndRotation(-7.3f, 14.9f, -5f, rad(21.3f), rad(3f), rad(0f)));
		root.addOrReplaceChild("a_pillar_r", CubeListBuilder.create().texOffs(378, 53).addBox(-1f, -0.5f, -6f, 2f, 1f, 12f), PartPose.offsetAndRotation(7.3f, 14.9f, -5f, rad(21.3f), rad(-3f), rad(0f)));
		root.addOrReplaceChild("roof", CubeListBuilder.create().texOffs(426, 53).addBox(-6.5f, -0.5f, -5f, 13f, 1f, 10f), PartPose.offset(0f, 11.9f, 5.5f));
		root.addOrReplaceChild("side_glass_l", CubeListBuilder.create().texOffs(108, 53).addBox(-0.5f, -2f, -6f, 1f, 4f, 12f), PartPose.offsetAndRotation(-7f, 13.9f, 3.5f, rad(0f), rad(0f), rad(26f)));
		root.addOrReplaceChild("side_glass_r", CubeListBuilder.create().texOffs(108, 53).addBox(-0.5f, -2f, -6f, 1f, 4f, 12f), PartPose.offsetAndRotation(7f, 13.9f, 3.5f, rad(0f), rad(0f), rad(-26f)));
		root.addOrReplaceChild("engine_cover", CubeListBuilder.create().texOffs(0, 53).addBox(-5.5f, -0.5f, -8.5f, 11f, 1f, 17f), PartPose.offsetAndRotation(0f, 14.4f, 18.75f, rad(-17.2f), rad(0f), rad(0f)));
		root.addOrReplaceChild("buttress_l", CubeListBuilder.create().texOffs(356, 0).addBox(-1f, -1f, -8.5f, 2f, 2f, 17f), PartPose.offsetAndRotation(-6.6f, 13.6f, 18.75f, rad(-17.2f), rad(0f), rad(0f)));
		root.addOrReplaceChild("buttress_r", CubeListBuilder.create().texOffs(356, 0).addBox(-1f, -1f, -8.5f, 2f, 2f, 17f), PartPose.offsetAndRotation(6.6f, 13.6f, 18.75f, rad(-17.2f), rad(0f), rad(0f)));
		root.addOrReplaceChild("rear_body", CubeListBuilder.create().texOffs(394, 0).addBox(-9f, -2.5f, -7f, 18f, 5f, 14f), PartPose.offset(0f, 17.5f, 15f));
		root.addOrReplaceChild("haunch_top_l", CubeListBuilder.create().texOffs(134, 53).addBox(-3f, -1f, -7f, 6f, 2f, 14f), PartPose.offset(-11.5f, 13f, 15f));
		root.addOrReplaceChild("haunch_top_r", CubeListBuilder.create().texOffs(134, 53).addBox(-3f, -1f, -7f, 6f, 2f, 14f), PartPose.offset(11.5f, 13f, 15f));
		root.addOrReplaceChild("haunch_inner_l", CubeListBuilder.create().texOffs(458, 0).addBox(-0.5f, -3f, -6.5f, 1f, 6f, 13f), PartPose.offset(-8.6f, 16.5f, 15f));
		root.addOrReplaceChild("haunch_inner_r", CubeListBuilder.create().texOffs(458, 0).addBox(-0.5f, -3f, -6.5f, 1f, 6f, 13f), PartPose.offset(8.6f, 16.5f, 15f));
		root.addOrReplaceChild("haunch_back_l", CubeListBuilder.create().texOffs(222, 71).addBox(-3f, -1.5f, -1.5f, 6f, 3f, 3f), PartPose.offset(-11.5f, 15f, 21.5f));
		root.addOrReplaceChild("haunch_back_r", CubeListBuilder.create().texOffs(222, 71).addBox(-3f, -1.5f, -1.5f, 6f, 3f, 3f), PartPose.offset(11.5f, 15f, 21.5f));
		root.addOrReplaceChild("tail_deck", CubeListBuilder.create().texOffs(118, 71).addBox(-9f, -1f, -2.5f, 18f, 2f, 5f), PartPose.offset(0f, 17.5f, 25.5f));
		root.addOrReplaceChild("light_tail", CubeListBuilder.create().texOffs(304, 71).addBox(-8f, -0.5f, -0.5f, 16f, 1f, 1f), PartPose.offset(0f, 17.8f, 28.2f));
		root.addOrReplaceChild("diffuser", CubeListBuilder.create().texOffs(74, 71).addBox(-8f, -1f, -3f, 16f, 2f, 6f), PartPose.offset(0f, 21f, 25f));
		root.addOrReplaceChild("exhaust_l", CubeListBuilder.create().texOffs(260, 71).addBox(-1.5f, -1.5f, -1f, 3f, 3f, 2f), PartPose.offset(-3.5f, 19.2f, 28.2f));
		root.addOrReplaceChild("exhaust_r", CubeListBuilder.create().texOffs(260, 71).addBox(-1.5f, -1.5f, -1f, 3f, 3f, 2f), PartPose.offset(3.5f, 19.2f, 28.2f));
		root.addOrReplaceChild("wheel_fl", CubeListBuilder.create().texOffs(56, 53).addBox(-2f, -4.5f, -4.5f, 4f, 9f, 9f), PartPose.offset(-11.2f, 19.5f, -17f));
		root.addOrReplaceChild("wheel_fr", CubeListBuilder.create().texOffs(56, 53).addBox(-2f, -4.5f, -4.5f, 4f, 9f, 9f), PartPose.offset(11.2f, 19.5f, -17f));
		root.addOrReplaceChild("wheel_rl", CubeListBuilder.create().texOffs(326, 0).addBox(-2.5f, -5f, -5f, 5f, 10f, 10f), PartPose.offset(-11.5f, 19f, 15f));
		root.addOrReplaceChild("wheel_rr", CubeListBuilder.create().texOffs(326, 0).addBox(-2.5f, -5f, -5f, 5f, 10f, 10f), PartPose.offset(11.5f, 19f, 15f));

		return LayerDefinition.create(mesh, 512, 256);
	}

	@Override
	public void setupAnim(CarRenderState state) {
		super.setupAnim(state);
		float rot = state.wheelSpin * Mth.DEG_TO_RAD;
		for (ModelPart wheel : wheels) {
			wheel.xRot = rot;
		}
	}
}
