package com.tantacat.silverlighting.recipe;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jetbrains.annotations.NotNull;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;

import mods.flammpfeil.slashblade.registry.SlashArtsRegistry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IIngredientSerializer;
import net.minecraftforge.registries.ForgeRegistries;

public class RandomProudSoulSphereIngredient extends Ingredient{

	public static final List<ResourceLocation> allSA = new ArrayList<ResourceLocation>(); 
	public static final Set<String> hadSA = new HashSet<String>();  
	
	protected RandomProudSoulSphereIngredient(Set<Item> pValues) {
		super(pValues.stream().map(item -> {
			if (allSA.isEmpty())
			{
				SlashArtsRegistry.REGISTRY.get().getKeys().stream()
				.filter(t -> !t.equals(SlashArtsRegistry.NONE.getId()))
				.forEach(sa -> allSA.add(sa));
			}
			int index = new Random().nextInt(allSA.size());
			ItemStack stack = new ItemStack(item);
			stack.getOrCreateTag().putString("SpecialAttackType", allSA.get(index).toString());
			allSA.remove(index);
			return new Ingredient.ItemValue(stack); 
		}));
	}
	
	public static RandomProudSoulSphereIngredient of(ItemLike item)
	{
		return new RandomProudSoulSphereIngredient(Set.of(item.asItem()));
	}
	
	@Override
	public boolean test(ItemStack pStack) {
		
		boolean item = pStack.hasTag() && pStack.getTag().contains("SpecialAttackType"); 
		if (!item) {hadSA.clear(); return false;}
		
		String sa = pStack.getTag().getString("SpecialAttackType");
		boolean repeat = hadSA.contains(sa);
		if (hadSA.size() == 7)
			{hadSA.clear(); return !repeat;}
		else if (!repeat)
			return hadSA.add(sa);
		else
			{hadSA.clear(); return false;}
	}
	
	@Override
    public boolean isSimple() {
        return false;
    }

	@Override
    public @NotNull IIngredientSerializer<? extends Ingredient> getSerializer() {
		return Serializer.INSTANCE;
    }
	
	@Override
    public @NotNull JsonElement toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("type", Objects.requireNonNull(CraftingHelper.getID(Serializer.INSTANCE)).toString());
        if (getItems().length == 1) {
            json.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(List.of(getItems()).iterator().next().getItem())).toString());
        } else {
            JsonArray items = new JsonArray();
            // ensure the order of items in the set is deterministic when saved to JSON
            List.of(getItems()).stream().map(item -> ForgeRegistries.ITEMS.getKey(item.getItem())).sorted().forEach(name -> items.add(name.toString()));
            json.add("items", items);
        }
        return json;
    }
	
	public static class Serializer implements IIngredientSerializer<RandomProudSoulSphereIngredient> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public @NotNull RandomProudSoulSphereIngredient parse(FriendlyByteBuf buffer) {
        	Set<Item> items = Stream.generate(() -> buffer.readRegistryIdUnsafe(ForgeRegistries.ITEMS))
                    .limit(buffer.readVarInt()).collect(Collectors.toSet());
        	return new RandomProudSoulSphereIngredient(items);
        }

        @Override
        public @NotNull RandomProudSoulSphereIngredient parse(JsonObject json) {
        	Set<Item> items;
            if (json.has("item")) {
                items = Set.of(CraftingHelper.getItem(GsonHelper.getAsString(json, "item"), true));
            } else if (json.has("items")) {
                ImmutableSet.Builder<Item> builder = ImmutableSet.builder();
                JsonArray itemArray = GsonHelper.getAsJsonArray(json, "items");
                for (int i = 0; i < itemArray.size(); i++) {
                    builder.add(CraftingHelper.getItem(GsonHelper.convertToString(itemArray.get(i), "items[" + i + ']'),
                            true));
                }
                items = builder.build();
            } else {
                throw new JsonSyntaxException("Must set either 'item' or 'items'");
            }
            return new RandomProudSoulSphereIngredient(items);
        }

        @Override
        public void write(FriendlyByteBuf buffer, RandomProudSoulSphereIngredient ingredient) {
        	buffer.writeVarInt(ingredient.getItems().length);
            for (int i = 0; i < ingredient.getItems().length; i++) {
                buffer.writeRegistryIdUnsafe(ForgeRegistries.ITEMS, ingredient.getItems()[i].getItem());
            }
        }

    }
}
