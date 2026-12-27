package com.starlight.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

public class ModEntities {
	public static final EntityType<StarSprite> STAR_SPRITE = register("star_sprite",
			EntityType.Builder.<StarSprite>of(StarSprite::new, MobCategory.CREATURE).sized(0.6F, 0.8F));
	public static final EntityType<MeteorGuardian> METEOR_GUARDIAN = register("meteor_guardian",
			EntityType.Builder.<MeteorGuardian>of(MeteorGuardian::new, MobCategory.MONSTER).sized(1.4F, 2.9F).fireImmune());

	private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
		ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("starlight", name));
		return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(STAR_SPRITE, StarSprite.attributes());
		FabricDefaultAttributeRegistry.register(METEOR_GUARDIAN, MeteorGuardian.attributes());
		SpawnPlacements.register(STAR_SPRITE, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Mob::checkMobSpawnRules);
	}
}
