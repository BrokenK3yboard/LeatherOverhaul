package com.brokenkeyboard.leatheroverhaul;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

public class ArmorKitItem extends Item {

    public ArmorKitItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        if (!getEquippedLeatherArmor(player).isEmpty()) {
            player.startUsingItem(usedHand);
            return InteractionResultHolder.consume(player.getItemInHand(usedHand));
        }
        return super.use(level, player, usedHand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        if (livingEntity instanceof ServerPlayer serverplayer) {
            CriteriaTriggers.CONSUME_ITEM.trigger(serverplayer, stack);
            serverplayer.awardStat(Stats.ITEM_USED.get(this));
        }

        for (ItemStack armor : getEquippedLeatherArmor(livingEntity)) {
            if (stack.getDamageValue() < stack.getMaxDamage()) {
                livingEntity.playSound(ModRegistry.ARMOR_KIT_USE.value(), 1.0F, 1.0F);
                if (level instanceof ServerLevel) {
                    armor.set(ModRegistry.LEATHER_BONUS_DURABILITY.value(), (int) (armor.getMaxDamage() * Config.KIT_BONUS_DURABILITY_MULTIPLIER.get()));
                    stack.hurtAndBreak(1, livingEntity, LivingEntity.getSlotForHand(livingEntity.getUsedItemHand()));
                }
            }
        }
        return super.finishUsingItem(stack, level, livingEntity);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 40;
    }

    private static List<ItemStack> getEquippedLeatherArmor(LivingEntity entity) {
        List<ItemStack> equippedArmor = (List<ItemStack>) entity.getArmorSlots();
        List<ItemStack> leatherArmors = new ArrayList<>();
        for (ItemStack stack : equippedArmor) {
            if (Constants.VALID_ARMOR.contains(stack.getItem()) && stack.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0) < (int) (stack.getMaxDamage() * Config.KIT_BONUS_DURABILITY_MULTIPLIER.get())) {
                leatherArmors.add(stack);
            }
        }
        return leatherArmors;
    }
}
