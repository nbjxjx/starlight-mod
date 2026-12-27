package com.starlight.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

import com.starlight.entity.MeteorGuardian;

public class MeteorGuardianRenderer extends MobRenderer<MeteorGuardian, LivingEntityRenderState, MeteorGuardianModel> {
	private static final Identifier TEXTURE = Identifier.fromNamespaceAndPath("starlight", "textures/entity/meteor_guardian.png");

	public MeteorGuardianRenderer(EntityRendererProvider.Context context) {
		super(context, new MeteorGuardianModel(context.bakeLayer(StarlightClient.GUARDIAN)), 1.0F);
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
