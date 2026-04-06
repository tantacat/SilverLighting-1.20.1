package com.tantacat.silverlighting.data;

import java.util.Comparator;
import java.util.List;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.tantacat.silverlighting.SilverLightingMain;
import com.tantacat.silverlighting.creativetab.SilverLightingCreativeTabs;

import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import mods.flammpfeil.slashblade.registry.slashblade.PropertiesDefinition;
import mods.flammpfeil.slashblade.registry.slashblade.RenderDefinition;
import mods.flammpfeil.slashblade.registry.slashblade.SlashBladeDefinition;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class AnimaSheathDefinition extends SlashBladeDefinition{

	public static final Codec<AnimaSheathDefinition> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.optionalFieldOf("item", SilverLightingMain.prefix("animasheath"))
                    .forGetter(AnimaSheathDefinition::getItemName),
            ResourceLocation.CODEC.fieldOf("name").forGetter(AnimaSheathDefinition::getName),
            RenderDefinition.CODEC.fieldOf("render").forGetter(AnimaSheathDefinition::getRenderDefinition),
            PropertiesDefinition.CODEC.fieldOf("properties").forGetter(AnimaSheathDefinition::getStateDefinition),
            ExtraPropertiesDefinition.CODEC.fieldOf("animasheath_properties").forGetter(AnimaSheathDefinition::getAnimaSheathStateDefinition),
            EnchantmentDefinition.CODEC.listOf().optionalFieldOf("enchantments", Lists.newArrayList())
                    .forGetter(AnimaSheathDefinition::getEnchantments),
            ResourceLocation.CODEC.optionalFieldOf("creativeGroup", SilverLightingCreativeTabs.MAIN_TAB.getId())
                    .forGetter(AnimaSheathDefinition::getCreativeGroup))
			.apply(instance, AnimaSheathDefinition::new));
	
	public static final ResourceKey<Registry<AnimaSheathDefinition>> REGISTRY_KEY = ResourceKey
            .createRegistryKey(SilverLightingMain.prefix("anima_sheaths"));
	
	private final ExtraPropertiesDefinition exStateDefinition; 
	
	
	public AnimaSheathDefinition(ResourceLocation name, RenderDefinition renderDefinition,
            PropertiesDefinition stateDefinition, ExtraPropertiesDefinition exStateDefinition, List<EnchantmentDefinition> enchantments) {
		this(SilverLightingMain.prefix("animasheath"), name, renderDefinition, stateDefinition, exStateDefinition, enchantments,
				SilverLightingCreativeTabs.MAIN_TAB.getId());
	}
    
    public AnimaSheathDefinition(ResourceLocation name, RenderDefinition renderDefinition,
            PropertiesDefinition stateDefinition, ExtraPropertiesDefinition exStateDefinition, List<EnchantmentDefinition> enchantments,
            ResourceLocation creativeGroup) {
    	this(SilverLightingMain.prefix("animasheath"), name, renderDefinition, stateDefinition, exStateDefinition, enchantments, creativeGroup);
    }
    
    public AnimaSheathDefinition(ResourceLocation item, ResourceLocation name, RenderDefinition renderDefinition,
            PropertiesDefinition stateDefinition, ExtraPropertiesDefinition exStateDefinition, List<EnchantmentDefinition> enchantments) {
    	this(item, name, renderDefinition, stateDefinition, exStateDefinition, enchantments,
    			SilverLightingCreativeTabs.MAIN_TAB.getId());
    }
    
    public AnimaSheathDefinition(ResourceLocation item, ResourceLocation name, RenderDefinition renderDefinition,
    		PropertiesDefinition stateDefinition, ExtraPropertiesDefinition exStateDefinition, List<EnchantmentDefinition> enchantments,
            ResourceLocation creativeGroup) {
		super(item, name, renderDefinition, stateDefinition, enchantments, creativeGroup);
    	this.exStateDefinition = exStateDefinition;
    }
    
    
    public  ExtraPropertiesDefinition getAnimaSheathStateDefinition()
    {
    	return exStateDefinition;
    }
    
    @Override
    public ItemStack getBlade(Item item)
    {
    	ItemStack blade = super.getBlade(item);
    	if (this.getAnimaSheathStateDefinition().isDestructable()) {
    		blade.getOrCreateTag().putBoolean("Destructable", true);
        }
    	return blade;
    }
    
    public static final BladeComparator COMPARATOR = new BladeComparator();

    public static class BladeComparator implements Comparator<Reference<AnimaSheathDefinition>> {
        @Override
        public int compare(Reference<AnimaSheathDefinition> left, Reference<AnimaSheathDefinition> right) {

            ResourceLocation leftKey = left.key().location();
            ResourceLocation rightKey = right.key().location();
            boolean checkSame = leftKey.getNamespace().equalsIgnoreCase(rightKey.getNamespace());
            if (!checkSame) {
                if (leftKey.getNamespace().equalsIgnoreCase(SilverLightingMain.MODID)) {
                    return -1;
                }

                if (rightKey.getNamespace().equalsIgnoreCase(SilverLightingMain.MODID)) {
                    return 1;
                }
            }
            String leftName = leftKey.toString();
            String rightName = rightKey.toString();

            return leftName.compareToIgnoreCase(rightName);
        }
    }
}
