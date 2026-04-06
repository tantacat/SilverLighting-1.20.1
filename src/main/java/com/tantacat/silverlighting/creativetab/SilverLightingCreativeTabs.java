package com.tantacat.silverlighting.creativetab;

import com.tantacat.silverlighting.SilverLightingMain;
import com.tantacat.silverlighting.item.SilverLightingItems;

import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class SilverLightingCreativeTabs {

	public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SilverLightingMain.MODID);
	
	public static final RegistryObject<CreativeModeTab> MAIN_TAB = CREATIVE_TABS.register("main_tab", () -> CreativeModeTab.builder()
			.icon(() -> SlashBladeItems.SLASHBLADE_SILVERBAMBOO.get().getDefaultInstance())
			.title(Component.translatable("itemGroup.main_tab.name"))
			.displayItems((pParameters, pOutput) -> {
				pOutput.accept(SilverLightingItems.BROKEN_BAMBOO.get());
				pOutput.accept(SilverLightingItems.ANTI_PROUDSOUL.get());
				pOutput.accept(SilverLightingItems.FORGER_HREAT.get());
				pOutput.accept(SilverLightingItems.PROUDSOUL_BAG.get());
			})
			.build());
	
	public static void register(IEventBus event)
	{
		CREATIVE_TABS.register(event);
	}
	
}
