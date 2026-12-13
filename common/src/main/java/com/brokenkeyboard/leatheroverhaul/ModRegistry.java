package com.brokenkeyboard.leatheroverhaul;

import com.brokenkeyboard.leatheroverhaul.platform.Services;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;

public class ModRegistry {

    public static final Holder<Item> ARMOR_KIT = Services.PLATFORM.createItem("armor_kit", () -> ArmorKitItem::new, properties -> new Item.Properties().durability(4));
    public static final Holder<SoundEvent> ARMOR_KIT_USE = Services.PLATFORM.createSound("armor_kit_use", () -> SoundEvent.createVariableRangeEvent(location("armor_kit_use")));
    public static final Holder<DataComponentType<Integer>> LEATHER_BONUS_DURABILITY = Services.PLATFORM.createDataComponent("leather_bonus_durability", builder -> builder.persistent(Codec.INT));
    public static final Holder<RecipeSerializer<LeatherRecycleRecipe>> LEATHER_RECYCLE_RECIPE = Services.PLATFORM.createRecipeSerializer("crafting_special_leather_recycle", new SimpleCraftingRecipeSerializer<>(LeatherRecycleRecipe::new));

    public static ResourceLocation location(String name) {
        return ResourceLocation.fromNamespaceAndPath(Constants.MOD_ID, name);
    }

    public static void bootstrap() {}
}
