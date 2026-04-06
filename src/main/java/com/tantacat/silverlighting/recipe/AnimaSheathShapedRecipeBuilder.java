package com.tantacat.silverlighting.recipe;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import org.jetbrains.annotations.NotNull;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.tantacat.silverlighting.SilverLightingMain;
import com.tantacat.silverlighting.item.SilverLightingItems;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.RequirementsStrategy;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.CraftingRecipeBuilder;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class AnimaSheathShapedRecipeBuilder extends CraftingRecipeBuilder implements RecipeBuilder{

	private ResourceLocation result = null;
	private final List<String> rows = Lists.newArrayList();
	private final Map<Character, Ingredient> key = Maps.newLinkedHashMap();
	private final Advancement.Builder advancement = Advancement.Builder.recipeAdvancement();	
	
    private String group;
    private boolean showNotification = true;

	private AnimaSheathShapedRecipeBuilder(ResourceLocation loc)
	{
		result = loc;
	}
	
	public static AnimaSheathShapedRecipeBuilder shaped(ResourceLocation loc)
	{
		return new AnimaSheathShapedRecipeBuilder(loc);
	}
	
	public AnimaSheathShapedRecipeBuilder define(Character key, TagKey<Item> tag) {
        return this.define(key, Ingredient.of(tag));
    }

    public AnimaSheathShapedRecipeBuilder define(Character key, ItemLike tag) {
        return this.define(key, Ingredient.of(tag));
    }
    
    public AnimaSheathShapedRecipeBuilder define(Character key, Ingredient ingredient) {
        if (this.key.containsKey(key)) {
            throw new IllegalArgumentException("Symbol '" + key + "' is already defined!");
        } else if (key == ' ') {
            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
        } else {
            this.key.put(key, ingredient);
            return this;
        }
    }
    
    public AnimaSheathShapedRecipeBuilder pattern(String pattern) {
        if (!this.rows.isEmpty() && pattern.length() != this.rows.get(0).length()) {
            throw new IllegalArgumentException("Pattern must be the same width on every line!");
        } else {
            this.rows.add(pattern);
            return this;
        }
    }

	@Override
	public RecipeBuilder unlockedBy(String pCriterionName, CriterionTriggerInstance pCriterionTrigger) {
		this.advancement.addCriterion(pCriterionName, pCriterionTrigger);
        return this;
	}

	@Override
	public RecipeBuilder group(String pGroupName) {
		this.group = pGroupName;
        return this;
	}
	
	public AnimaSheathShapedRecipeBuilder showNotification(boolean show) {
        this.showNotification = show;
        return this;
    }

	@Override
	public Item getResult() {
		return SilverLightingItems.ANIMA_SHEATH.get();
	}

	@Override
    public void save(@NotNull Consumer<FinishedRecipe> consumer) {
        this.save(consumer, result);
    }
	
	@Override
	public void save(Consumer<FinishedRecipe> pFinishedRecipeConsumer, ResourceLocation pRecipeId) {
		this.advancement.parent(ROOT_RECIPE_ADVANCEMENT)
        	.addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(pRecipeId))
        	.rewards(AdvancementRewards.Builder.recipe(pRecipeId)).requirements(RequirementsStrategy.OR);
		pFinishedRecipeConsumer.accept(new AnimaSheathShapedRecipeBuilder.Result(pRecipeId, this.result, this.group == null ? "" : this.group, this.rows, this.key, this.advancement,
			pRecipeId.withPrefix("recipes/"), this.showNotification));
	}
	
	public static class Result extends CraftingResult{

		private final ResourceLocation recipeId;
		private final ResourceLocation bladeId;
		
        private final List<String> pattern;
        private final Map<Character, Ingredient> key;
		
	    private final String group;
	    private final boolean showNotification;
	    
        private final ResourceLocation advancementId;
        private final Advancement.Builder advancement;
		
        public Result(ResourceLocation recipeid, ResourceLocation bladeId, String group,
                List<String> pattern, Map<Character, Ingredient> key, Advancement.Builder advancement,
                ResourceLocation advancementId, boolean showNotification) {
        	super(CraftingBookCategory.EQUIPMENT);
        	this.recipeId = recipeid;
        	this.bladeId = bladeId;
        	
        	this.pattern = pattern;
        	this.key = key;
        	
        	this.group = group;
        	this.showNotification = showNotification;
        	
        	this.advancementId = advancementId;
        	this.advancement = advancement;
        }
		
        @Override
        public void serializeRecipeData(@NotNull JsonObject json) {
            super.serializeRecipeData(json);
            if (!this.group.isEmpty()) {
                json.addProperty("group", this.group);
            }

            JsonArray jsonarray = new JsonArray();

            for (String s : this.pattern) {
                jsonarray.add(s);
            }

            json.add("pattern", jsonarray);
            JsonObject jsonobject = new JsonObject();

            for (Map.Entry<Character, Ingredient> entry : this.key.entrySet()) {
                jsonobject.add(String.valueOf(entry.getKey()), entry.getValue().toJson());
            }

            json.add("key", jsonobject);
            JsonObject jsonobject1 = new JsonObject();
            jsonobject1.addProperty("item", SilverLightingMain.prefix("animasheath").toString());

            json.add("result", jsonobject1);

            if (this.bladeId != null) {
                json.addProperty("blade", this.bladeId.toString());
            }

            json.addProperty("show_notification", this.showNotification);
        }

		@Override
		public ResourceLocation getId() {
			return recipeId;
		}

		@Override
		public RecipeSerializer<?> getType() {
			return AnimaSheathShapedRecipe.SERIALIZER;
		}

		@Override
		public JsonObject serializeAdvancement() {
            return this.advancement.serializeToJson();
		}

		@Override
		public ResourceLocation getAdvancementId() {
            return this.advancementId;
		}
		
	}
}
