package com.tantacat.silverlighting.recipe;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jetbrains.annotations.NotNull;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.tantacat.silverlighting.item.SilverLightingItems;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IIngredientSerializer;
import net.minecraftforge.registries.ForgeRegistries;

public class AnimaSheathIngredient extends Ingredient{

	private final Set<Item> items;
	private final AnimaSheathRequestDefinition request;
	
	protected AnimaSheathIngredient(Set<Item> items, AnimaSheathRequestDefinition request) {
        super(items.stream().map(item -> {
            ItemStack stack = new ItemStack(item);
            // copy NBT to prevent the stack from modifying the original, as capabilities or
            // vanilla item durability will modify the tag
            request.initItemStack(stack);
            return new Ingredient.ItemValue(stack);
        }));
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Cannot create a SlashBladeIngredient with no items");
        }
        this.items = Collections.unmodifiableSet(items);
        this.request = request;
    }
	
	public static AnimaSheathIngredient of(AnimaSheathRequestDefinition request) {
        return new AnimaSheathIngredient(Set.of(SilverLightingItems.ANIMA_SHEATH.get()), request);
    }
	
	public static AnimaSheathIngredient of(ItemLike item, AnimaSheathRequestDefinition request) {
		return new AnimaSheathIngredient(Set.of(item.asItem()), request);
	}
	
	@Override
    public boolean test(ItemStack input) {
        if (input == null) {
            return false;
        }
        return items.contains(input.getItem()) && this.request.test(input);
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
        if (items.size() == 1) {
            json.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(items.iterator().next())).toString());
        } else {
            JsonArray items = new JsonArray();
            // ensure the order of items in the set is deterministic when saved to JSON
            this.items.stream().map(ForgeRegistries.ITEMS::getKey).sorted().forEach(name -> items.add(name.toString()));
            json.add("items", items);
        }
        json.add("request", this.request.toJson());
        return json;
    }
	
	public static class Serializer implements IIngredientSerializer<AnimaSheathIngredient> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public @NotNull AnimaSheathIngredient parse(FriendlyByteBuf buffer) {
            Set<Item> items = Stream.generate(() -> buffer.readRegistryIdUnsafe(ForgeRegistries.ITEMS))
                    .limit(buffer.readVarInt()).collect(Collectors.toSet());
            AnimaSheathRequestDefinition request = AnimaSheathRequestDefinition.fromNetwork(buffer);
            return new AnimaSheathIngredient(items, request);
        }

        @Override
        public @NotNull AnimaSheathIngredient parse(JsonObject json) {
            // parse items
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
            var request = AnimaSheathRequestDefinition.fromJSON(json.getAsJsonObject("request"));
            return new AnimaSheathIngredient(items, request);
        }

        @Override
        public void write(FriendlyByteBuf buffer, AnimaSheathIngredient ingredient) {
            buffer.writeVarInt(ingredient.items.size());
            for (Item item : ingredient.items) {
                buffer.writeRegistryIdUnsafe(ForgeRegistries.ITEMS, item);
            }
            ingredient.request.toNetwork(buffer);
        }

    }
}
