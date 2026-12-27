package com.starlight.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import com.starlight.entity.ChineseSturgeon;

public class ChineseSturgeonRenderer extends MobRenderer<ChineseSturgeon, LivingEntityRenderState, ChineseSturgeonModel> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("starlight", "textures/entity/chinese_sturgeon.png");

	public ChineseSturgeonRenderer(EntityRendererProvider.Context context) {
		super(context, new ChineseSturgeonModel(context.bakeLayer(StarlightClient.STURGEON)), 0.5F);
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
