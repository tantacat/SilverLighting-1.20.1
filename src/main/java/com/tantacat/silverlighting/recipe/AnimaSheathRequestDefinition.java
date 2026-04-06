package com.tantacat.silverlighting.recipe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.google.common.collect.Lists;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.tantacat.silverlighting.SilverLightingMain;

import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.capability.slashblade.SlashBladeState;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.item.SwordType;
import mods.flammpfeil.slashblade.registry.SlashArtsRegistry;
import mods.flammpfeil.slashblade.registry.SlashBladeItems;
import mods.flammpfeil.slashblade.registry.slashblade.EnchantmentDefinition;
import net.minecraft.Util;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

public record AnimaSheathRequestDefinition(ResourceLocation name, int proudSoulCount, int killCount, int refineCount,
        List<EnchantmentDefinition> enchantments, List<SwordType> defaultType, ResourceLocation slashArts, List<ResourceLocation> specialEffects,
        ResourceLocation texture, ResourceLocation model) {

	public static final Codec<AnimaSheathRequestDefinition> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			ResourceLocation.CODEC.optionalFieldOf("name", SilverLightingMain.prefix("animasheath"))
				.forGetter(AnimaSheathRequestDefinition::name),
			Codec.INT.optionalFieldOf("proudsoul", 0).forGetter(AnimaSheathRequestDefinition::proudSoulCount),
			Codec.INT.optionalFieldOf("kill", 0).forGetter(AnimaSheathRequestDefinition::killCount),
			Codec.INT.optionalFieldOf("refine", 0).forGetter(AnimaSheathRequestDefinition::refineCount),
			EnchantmentDefinition.CODEC.listOf().optionalFieldOf("enchantments", Lists.newArrayList())
				.forGetter(AnimaSheathRequestDefinition::enchantments),
			SwordType.CODEC.listOf().optionalFieldOf("sword_type", Lists.newArrayList())
				.forGetter(AnimaSheathRequestDefinition::defaultType),
			ResourceLocation.CODEC.optionalFieldOf("slash_arts", SlashArtsRegistry.JUDGEMENT_CUT.getId())
				.forGetter(AnimaSheathRequestDefinition::slashArts),
			ResourceLocation.CODEC.listOf().optionalFieldOf("special_effects", Lists.newArrayList())
				.forGetter(AnimaSheathRequestDefinition::specialEffects),
			ResourceLocation.CODEC.optionalFieldOf("texture", SilverLightingMain.prefix("notexture"))
				.forGetter(AnimaSheathRequestDefinition::texture),
			ResourceLocation.CODEC.optionalFieldOf("model", SilverLightingMain.prefix("nomodel"))
				.forGetter(AnimaSheathRequestDefinition::model))
	.apply(instance, AnimaSheathRequestDefinition::new));
	
	public static AnimaSheathRequestDefinition fromJSON(JsonObject json) {
        return CODEC.parse(JsonOps.INSTANCE, json).resultOrPartial(msg -> SlashBlade.LOGGER.error("Failed to parse : {}", msg)).orElseGet(Builder.newInstance()::build);
    }

    public JsonElement toJson() {
        return CODEC.encodeStart(JsonOps.INSTANCE, this).resultOrPartial(msg -> SlashBlade.LOGGER.error("Failed to encode : {}", msg)).orElseThrow();
    }
    
    public void toNetwork(FriendlyByteBuf buffer) {
        buffer.writeResourceLocation(this.name());
        buffer.writeInt(this.proudSoulCount());
        buffer.writeInt(this.killCount());
        buffer.writeInt(this.refineCount());
        buffer.writeCollection(this.enchantments(), (buf, request) -> {
            buf.writeResourceLocation(request.getEnchantmentID());
            buf.writeByte(request.getEnchantmentLevel());
        });

        buffer.writeCollection(this.defaultType(), (buf, request) -> buf.writeUtf(request.name().toLowerCase()));
    
        buffer.writeResourceLocation(this.slashArts());
        buffer.writeCollection(this.specialEffects(), (buf, request) -> buf.writeResourceLocation(request));
        
        buffer.writeResourceLocation(this.texture());
        buffer.writeResourceLocation(this.model());
    }

    public static AnimaSheathRequestDefinition fromNetwork(FriendlyByteBuf buffer) {
        ResourceLocation name = buffer.readResourceLocation();
        int proud = buffer.readInt();
        int kill = buffer.readInt();
        int refine = buffer.readInt();
        var enchantments = buffer.readList((buf) -> new EnchantmentDefinition(buf.readResourceLocation(), buf.readByte()));
        var types = buffer.readList((buf) -> SwordType.valueOf(buf.readUtf().toUpperCase()));
        
        ResourceLocation sa = buffer.readResourceLocation();
        var se = buffer.readList((buf) -> buf.readResourceLocation());
        
        ResourceLocation texture = buffer.readResourceLocation();
        ResourceLocation model = buffer.readResourceLocation();
        
        return new AnimaSheathRequestDefinition(name, proud, kill, refine, enchantments, types, sa, se, texture, model);
    }
    
    public boolean test(ItemStack blade) {
    	
    	if (blade.getItem() == SlashBladeItems.PROUDSOUL_SPHERE.get())
		{
			return blade.hasTag() && blade.getTag().contains("SpecialAttackType") && blade.getTag().getString("SpecialAttackType").equals(this.slashArts.toString());
		}
    	
    	if (blade.getItem() == SlashBladeItems.PROUDSOUL_INGOT.get())
    	{
    		for (var enchantment : this.enchantments()) {
                if (blade.getEnchantmentLevel(ForgeRegistries.ENCHANTMENTS
                        .getValue(enchantment.getEnchantmentID())) < enchantment.getEnchantmentLevel()) {
                    return false;
                }
            }
    		
    		return true;
    	}
    	
        if (blade == null || blade.isEmpty()) {
            return false;
        }
        if (!blade.getCapability(ItemSlashBlade.BLADESTATE).isPresent()) {
            return false;
        }
        var state = blade.getCapability(ItemSlashBlade.BLADESTATE).orElseThrow(NullPointerException::new);

        boolean nameCheck = state.getTranslationKey().equals(getTranslationKey());
        boolean proudCheck = state.getProudSoulCount() >= this.proudSoulCount();
        boolean killCheck = state.getKillCount() >= this.killCount();
        boolean refineCheck = state.getRefine() >= this.refineCount();

        for (var enchantment : this.enchantments()) {
            if (blade.getEnchantmentLevel(ForgeRegistries.ENCHANTMENTS
                    .getValue(enchantment.getEnchantmentID())) < enchantment.getEnchantmentLevel()) {
                return false;
            }
        }

        boolean types = SwordType.from(blade).containsAll(this.defaultType());
        
        boolean sa = state.getSlashArtsKey().equals(this.slashArts());
        boolean se = state.getSpecialEffects().containsAll(this.specialEffects());
        
        return nameCheck && proudCheck && killCheck && refineCheck && types && sa && se;
    }
	
	public void initItemStack(ItemStack blade) {
		
		if (blade.getItem() == SlashBladeItems.PROUDSOUL_SPHERE.get())
		{
			blade.getOrCreateTag().putString("SpecialAttackType", this.slashArts.toString());
			return;
		}
		
		if (blade.getItem() == SlashBladeItems.PROUDSOUL_INGOT.get())
		{
			this.enchantments()
            .forEach(enchantment -> blade.enchant(
                    ForgeRegistries.ENCHANTMENTS.getValue(enchantment.getEnchantmentID()),
                    enchantment.getEnchantmentLevel()));
			return;
		}
		
        var state = blade.getCapability(ItemSlashBlade.BLADESTATE).orElse(new SlashBladeState(blade));
        state.setNonEmpty();
        
        state.setTranslationKey(getTranslationKey());
        
        state.setTexture(this.texture().equals(SilverLightingMain.prefix("notexture")) ? SilverLightingMain.prefix("model/" + getTranslationKey().replaceFirst("item.silverlighting.", "") + ".png") : this.texture());
        state.setModel(this.model().equals(SilverLightingMain.prefix("nomodel")) ? SilverLightingMain.prefix("model/" + getTranslationKey().replaceFirst("item.silverlighting.", "") + ".obj") : this.model());
        
        state.setProudSoulCount(proudSoulCount());
        state.setKillCount(killCount());
        state.setRefine(refineCount());

        this.enchantments()
                .forEach(enchantment -> blade.enchant(
                        ForgeRegistries.ENCHANTMENTS.getValue(enchantment.getEnchantmentID()),
                        enchantment.getEnchantmentLevel()));
        this.defaultType.forEach(type -> {
            switch (type) {
                case BEWITCHED -> state.setDefaultBewitched(true);
                case BROKEN -> {
                    blade.setDamageValue(blade.getMaxDamage() - 1);
                    state.setBroken(true);
                }
                case SEALED -> state.setSealed(true);
                default -> {
                }
            }
        });
        
        state.setSlashArtsKey(this.slashArts);
        this.specialEffects.forEach(se -> {
        	state.addSpecialEffect(se);
        });

        blade.getOrCreateTag().put("bladeState", state.serializeNBT());
    }
	
	
	public static class Builder {
        private ResourceLocation name;
        private int proudCount;
        private int killCount;
        private int refineCount;
        private final List<EnchantmentDefinition> enchantments;
        private final List<SwordType> defaultType;
        
        private ResourceLocation slashArts;
        private final List<ResourceLocation> specialEffects;
        
        private ResourceLocation texture;
        private ResourceLocation model;

        private Builder() {
            this.name = SilverLightingMain.prefix("animasheath");
            this.proudCount = 0;
            this.killCount = 0;
            this.refineCount = 0;
            this.enchantments = new ArrayList<>();
            this.defaultType = new ArrayList<>();
            
            this.slashArts = SlashArtsRegistry.JUDGEMENT_CUT.getId();
            this.specialEffects = new ArrayList<>();
            
            this.texture = SilverLightingMain.prefix("notexture");
            this.model = SilverLightingMain.prefix("nomodel");
        }

        public static Builder newInstance() {
            return new Builder();
        }

        public Builder name(ResourceLocation name) {
            this.name = name;
            return this;
        }

        public Builder proudSoul(int proudCount) {
            this.proudCount = proudCount;
            return this;
        }

        public Builder killCount(int killCount) {
            this.killCount = killCount;
            return this;
        }

        public Builder refineCount(int refineCount) {
            this.refineCount = refineCount;
            return this;
        }

        public Builder addEnchantment(EnchantmentDefinition... enchantments) {
            Collections.addAll(this.enchantments, enchantments);
            return this;
        }

        public Builder addSwordType(SwordType... types) {
            Collections.addAll(this.defaultType, types);
            return this;
        }

        public Builder slashArts(ResourceLocation sa)
        {
        	this.slashArts = sa;
        	return this;
        }
        
        public Builder addSepcialEffect(ResourceLocation... se)
        {
        	Collections.addAll(this.specialEffects, se);
        	return this;
        }
        
        public Builder setTexture(ResourceLocation texture)
        {
        	this.texture = texture;
        	return this;
        }
        
        public Builder setModel(ResourceLocation model)
        {
        	this.model = model;
        	return this;
        }
        
        public AnimaSheathRequestDefinition build() {
            return new AnimaSheathRequestDefinition(name, proudCount, killCount, refineCount, enchantments, defaultType, slashArts, specialEffects, texture, model);
        }
    }
	
	public String getTranslationKey() {
        return Util.makeDescriptionId("item", this.name());
    }
}
