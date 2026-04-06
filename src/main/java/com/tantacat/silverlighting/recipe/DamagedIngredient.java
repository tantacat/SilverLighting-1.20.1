package com.tantacat.silverlighting.recipe;

import java.util.List;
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

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IIngredientSerializer;
import net.minecraftforge.registries.ForgeRegistries;

public class DamagedIngredient extends Ingredient{
	
	private int damage;
	private boolean meta;
	
	protected DamagedIngredient(Set<Item> pValues, int damage, boolean meta) {
		super(pValues.stream().map(item -> {
			ItemStack stack = new ItemStack(item);
			stack.setDamageValue(damage);
			return new Ingredient.ItemValue(stack);
		}));
		this.damage = damage;
		this.meta = meta;
	}
	
	public static DamagedIngredient of(ItemLike item)
	{
		return new DamagedIngredient(Set.of(item.asItem()), 0, false);
	}
	
	public DamagedIngredient damage(int damage)
	{
		this.damage = damage;
		return this;
	}
	
	public DamagedIngredient meta(boolean meta)
	{
		
		this.meta = meta;
		return this;
	}
	
	@Override
	public boolean test(ItemStack pStack) {
		return meta ? pStack.getDamageValue() == damage : pStack.getDamageValue() <= damage;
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
        
        json.addProperty("damage", Objects.requireNonNull(this.damage));
        json.addProperty("meta", Objects.requireNonNull(this.meta));
        
        return json;
    }
	
	@Override
    public @NotNull IIngredientSerializer<? extends Ingredient> getSerializer() {
		return Serializer.INSTANCE;
    }
	
	public static class Serializer implements IIngredientSerializer<DamagedIngredient> {
        public static final Serializer INSTANCE = new Serializer();

        @Override
        public @NotNull DamagedIngredient parse(FriendlyByteBuf buffer) {
        	Set<Item> items = Stream.generate(() -> buffer.readRegistryIdUnsafe(ForgeRegistries.ITEMS))
                    .limit(buffer.readVarInt()).collect(Collectors.toSet());
        	int damage = buffer.readInt();
        	boolean meta = buffer.readBoolean();
        	return new DamagedIngredient(items, damage, meta);
        }

        @Override
        public @NotNull DamagedIngredient parse(JsonObject json) {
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
            
            int damage = 0;
            boolean meta = false;
            if (json.has("damage"))
            	damage = GsonHelper.getAsInt(json, "damage");
            if (json.has("meta"))
            	meta = GsonHelper.getAsBoolean(json, "meta");
            return new DamagedIngredient(items, damage, meta);
        }

        @Override
        public void write(FriendlyByteBuf buffer, DamagedIngredient ingredient) {
        	buffer.writeVarInt(ingredient.getItems().length);
            for (int i = 0; i < ingredient.getItems().length; i++) {
                buffer.writeRegistryIdUnsafe(ForgeRegistries.ITEMS, ingredient.getItems()[i].getItem());
            }
            buffer.writeInt(ingredient.damage);
            buffer.writeBoolean(ingredient.meta);
        }

    }
}