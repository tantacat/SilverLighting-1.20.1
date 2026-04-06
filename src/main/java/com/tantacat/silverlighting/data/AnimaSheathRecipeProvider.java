package com.tantacat.silverlighting.data;

import java.util.function.Consumer;

import com.tantacat.silverlighting.SilverLightingMain;
import com.tantacat.silverlighting.item.SilverLightingItems;
import com.tantacat.silverlighting.recipe.AnimaSheathIngredient;
import com.tantacat.silverlighting.recipe.AnimaSheathRequestDefinition;
import com.tantacat.silverlighting.recipe.AnimaSheathShapedRecipeBuilder;
import com.tantacat.silverlighting.recipe.DamagedIngredient;
import com.tantacat.silverlighting.recipe.RandomProudSoulSphereIngredient;

import mods.flammpfeil.slashblade.data.builtin.SlashBladeBuiltInRegistry;
import mods.flammpfeil.slashblade.data.tag.SlashBladeItemTags;
import mods.flammpfeil.slashblade.item.SwordType;
import mods.flammpfeil.slashblade.recipe.RequestDefinition;
import mods.flammpfeil.slashblade.recipe.SlashBladeIngredient;
import mods.flammpfeil.slashblade.registry.SlashArtsRegistry;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.ForgeRegistries;

public class AnimaSheathRecipeProvider extends RecipeProvider implements IConditionBuilder{

	public AnimaSheathRecipeProvider(PackOutput pOutput) {
		super(pOutput);
	}

	@Override
	protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, SilverLightingItems.FORGER_HREAT.get())
		.pattern("789")
		.pattern("4N6")
		.pattern("123")
		.define('7', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('8', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('9', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('4', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('6', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('1', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('2', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('3', RandomProudSoulSphereIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get()))
		.define('N', Items.NETHER_STAR)
		.unlockedBy(getHasName(Items.NETHER_STAR) , has(Items.NETHER_STAR))
		.save(pWriter);		
		
		ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, SilverLightingItems.PROUDSOUL_BAG.get())
		.pattern("PTP")
		.pattern("PCP")
		.pattern("PIP")
		.define('P', SlashBladeItems.PROUDSOUL_TINY.get())
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('C', Tags.Items.CHESTS)
		.define('I', Tags.Items.INGOTS_IRON)
		.unlockedBy(getHasName(SlashBladeItems.PROUDSOUL.get()) , has(SlashBladeItemTags.PROUD_SOULS))
		.save(pWriter);
		
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------		
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.SILVERLIGHTING.location())
		.pattern(" PB")
		.pattern("PBP")
		.pattern("SP ")
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('B', SlashBladeItemTags.BAMBOO)
		.define('S', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH.location())
				.build()))
		.save(pWriter, SilverLightingMain.prefix("silverlighting_refine"));
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.SILVERLIGHTING.location())
		.pattern("LSB")
		.pattern("IBR")
		.pattern("MIT")
		.define('L', Blocks.LAPIS_BLOCK)
		.define('S', Tags.Items.STRING)
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', SlashBladeItems.PROUDSOUL_INGOT.get())
		.define('R', Tags.Items.DYES_RED)
		.define('M', SlashBladeIngredient.of(SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get(),
				RequestDefinition.Builder.newInstance()
				.killCount(100)
				.addSwordType(SwordType.BROKEN)
				.build()))
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.save(pWriter);
				
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.PURESILVER.location())
		.pattern("GBB")
		.pattern("NSD")
		.pattern("MTL")
		.define('G', Blocks.GOLD_BLOCK)
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('N', Items.NETHER_STAR)
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(),
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('D', Tags.Items.GEMS_DIAMOND)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.SILVERLIGHTING.location())
				.proudSoul(3000)
				.refineCount(20)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 3))
				.build()))
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('L', Tags.Items.GLASS)
		.save(pWriter);
		
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------
				
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_WOOD.location())
		.pattern(" BI")
		.pattern("PRB")
		.pattern("MP ")
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_INGOT.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FALL_PROTECTION), 1))
				.build()))
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('R', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(SlashBladeBuiltInRegistry.RODAI_WOODEN.location())
				.proudSoul(1000)
				.refineCount(10)
				.build()))
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.killCount(200)
				.proudSoul(2000)
				.build()))
		.save(pWriter);	
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_STONE.location())
		.pattern(" BI")
		.pattern("PRB")
		.pattern("MP ")
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_INGOT.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.POWER_ARROWS), 1))
				.build()))
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('R', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(SlashBladeBuiltInRegistry.RODAI_STONE.location())
				.proudSoul(3000)
				.build()))
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.killCount(200)
				.proudSoul(2000)
				.build()))
		.save(pWriter);	
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_IRON.location())
		.pattern(" BI")
		.pattern("PRB")
		.pattern("MP ")
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_INGOT.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 1))
				.build()))
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('R', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(SlashBladeBuiltInRegistry.RODAI_IRON.location())
				.killCount(1000)
				.build()))
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.killCount(200)
				.proudSoul(2000)
				.build()))
		.save(pWriter);	
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_GOLD.location())
		.pattern(" BI")
		.pattern("PRB")
		.pattern("MP ")
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_INGOT.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.THORNS), 1))
				.build()))
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('R', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(SlashBladeBuiltInRegistry.RODAI_GOLDEN.location())
				.proudSoul(1000)
				.refineCount(10)
				.build()))
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.killCount(200)
				.proudSoul(2000)
				.build()))
		.save(pWriter);	
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_DIAMOND.location())
		.pattern(" BI")
		.pattern("PRB")
		.pattern("MP ")
		.define('B', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('I', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_INGOT.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.UNBREAKING), 1))
				.build()))
		.define('P', SlashBladeItems.PROUDSOUL.get())
		.define('R', SlashBladeIngredient.of(RequestDefinition.Builder.newInstance()
				.name(SlashBladeBuiltInRegistry.RODAI_DIAMOND.location())
				.killCount(500)
				.proudSoul(3500)
				.build()))
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.killCount(200)
				.proudSoul(2000)
				.build()))
		.save(pWriter);	
		
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_DRAPE.location())
		.pattern("S1B")
		.pattern("TP2")
		.pattern("MHI")
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('1', Tags.Items.NUGGETS_GOLD)
		.define('B', ItemTags.LEAVES)
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('P', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('2', Tags.Items.NUGGETS_GOLD)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH_WOOD.location())
				.setModel(SilverLightingMain.prefix("model/animasheath_drape.obj"))
				.killCount(500)
				.proudSoul(2000)
				.refineCount(10)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.FALL_PROTECTION), 2))
				.build()))
		.define('H', SilverLightingItems.FORGER_HREAT.get())
		.define('I', Tags.Items.FEATHERS)
		.save(pWriter);
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_SPITE.location())
		.pattern("S1B")
		.pattern("TP2")
		.pattern("MHI")
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('1', Tags.Items.GRAVEL)
		.define('B', Items.STONE_BRICKS)
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('P', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('2', Tags.Items.LEATHER)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH_STONE.location())
				.setModel(SilverLightingMain.prefix("model/animasheath_spite.obj"))
				.proudSoul(10000)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.POWER_ARROWS), 5))
				.build()))
		.define('H', SilverLightingItems.FORGER_HREAT.get())
		.define('I', Tags.Items.OBSIDIAN)
		.save(pWriter);
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_EDGE.location())
		.pattern("S1B")
		.pattern("TP2")
		.pattern("MHI")
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('1', ItemTags.ANVIL)
		.define('B', Tags.Items.STORAGE_BLOCKS_IRON)
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('P', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('2', ItemTags.WOOL)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH_IRON.location())
				.setModel(SilverLightingMain.prefix("model/animasheath_edge.obj"))
				.killCount(2000)
				.refineCount(20)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.SHARPNESS), 5))
				.build()))
		.define('H', SilverLightingItems.FORGER_HREAT.get())
		.define('I', Tags.Items.HEADS)
		.save(pWriter);
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_GLEAM.location())
		.pattern("S1B")
		.pattern("TP2")
		.pattern("MHI")
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('1', Tags.Items.GEMS_EMERALD)
		.define('B', Tags.Items.STORAGE_BLOCKS_GOLD)
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('P', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('2', Items.FLINT)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH_GOLD.location())
				.setModel(SilverLightingMain.prefix("model/animasheath_gleam.obj"))
				.proudSoul(4000)
				.refineCount(10)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.THORNS), 2))
				.build()))
		.define('H', SilverLightingItems.FORGER_HREAT.get())
		.define('I', Items.ENCHANTING_TABLE)
		.save(pWriter);
		
		AnimaSheathShapedRecipeBuilder.shaped(AnimaSheathBuiltInRegistry.ANIMASHEATH_PHOS.location())
		.pattern("S1B")
		.pattern("TP2")
		.pattern("MHI")
		.define('S', AnimaSheathIngredient.of(SlashBladeItems.PROUDSOUL_SPHERE.get(), 
				AnimaSheathRequestDefinition.Builder.newInstance()
				.slashArts(SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.build()))
		.define('1', Items.END_CRYSTAL)
		.define('B', Tags.Items.STORAGE_BLOCKS_DIAMOND)
		.define('T', SlashBladeItems.PROUDSOUL_TRAPEZOHEDRON.get())
		.define('P', SilverLightingItems.BROKEN_BAMBOO.get())
		.define('2', Tags.Items.ORES_DIAMOND)
		.define('M', AnimaSheathIngredient.of(AnimaSheathRequestDefinition.Builder.newInstance()
				.name(AnimaSheathBuiltInRegistry.ANIMASHEATH_DIAMOND.location())
				.setModel(SilverLightingMain.prefix("model/animasheath_phos.obj"))
				.killCount(500)
				.proudSoul(3500)
				.refineCount(10)
				.addEnchantment(new EnchantmentDefinition(getEnchantmentID(Enchantments.UNBREAKING), 5))
				.build()))
		.define('H', SilverLightingItems.FORGER_HREAT.get())
		.define('I', DamagedIngredient.of(Items.DIAMOND_SWORD).damage(Items.DIAMOND_SWORD.getMaxDamage()).meta(true))
		.save(pWriter);
	}
	
	private static ResourceLocation getEnchantmentID(Enchantment enchantment) {
        return ForgeRegistries.ENCHANTMENTS.getKey(enchantment);
    }
	
}
