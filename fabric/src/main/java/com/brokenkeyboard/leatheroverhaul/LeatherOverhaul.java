package com.brokenkeyboard.leatheroverhaul;

import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.fml.config.ModConfig;

public class LeatherOverhaul implements ModInitializer {

    @Override
    public void onInitialize() {
        ModRegistry.bootstrap();
        NeoForgeConfigRegistry.INSTANCE.register(Constants.MOD_ID, ModConfig.Type.COMMON, Config.SPEC);
    }

    public static ItemAttributeModifiers modifyArmorAttributes(ItemStack itemStack, ItemAttributeModifiers modifiers) {
        if (Constants.VALID_ARMOR.contains(itemStack.getItem()) && itemStack.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0) > 0) {
            ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
            modifiers.modifiers().forEach(entry -> {
                ResourceLocation modifierID = entry.modifier().id();
                if (entry.attribute().equals(Attributes.ARMOR) && Constants.ARMOR_MODIFIERS.contains(modifierID)) {
                    builder.add(entry.attribute(), new AttributeModifier(modifierID, entry.modifier().amount() + 1, entry.modifier().operation()), entry.slot());
                } else {
                    builder.add(entry.attribute(), entry.modifier(), entry.slot());
                }
            });
            return builder.build();
        }
        return modifiers;
    }
}
