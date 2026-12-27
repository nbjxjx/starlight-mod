package com.starlight.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

import com.starlight.entity.ModEntities;

public class StarlightClient implements ClientModInitializer {
	public static final ModelLayerLocation SPRITE = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "star_sprite"), "main");
	public static final ModelLayerLocation GUARDIAN = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "meteor_guardian"), "main");

	public static final ModelLayerLocation PORPOISE = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "finless_porpoise"), "main");

	public static final ModelLayerLocation STURGEON = new ModelLayerLocation(Identifier.fromNamespaceAndPath("starlight", "chinese_sturgeon"), "main");

	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(STURGEON, ChineseSturgeonModel::create);
		EntityRenderers.register(ModEntities.CHINESE_STURGEON, ChineseSturgeonRenderer::new);
		ModelLayerRegistry.registerModelLayer(PORPOISE, FinlessPorpoiseModel::create);
		EntityRenderers.register(ModEntities.FINLESS_PORPOISE, FinlessPorpoiseRenderer::new);
		ModelLayerRegistry.registerModelLayer(SPRITE, StarSpriteModel::create);
		ModelLayerRegistry.registerModelLayer(GUARDIAN, MeteorGuardianModel::create);
		EntityRenderers.register(ModEntities.STAR_SPRITE, StarSpriteRenderer::new);
		EntityRenderers.register(ModEntities.METEOR_GUARDIAN, MeteorGuardianRenderer::new);
	}
}
