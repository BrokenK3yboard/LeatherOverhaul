package com.brokenkeyboard.leatheroverhaul.datagen;

import com.brokenkeyboard.leatheroverhaul.LeatherRecycleRecipe;
import com.brokenkeyboard.leatheroverhaul.ModRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class LORecipesProvider extends RecipeProvider {

    public LORecipesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModRegistry.ARMOR_KIT.value())
                .define('L', Tags.Items.LEATHERS)
                .define('S', Tags.Items.STRINGS)
                .pattern("SL")
                .pattern("LS")
                .unlockedBy("has_leather", has(Tags.Items.STRINGS))
                .unlockedBy("has_string", has(Tags.Items.LEATHERS))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, Items.BUNDLE)
                .define('S', Tags.Items.STRINGS)
                .define('L', Tags.Items.LEATHERS)
                .pattern("S")
                .pattern("L")
                .group("bundles")
                .unlockedBy("has_string", has(Tags.Items.STRINGS))
                .unlockedBy("has_leather", has(Tags.Items.LEATHERS))
                .save(recipeOutput);

        SpecialRecipeBuilder.special(LeatherRecycleRecipe::new)
                .save(recipeOutput, "crafting_special_leather_recycle");
    }
}
