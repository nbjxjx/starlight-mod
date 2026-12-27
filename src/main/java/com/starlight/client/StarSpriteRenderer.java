package com.starlight.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import com.starlight.entity.StarSprite;

public class StarSpriteRenderer extends MobRenderer<StarSprite, LivingEntityRenderState, StarSpriteModel> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("starlight", "textures/entity/star_sprite.png");

	public StarSpriteRenderer(EntityRendererProvider.Context context) {
		super(context, new StarSpriteModel(context.bakeLayer(StarlightClient.SPRITE)), 0.3F);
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
