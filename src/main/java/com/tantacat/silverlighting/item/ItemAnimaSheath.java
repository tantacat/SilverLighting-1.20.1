package com.tantacat.silverlighting.item;

import java.util.List;
import java.util.function.Consumer;

import javax.annotation.Nullable;

import com.tantacat.silverlighting.data.AnimaSheathBuiltInRegistry;
import com.tantacat.silverlighting.data.AnimaSheathDefinition;

import mods.flammpfeil.slashblade.capability.slashblade.SlashBladeState;
import mods.flammpfeil.slashblade.event.SlashBladeEvent;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.item.SwordType;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;

public class ItemAnimaSheath extends ItemSlashBlade{

	public ItemAnimaSheath(Tier tier, int attackDamageIn, float attackSpeedIn, Properties builder) {
		super(tier, attackDamageIn, attackSpeedIn, builder);
	}
	
	@Override
	@OnlyIn(Dist.CLIENT)
    public void appendSwordType(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        var swordType = SwordType.from(stack);
        boolean goldenFlag = swordType.containsAll(List.of(SwordType.SOULEATER, SwordType.FIERCEREDGE));
        if (swordType.contains(SwordType.SEALED)) {
            tooltip.add(Component.translatable("slashblade.sword_type.noname").withStyle(ChatFormatting.DARK_GRAY));
            return;
        }
        if (swordType.contains(SwordType.BEWITCHED)) {
            tooltip.add(
                    Component.translatable("silverlighting.sword_type.bewitched")
                            .withStyle(goldenFlag ? ChatFormatting.AQUA : ChatFormatting.YELLOW));
        } else if (swordType.contains(SwordType.ENCHANTED)) {
            tooltip.add(Component.translatable("slashblade.sword_type.enchanted").withStyle(ChatFormatting.DARK_AQUA));
        } else {
            tooltip.add(Component.translatable("slashblade.sword_type.noname").withStyle(ChatFormatting.DARK_GRAY));
        }
        
    }
	
	@Override
	public boolean isDestructable(ItemStack stack) {
		return stack.getTag().contains("Destructable") || stack.getTag().getBoolean("Destructable");
	}
	
	@Override
	public <T extends LivingEntity> int damageItem(ItemStack stack, int amount, T entity, Consumer<T> onBroken) {
		if (stack.getMaxDamage() <= 0) {
            return 0;
        }

        if (amount <= 0) {
            return 0;
        }

        var cap = stack.getCapability(BLADESTATE).orElseThrow(NullPointerException::new);
        boolean current = cap.isBroken();

        if (stack.getDamageValue() + amount >= stack.getMaxDamage()) {
            amount = 0;
            stack.setDamageValue(stack.getMaxDamage() - 1);
            cap.setBroken(!MinecraftForge.EVENT_BUS.post(new SlashBladeEvent.BreakEvent(stack, cap)));
        }

        if (current != cap.isBroken()) {
            onBroken.accept(entity);
            if (entity instanceof ServerPlayer player) {
                stack.getShareTag();
                CriteriaTriggers.CONSUME_ITEM.trigger(player, stack);
            }

            if (entity instanceof Player player) {
                player.awardStat(Stats.ITEM_BROKEN.get(stack.getItem()));
            }
        }

        if (cap.isBroken() && this.isDestructable(stack)) {
        	ItemStack animasheath = entity.getServer().registryAccess().registry(AnimaSheathDefinition.REGISTRY_KEY).get().get(AnimaSheathBuiltInRegistry.ANIMASHEATH).getBlade();
            var state = stack.getCapability(BLADESTATE).orElse(new SlashBladeState(animasheath));
        	
            stack.getCapability(BLADESTATE).ifPresent(n -> {
            	n.deserializeNBT(animasheath.getCapability(BLADESTATE).orElse(n).serializeNBT());
            });
            
            stack.getTag().putBoolean("Unbreakable", true);
            stack.getTag().put("bladeState", state.serializeNBT());
        }
        
        return amount;
	}
}
