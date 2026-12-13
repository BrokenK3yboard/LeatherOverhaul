package com.brokenkeyboard.leatheroverhaul;

import net.minecraft.world.item.ItemStack;

public class CommonUtil {

    public static int absorbDurabilityDamage(ItemStack itemStack, int incomingDamage) {
        if (Constants.VALID_ARMOR.contains(itemStack.getItem())) {
            int bonusDurability = itemStack.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0);
            if (incomingDamage >= bonusDurability) {
                itemStack.set(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0);
                return incomingDamage - bonusDurability;
            } else {
                itemStack.set(ModRegistry.LEATHER_BONUS_DURABILITY.value(), bonusDurability - incomingDamage);
                return 0;
            }
        }
        return incomingDamage;
    }
}
