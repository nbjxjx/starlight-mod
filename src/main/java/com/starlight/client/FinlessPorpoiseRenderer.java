package com.starlight.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import com.starlight.entity.FinlessPorpoise;

public class FinlessPorpoiseRenderer extends MobRenderer<FinlessPorpoise, LivingEntityRenderState, FinlessPorpoiseModel> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("starlight", "textures/entity/finless_porpoise.png");

	public FinlessPorpoiseRenderer(EntityRendererProvider.Context context) {
		super(context, new FinlessPorpoiseModel(context.bakeLayer(StarlightClient.PORPOISE)), 0.6F);
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEXTURE;
	}
}
