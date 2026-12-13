package com.brokenkeyboard.leatheroverhaul;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.IItemDecorator;
import org.jetbrains.annotations.NotNull;

public class RenderBonusDurability implements IItemDecorator {

    public static final RenderBonusDurability INSTANCE = new RenderBonusDurability();

    @Override
    public boolean render(@NotNull GuiGraphics guiGraphics, @NotNull Font font, @NotNull ItemStack itemStack, int xOffset, int yOffset) {
        ClientUtil.renderBonusDurabilityBar(guiGraphics, itemStack, xOffset, yOffset);
        return false;
    }
}
