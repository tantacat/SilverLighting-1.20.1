package com.tantacat.silverlighting.item;

import com.tantacat.silverlighting.SilverLightingMain;

import mods.flammpfeil.slashblade.item.ItemTierSlashBlade;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class SilverLightingItems {

	public static final DeferredRegister<Item> Items = DeferredRegister.create(ForgeRegistries.ITEMS, SilverLightingMain.MODID);
	
	public static final RegistryObject<Item> BROKEN_BAMBOO = Items.register("broken_bamboo", () -> new Item(new Item.Properties()));
	
	public static final RegistryObject<Item> ANIMA_SHEATH = Items.register("animasheath", () -> 
			new ItemAnimaSheath(new ItemTierSlashBlade(40, 1f), 1, 0.0f, new Item.Properties())); 
	
	public static final RegistryObject<Item> ANTI_PROUDSOUL = Items.register("anti_proudsoul", () -> new Item(new Item.Properties()));
	
	public static final RegistryObject<Item> FORGER_HREAT = Items.register("forger_heart", () -> new Item(new Item.Properties()));
	
	public static final RegistryObject<Item> PROUDSOUL_BAG = Items.register("proudsoul_bag", () -> new Item(new Item.Properties()));

	public static void register(IEventBus event)
	{
		Items.register(event);
	}
}
