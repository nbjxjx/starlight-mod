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

public class FinlessPorpoiseModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart tail;

	public FinlessPorpoiseModel(ModelPart root) {
		super(root);
		this.tail = root.getChild("tail");
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4F, -4F, -7F, 8F, 8F, 14F), PartPose.offset(0F, 20F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 22).addBox(-3F, -3F, -5F, 6F, 6F, 5F), PartPose.offset(0F, 20F, -7F));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 22).addBox(-2F, -2F, 0F, 4F, 4F, 8F), PartPose.offset(0F, 20F, 7F));
		root.addOrReplaceChild("fins", CubeListBuilder.create().texOffs(0, 40).addBox(-8F, 0F, -3F, 16F, 1F, 4F), PartPose.offset(0F, 22F, 0F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.tail.yRot = Mth.sin(state.ageInTicks * 0.3F) * 0.3F;
	}
}
