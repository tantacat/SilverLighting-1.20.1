package com.tantacat.silverlighting.data;

import java.util.List;

import com.tantacat.silverlighting.SilverLightingMain;

import mods.flammpfeil.slashblade.item.SwordType;
import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import mods.flammpfeil.slashblade.registry.slashblade.PropertiesDefinition;
import mods.flammpfeil.slashblade.registry.slashblade.RenderDefinition;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraftforge.registries.ForgeRegistries;

public class AnimaSheathBuiltInRegistry {

	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH = register("animasheath");
	public static final ResourceKey<AnimaSheathDefinition> SILVERLIGHTING = register("silverlighting");
	public static final ResourceKey<AnimaSheathDefinition> PURESILVER = register("puresilver");
	
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_WOOD = register("animasheath_wood");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_STONE = register("animasheath_stone");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_IRON = register("animasheath_iron");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_GOLD = register("animasheath_gold");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_DIAMOND = register("animasheath_diamond");
	
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_DRAPE = register("animasheath_drape");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_SPITE = register("animasheath_spite");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_EDGE = register("animasheath_edge");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_GLEAM = register("animasheath_gleam");
	public static final ResourceKey<AnimaSheathDefinition> ANIMASHEATH_PHOS = register("animasheath_phos");

	
	public static void registerAll(BootstapContext<AnimaSheathDefinition> bootstrap)
	{
		bootstrap.register(ANIMASHEATH,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.0F).maxDamage(60)
                                .defaultSwordType(List.of(SwordType.SEALED))
                                .setUnbreakable(true)
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of()));
		bootstrap.register(SILVERLIGHTING,
                new AnimaSheathDefinition(SilverLightingMain.prefix("silverlighting"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/silverlighting.png"))
                                .modelName(SilverLightingMain.prefix("model/silverlighting.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.0F).maxDamage(80)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 3))));
		bootstrap.register(PURESILVER,
                new AnimaSheathDefinition(SilverLightingMain.prefix("puresilver"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/puresilver.png"))
                                .modelName(SilverLightingMain.prefix("model/puresilver.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.0F).maxDamage(121)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 3),
                        		new EnchantmentDefinition(getEnchantmentID(Enchantments.UNBREAKING), 3))));
	
//----------------------------------------------------------------------------------------------------------------
		
		bootstrap.register(ANIMASHEATH_WOOD,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_wood"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_wood.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_drape.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.0F).maxDamage(60)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.FALL_PROTECTION), 2))));
		bootstrap.register(ANIMASHEATH_STONE,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_stone"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_stone.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_spite.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.5F).maxDamage(70)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.POWER_ARROWS), 5))));
		bootstrap.register(ANIMASHEATH_IRON,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_iron"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_iron.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_edge.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(2.3F).maxDamage(80)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 5))));
		bootstrap.register(ANIMASHEATH_GOLD,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_gold"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_gold.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_gleam.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(0.8F).maxDamage(30)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.THORNS), 2))));
		bootstrap.register(ANIMASHEATH_DIAMOND,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_diamond"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_diamond.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_phos.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(2.1F).maxDamage(90)
                                .defaultSwordType(List.of(SwordType.ENCHANTED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(true)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.UNBREAKING), 5))));
		
//--------------------------------------------------------------------------------------------------------------------
		
		bootstrap.register(ANIMASHEATH_DRAPE,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_drape"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_drape.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_drape.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.0F).maxDamage(60)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.FALL_PROTECTION), 2))));
		bootstrap.register(ANIMASHEATH_SPITE,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_spite"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_spite.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_spite.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(1.5F).maxDamage(70)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.POWER_ARROWS), 5))));
		bootstrap.register(ANIMASHEATH_EDGE,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_edge"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_edge.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_edge.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(2.3F).maxDamage(80)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 5))));
		bootstrap.register(ANIMASHEATH_GLEAM,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_gleam"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_gleam.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_gleam.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(0.8F).maxDamage(30)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.THORNS), 2))));
		bootstrap.register(ANIMASHEATH_PHOS,
                new AnimaSheathDefinition(SilverLightingMain.prefix("animasheath_phos"),
                        RenderDefinition.Builder.newInstance()
                                .textureName(SilverLightingMain.prefix("model/animasheath_phos.png"))
                                .modelName(SilverLightingMain.prefix("model/animasheath_phos.obj"))
                                .build(),
                        PropertiesDefinition.Builder.newInstance()
                                .baseAttackModifier(2.1F).maxDamage(90)
                                .defaultSwordType(List.of(SwordType.BEWITCHED))
                                .build(),
                        ExtraPropertiesDefinition.Builder.newInstance()
                        		.setDestructable(false)
                        		.build(),
                        List.of(new EnchantmentDefinition(getEnchantmentID(Enchantments.UNBREAKING), 5))));
		
	}
	
	private static ResourceLocation getEnchantmentID(Enchantment enchantment) {
        return ForgeRegistries.ENCHANTMENTS.getKey(enchantment);
    }

    private static ResourceKey<AnimaSheathDefinition> register(String id) {
        return ResourceKey.create(AnimaSheathDefinition.REGISTRY_KEY,
                SilverLightingMain.prefix(id));
    }
	
}
