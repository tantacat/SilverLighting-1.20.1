package com.tantacat.silverlighting.data;


import java.util.Set;
import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.NotNull;

import com.tantacat.silverlighting.SilverLightingMain;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGen {
    @SubscribeEvent
    public static void dataGen(GatherDataEvent event) {
        DataGenerator dataGenerator = event.getGenerator();
        CompletableFuture<Provider> lookupProvider = event.getLookupProvider();
        PackOutput packOutput = dataGenerator.getPackOutput();
        final RegistrySetBuilder bladeBuilder = new RegistrySetBuilder().add(AnimaSheathDefinition.REGISTRY_KEY,
                AnimaSheathBuiltInRegistry::registerAll);
        
        dataGenerator.addProvider(event.includeServer(), new AnimaSheathRecipeProvider(packOutput));
        dataGenerator.addProvider(event.includeServer(),
                new DatapackBuiltinEntriesProvider(packOutput, lookupProvider, bladeBuilder, Set.of(SilverLightingMain.MODID)) {

                    @Override
                    public @NotNull String getName() {
                        return "AnimaSheath Definition Registry";
                    }

                });
    }

}
