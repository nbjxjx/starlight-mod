package com.starlight;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;

import com.starlight.entity.ModEntities;

public class Starlight implements ModInitializer {
	public static final Block STAR_ORE = block("star_ore", BlockBehaviour.Properties.of().strength(3.0F).requiresCorrectToolForDrops().lightLevel(s -> 7));
	public static final Block STAR_BLOCK = block("star_block", BlockBehaviour.Properties.of().strength(5.0F).requiresCorrectToolForDrops().lightLevel(s -> 10));
	public static final Block STAR_LAMP = block("star_lamp", BlockBehaviour.Properties.of().strength(0.5F).lightLevel(s -> 15));

	public static final Block RIVER_PEBBLES = block("river_pebbles", BlockBehaviour.Properties.of().strength(0.6F));
	public static final Block REED = block("reed", BlockBehaviour.Properties.of().instabreak().noCollision().noOcclusion());
	public static final Item ZONGZI = item("zongzi", Item::new, new Item.Properties().food(
			new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build()));
	public static final Item STRAW_HAT = item("straw_hat", Item::new, new Item.Properties()
			.humanoidArmor(ArmorMaterials.LEATHER, ArmorType.HELMET).durability(ArmorType.HELMET.getDurability(10)));
	public static final Item PORPOISE_EGG = item("finless_porpoise_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.FINLESS_PORPOISE));
	public static final Item STURGEON_EGG = item("chinese_sturgeon_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.CHINESE_STURGEON));

	public static final Item STAR_DUST = item("star_dust", Item::new, new Item.Properties());
	public static final Item STAR_INGOT = item("star_ingot", Item::new, new Item.Properties().rarity(Rarity.RARE));
	public static final Item STAR_KEY = item("star_key", Item::new, new Item.Properties().stacksTo(1)
			.component(DataComponents.CONSUMABLE, use(2.0F)));
	public static final Item STAR_FRUIT = item("star_fruit", Item::new, new Item.Properties().food(
			new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).alwaysEdible().build(),
			Consumables.defaultFood()
					.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 900, 1), 1.0F))
					.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 900, 0), 1.0F))
					.build()));
	public static final Item STAR_SWORD = item("star_sword", Item::new, new Item.Properties().sword(ToolMaterial.NETHERITE, 4.0F, -2.2F).rarity(Rarity.EPIC));
	public static final Item STAR_PICKAXE = item("star_pickaxe", Item::new, new Item.Properties().pickaxe(ToolMaterial.NETHERITE, 1.0F, -2.8F).rarity(Rarity.RARE));
	public static final Item STAR_BOOTS = item("star_boots", Item::new, new Item.Properties().humanoidArmor(ArmorMaterials.DIAMOND, ArmorType.BOOTS)
			.durability(ArmorType.BOOTS.getDurability(33)).rarity(Rarity.RARE));
	public static final Item STAR_SIGIL = item("star_sigil", Item::new, new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)
			.component(DataComponents.CONSUMABLE, use(2.5F)));
	public static final Item METEOR_HEART = item("meteor_heart", Item::new, new Item.Properties().rarity(Rarity.EPIC));

	public static final Item STAR_SPRITE_EGG = item("star_sprite_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.STAR_SPRITE));
	public static final Item METEOR_GUARDIAN_EGG = item("meteor_guardian_spawn_egg", SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.METEOR_GUARDIAN));

	private static Identifier id(String name) {
		return Identifier.fromNamespaceAndPath("starlight", name);
	}

	private static Consumable use(float seconds) {
		return Consumables.defaultFood().consumeSeconds(seconds).hasConsumeParticles(false).build();
	}

	private static Item item(String name, Function<Item.Properties, Item> factory, Item.Properties props) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id(name));
		return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(props.setId(key)));
	}

	private static Block block(String name, BlockBehaviour.Properties props) {
		BlockItemId ids = BlockItemId.create(id(name), id(name));
		Block block = Registry.register(BuiltInRegistries.BLOCK, ids.block(), new Block(props.setId(ids.block())));
		Registry.register(BuiltInRegistries.ITEM, ids.item(), new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(ids.item())));
		return block;
	}

	@Override
	public void onInitialize() {
		ModEntities.initialize();
		CreativeModeTab tab = FabricCreativeModeTab.builder()
				.icon(() -> new ItemStack(STAR_SWORD))
				.title(Component.translatable("creativeTab.starlight"))
				.displayItems((params, output) -> {
					output.accept(STAR_SPRITE_EGG);
					output.accept(METEOR_GUARDIAN_EGG);
					output.accept(RIVER_PEBBLES);
					output.accept(REED);
					output.accept(ZONGZI);
					output.accept(STRAW_HAT);
					output.accept(PORPOISE_EGG);
					output.accept(STURGEON_EGG);
					output.accept(STAR_ORE);
					output.accept(STAR_BLOCK);
					output.accept(STAR_LAMP);
					output.accept(STAR_DUST);
					output.accept(STAR_INGOT);
					output.accept(STAR_KEY);
					output.accept(STAR_FRUIT);
					output.accept(STAR_SWORD);
					output.accept(STAR_PICKAXE);
					output.accept(STAR_BOOTS);
					output.accept(STAR_SIGIL);
					output.accept(METEOR_HEART);
				})
				.build();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), id("tab")), tab);
	}
}
