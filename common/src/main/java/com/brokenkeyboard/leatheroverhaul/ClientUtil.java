package com.brokenkeyboard.leatheroverhaul;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;

public class ClientUtil {

    private static final int BAR_COLOR = Mth.color(0.4F, 0.4F, 1.0F);

    public static void renderBonusDurabilityBar(GuiGraphics guiGraphics, ItemStack stack, int xOffset, int yOffset) {
        if (Constants.VALID_ARMOR.contains(stack.getItem())) {
            int bonusDurability = stack.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0);
            if (bonusDurability > 0) {
                int barWidth = Math.min(1 + 12 * bonusDurability / ((int) (stack.getMaxDamage() * Config.KIT_BONUS_DURABILITY_MULTIPLIER.get())), 13);
                int offset = stack.isDamaged() ? 0 : 2;
                int xPos = xOffset + 2;
                int yPos = yOffset + 11;
                guiGraphics.fill(RenderType.guiOverlay(), xPos, yPos + offset, xPos + 13, yPos + 2 + offset, -16777216);
                guiGraphics.fill(RenderType.guiOverlay(), xPos, yPos + offset, xPos + barWidth, yPos + 1 + offset, BAR_COLOR | -16777216);
            }
        }
    }

    public static ResourceLocation resolveArmorTexture(ItemStack armor, ResourceLocation originalTexture) {
        if (Constants.VALID_ARMOR.contains(armor.getItem()) && armor.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0) > 0) {
            if (originalTexture.equals(Constants.LEATHER_OVERLAY_1)) {
                return Constants.LEATHER_ARMORED_1;
            } else if (originalTexture.equals(Constants.LEATHER_OVERLAY_2)) {
                return Constants.LEATHER_ARMORED_2;
            }
        }
        return originalTexture;
    }
}
