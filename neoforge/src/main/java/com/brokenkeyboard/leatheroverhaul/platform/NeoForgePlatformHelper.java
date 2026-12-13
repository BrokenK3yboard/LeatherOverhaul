package com.brokenkeyboard.leatheroverhaul.platform;

import com.brokenkeyboard.leatheroverhaul.LeatherOverhaul;
import com.brokenkeyboard.leatheroverhaul.platform.services.IPlatformHelper;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.isProduction();
    }

    @Override
    public Holder<Item> createItem(String name, Supplier<Function<Item.Properties, Item>> itemFactory, UnaryOperator<Item.Properties> properties) {
        return LeatherOverhaul.ITEMS.registerItem(name, itemFactory.get(), properties.apply(new Item.Properties()));
    }

    @Override
    public Holder<SoundEvent> createSound(String name, Supplier<SoundEvent> soundEvent) {
        return LeatherOverhaul.SOUNDS.register(name, soundEvent);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Holder<DataComponentType<T>> createDataComponent(String name, UnaryOperator<DataComponentType.Builder<T>> operator) {
        return ((Holder<DataComponentType<T>>) (Holder<?>) LeatherOverhaul.DATA_COMPONENTS.registerComponentType(name, operator));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends CraftingRecipe> Holder<RecipeSerializer<T>> createRecipeSerializer(String name, RecipeSerializer<T> serializer) {
        return (Holder<RecipeSerializer<T>>) (Holder<?>) LeatherOverhaul.RECIPE_SERIALIZERS.register(name, () -> serializer);
    }
}