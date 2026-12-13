package com.brokenkeyboard.leatheroverhaul.platform.services;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface IPlatformHelper {

    /**
     * Gets the name of the current platform
     *
     * @return The name of the current platform.
     */
    String getPlatformName();

    /**
     * Checks if a mod with the given id is loaded.
     *
     * @param modId The mod to check if it is loaded.
     * @return True if the mod is loaded, false otherwise.
     */
    boolean isModLoaded(String modId);

    /**
     * Check if the game is currently in a development environment.
     *
     * @return True if in a development environment, false otherwise.
     */
    boolean isDevelopmentEnvironment();

    /**
     * Gets the name of the environment type as a string.
     *
     * @return The name of the environment type.
     */
    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }

    /**
     * Register an item.
     *
     * @return Holder object for item.
     */
    Holder<Item> createItem(String name, Supplier<Function<Item.Properties, Item>> itemFactory, UnaryOperator<Item.Properties> properties);

    /**
     * Register a sound.
     *
     * @return Holder object for sound.
     */
    Holder<SoundEvent> createSound(String name, Supplier<SoundEvent> soundEvent);

    /**
     * Register a data component.
     *
     * @return Holder object for data component.
     */
    <T> Holder<DataComponentType<T>> createDataComponent(String name, UnaryOperator<DataComponentType.Builder<T>> operator);

    /**
     * Register a custom recipe serializer
     *
     * @return Holder object for recipe serializer.
     */
    <T extends CraftingRecipe> Holder<RecipeSerializer<T>> createRecipeSerializer(String name, RecipeSerializer<T> serializer);
}