package com.brokenkeyboard.leatheroverhaul;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Constants {

	public static final String MOD_ID = "leatheroverhaul";
	public static final String MOD_NAME = "Leather Overhaul";
	public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

    public static final List<Item> VALID_ARMOR = List.of(Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE, Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS);

    public static final List<ResourceLocation> ARMOR_MODIFIERS = List.of(
            ResourceLocation.withDefaultNamespace("armor." + ArmorItem.Type.HELMET.getName()),
            ResourceLocation.withDefaultNamespace("armor." + ArmorItem.Type.CHESTPLATE.getName()),
            ResourceLocation.withDefaultNamespace("armor." + ArmorItem.Type.LEGGINGS.getName()),
            ResourceLocation.withDefaultNamespace("armor." + ArmorItem.Type.BOOTS.getName()));

    public static final ResourceLocation LEATHER_OVERLAY_1 = ResourceLocation.withDefaultNamespace("textures/models/armor/leather_layer_1_overlay.png");
    public static final ResourceLocation LEATHER_OVERLAY_2 = ResourceLocation.withDefaultNamespace("textures/models/armor/leather_layer_2_overlay.png");
    public static final ResourceLocation LEATHER_ARMORED_1 = ModRegistry.location("textures/models/armor/leather_armored_layer_1_overlay.png");
    public static final ResourceLocation LEATHER_ARMORED_2 = ModRegistry.location("textures/models/armor/leather_armored_layer_2_overlay.png");
}