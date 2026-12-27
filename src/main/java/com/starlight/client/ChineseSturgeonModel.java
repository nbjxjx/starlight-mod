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

public class ChineseSturgeonModel extends EntityModel<LivingEntityRenderState> {
	private final ModelPart tail;

	public ChineseSturgeonModel(ModelPart root) {
		super(root);
		this.tail = root.getChild("tail");
	}

	public static LayerDefinition create() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-3F, -3F, -7F, 6F, 6F, 14F), PartPose.offset(0F, 21F, 0F));
		root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 22).addBox(-2F, -1F, -7F, 4F, 3F, 7F), PartPose.offset(0F, 21F, -7F));
		root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(22, 22).addBox(-1.5F, -2F, 0F, 3F, 4F, 8F), PartPose.offset(0F, 21F, 7F));
		root.addOrReplaceChild("ridge", CubeListBuilder.create().texOffs(0, 40).addBox(-0.5F, -2F, -5F, 1F, 2F, 10F), PartPose.offset(0F, 18F, 0F));
		return LayerDefinition.create(mesh, 64, 64);
	}

	@Override
	public void setupAnim(LivingEntityRenderState state) {
		super.setupAnim(state);
		this.tail.yRot = Mth.sin(state.ageInTicks * 0.3F) * 0.3F;
	}
}
