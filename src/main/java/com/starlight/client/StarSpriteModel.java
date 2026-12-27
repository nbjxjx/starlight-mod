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

public class StarSpriteModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart head;
	private final ModelPart leftLeg;
	private final ModelPart rightLeg;

	public StarSpriteModel(ModelPart root) {
		super(root);
		this.head = root.getChild("head");
		this.leftLeg = root.getChild("left_leg");
		this.rightLeg = root.getChild("right_leg");
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -8F, -4F, 8F, 8F, 8F), PartPose.offset(0F, 19F, 0F));
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 16).addBox(-3F, 0F, -2F, 6F, 3F, 4F), PartPose.offset(0F, 19F, 0F));
		root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(20, 16).addBox(-1F, 0F, -1F, 2F, 2F, 2F), PartPose.offset(1.5F, 22F, 0F));
		root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(28, 16).addBox(-1F, 0F, -1F, 2F, 2F, 2F), PartPose.offset(-1.5F, 22F, 0F));
		root.addOrReplaceChild("antenna", CubeListBuilder.create().texOffs(36, 16).addBox(-0.5F, -12F, -0.5F, 1F, 4F, 1F), PartPose.offset(0F, 19F, 0F));
		root.addOrReplaceChild("star", CubeListBuilder.create().texOffs(40, 16).addBox(-1.5F, -15F, -1.5F, 3F, 3F, 3F), PartPose.offset(0F, 19F, 0F));
		return LayerDefinition.create(mesh, 64, 32);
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
