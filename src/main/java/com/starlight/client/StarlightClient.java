package com.starlight.client;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

import com.starlight.entity.ModEntities;

public class StarlightClient implements ClientModInitializer {
	public static final ModelLayerLocation SPRITE = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "star_sprite"), "main");
	public static final ModelLayerLocation GUARDIAN = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "meteor_guardian"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(SPRITE, StarSpriteModel::create);
		ModelLayerRegistry.registerModelLayer(GUARDIAN, MeteorGuardianModel::create);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.STAR_SPRITE, StarSpriteRenderer::new);
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.METEOR_GUARDIAN, MeteorGuardianRenderer::new);
	}
}
