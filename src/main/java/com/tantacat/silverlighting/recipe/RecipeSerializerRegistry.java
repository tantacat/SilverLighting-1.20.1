package com.tantacat.silverlighting.recipe;

import com.tantacat.silverlighting.SilverLightingMain;

import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class RecipeSerializerRegistry {
	
	public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister
            .create(ForgeRegistries.RECIPE_TYPES, SilverLightingMain.MODID);

	public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZER = DeferredRegister
            .create(ForgeRegistries.RECIPE_SERIALIZERS, SilverLightingMain.MODID);

    public static final RegistryObject<RecipeSerializer<?>> SHAPED_RECIPE = RECIPE_SERIALIZER
            .register("shaped_recipe", () -> {
                System.out.println("Registering shaped_recipe serializer");
                return AnimaSheathShapedRecipe.SERIALIZER;
            });
    
}
