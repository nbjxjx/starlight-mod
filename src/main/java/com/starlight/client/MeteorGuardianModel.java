package com.starlight.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class MeteorGuardianModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart leftLeg;
	private final ModelPart rightLeg;

	public MeteorGuardianModel(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.leftLeg = root.getChild("left_leg");
		this.rightLeg = root.getChild("right_leg");
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-5F, -10F, -5F, 10F, 10F, 10F), PartPose.offset(0F, -4F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 20).addBox(-9F, 0F, -5F, 18F, 18F, 10F), PartPose.offset(0F, -4F, 0F));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(56, 20).addBox(-3F, 0F, -3F, 6F, 10F, 6F), PartPose.offset(5F, 14F, 0F));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(80, 20).addBox(-3F, 0F, -3F, 6F, 10F, 6F), PartPose.offset(-5F, 14F, 0F));
		root.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(0, 48).addBox(0F, 0F, -3F, 5F, 10F, 6F), PartPose.offset(9F, -3F, 0F));
		root.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(24, 48).addBox(-5F, 0F, -3F, 5F, 10F, 6F), PartPose.offset(-9F, -3F, 0F));
		return LayerDefinition.create(mesh, 128, 64);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
		this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
		this.leftLeg.xRot = Mth.cos(state.walkAnimationPos * 0.66F + Mth.PI) * 1.2F * state.walkAnimationSpeed;
		this.rightLeg.xRot = Mth.cos(state.walkAnimationPos * 0.66F) * 1.2F * state.walkAnimationSpeed;
	}
}
