package com.brokenkeyboard.leatheroverhaul.platform;

import com.brokenkeyboard.leatheroverhaul.ModRegistry;
import com.brokenkeyboard.leatheroverhaul.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public Holder<Item> createItem(String name, Supplier<Function<Item.Properties, Item>> itemFactory, UnaryOperator<Item.Properties> properties) {
        return Registry.registerForHolder(BuiltInRegistries.ITEM, ModRegistry.location(name), itemFactory.get().apply(properties.apply(new Item.Properties())));
    }

    @Override
    public Holder<SoundEvent> createSound(String name, Supplier<SoundEvent> soundEvent) {
        return Registry.registerForHolder(BuiltInRegistries.SOUND_EVENT, ModRegistry.location(name), soundEvent.get());
    }

    @Override
    public <T> Holder<DataComponentType<T>> createDataComponent(String name, UnaryOperator<DataComponentType.Builder<T>> operator) {
        return Holder.direct(Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, ModRegistry.location(name), operator.apply(DataComponentType.builder()).build()));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends CraftingRecipe> Holder<RecipeSerializer<T>> createRecipeSerializer(String name, RecipeSerializer<T> serializer) {
        return ((Holder<RecipeSerializer<T>>) (Holder<?>) Registry.registerForHolder(BuiltInRegistries.RECIPE_SERIALIZER, ModRegistry.location(name), serializer));
    }
}
