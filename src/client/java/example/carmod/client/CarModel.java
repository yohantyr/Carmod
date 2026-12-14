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

/** Simple boxy car. Front of the car is -Z in model space. Texture is 128x128. */
public class CarModel extends EntityModel<CarRenderState> {
	public static final ModelLayerLocation LAYER = new ModelLayerLocation(CarMod.id("car"), "main");

	private final ModelPart[] wheels;

	public CarModel(ModelPart root) {
		super(root);
		this.wheels = new ModelPart[] {
			root.getChild("wheel_fl"), root.getChild("wheel_fr"),
			root.getChild("wheel_rl"), root.getChild("wheel_rr")
		};
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		root.addOrReplaceChild("chassis",
			CubeListBuilder.create().texOffs(0, 0).addBox(-10, -9, -18, 20, 5, 36),
			PartPose.offset(0, 24, 0));

		// cabin sits toward the rear so the hood is at the front (-Z)
		root.addOrReplaceChild("cabin",
			CubeListBuilder.create().texOffs(0, 41).addBox(-8, -15, -4, 16, 6, 16),
			PartPose.offset(0, 24, 0));

		wheel(root, "wheel_fl", -11.5f, -11f);
		wheel(root, "wheel_fr", 11.5f, -11f);
		wheel(root, "wheel_rl", -11.5f, 11f);
		wheel(root, "wheel_rr", 11.5f, 11f);

		return LayerDefinition.create(mesh, 128, 128);
	}

	private static void wheel(PartDefinition root, String name, float x, float z) {
		root.addOrReplaceChild(name,
			CubeListBuilder.create().texOffs(0, 65).addBox(-1.5f, -4, -4, 3, 8, 8),
			PartPose.offset(x, 20, z));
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
