package com.tantacat.silverlighting;

import com.tantacat.silverlighting.creativetab.SilverLightingCreativeTabs;
import com.tantacat.silverlighting.data.AnimaSheathDefinition;
import com.tantacat.silverlighting.item.SilverLightingItems;
import com.tantacat.silverlighting.recipe.AnimaSheathIngredient;
import com.tantacat.silverlighting.recipe.DamagedIngredient;
import com.tantacat.silverlighting.recipe.RandomProudSoulSphereIngredient;
import com.tantacat.silverlighting.recipe.RecipeSerializerRegistry;

import mods.flammpfeil.slashblade.client.ClientHandler;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DataPackRegistryEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod(SilverLightingMain.MODID)
public class SilverLightingMain
{
    public static ResourceLocation prefix(String path) {
        return new ResourceLocation(SilverLightingMain.MODID, path);
    }
	
    public static final String MODID = "silverlighting";
    
    public SilverLightingMain(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();

        modEventBus.addListener(this::commonSetup);

        SilverLightingItems.register(modEventBus);
        SilverLightingCreativeTabs.register(modEventBus);
        RecipeSerializerRegistry.RECIPE_TYPES.register(modEventBus);
        RecipeSerializerRegistry.RECIPE_SERIALIZER.register(modEventBus);

        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(this::Baked);
        modEventBus.addListener(this::onDatapackRegister);
        modEventBus.addListener(this::registerSerializers);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
    	
    }

    //将子类填入CreativeTab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
    	event.getParameters().holders().lookupOrThrow(AnimaSheathDefinition.REGISTRY_KEY)
        .listElements().forEach(entry -> {
        	
        	if (!event.getTabKey().location().equals(entry.get().getCreativeGroup())) {
                return;
            }

            if (!entry.value().getBlade().isEmpty()) {
                event.accept(entry.value().getBlade());
            }
            
        });
    }
    
    //注册子类渲染
    @OnlyIn(Dist.CLIENT)
    public void Baked(final ModelEvent.ModifyBakingResult event) {
    	ClientHandler.bakeBlade(SilverLightingItems.ANIMA_SHEATH.get(), event);
    }
    
    //注册子类数据包生成
    public void onDatapackRegister(DataPackRegistryEvent.NewRegistry event)
    {
    	event.dataPackRegistry(AnimaSheathDefinition.REGISTRY_KEY, AnimaSheathDefinition.CODEC,
    			AnimaSheathDefinition.CODEC);
    }
    
    public void registerSerializers(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.RECIPE_SERIALIZERS, helper -> CraftingHelper
                .register(SilverLightingMain.prefix("blade"), AnimaSheathIngredient.Serializer.INSTANCE));
        event.register(ForgeRegistries.Keys.RECIPE_SERIALIZERS, helper -> CraftingHelper
                .register(SilverLightingMain.prefix("random_proudsoul_sphere"), RandomProudSoulSphereIngredient.Serializer.INSTANCE));
        event.register(ForgeRegistries.Keys.RECIPE_SERIALIZERS, helper -> CraftingHelper
                .register(SilverLightingMain.prefix("damaged_item"), DamagedIngredient.Serializer.INSTANCE));
    }
}
    

