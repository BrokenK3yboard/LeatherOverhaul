package com.brokenkeyboard.leatheroverhaul;

import com.google.common.collect.Lists;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.List;

public class LeatherRecycleRecipe extends CustomRecipe {

    public LeatherRecycleRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput craftingInput, Level level) {
        List<ItemStack> list = Lists.newArrayList();
        return validRecipe(list, craftingInput);
    }

    @Override
    public ItemStack assemble(CraftingInput craftingInput, HolderLookup.Provider provider) {
        List<ItemStack> list = Lists.newArrayList();
        if (validRecipe(list, craftingInput)) {
            ItemStack leather = ItemStack.EMPTY;

            for (ItemStack stack : list) {
                if (Constants.VALID_ARMOR.contains(stack.getItem()) || stack.is(Items.LEATHER_HORSE_ARMOR) || stack.is(Items.SADDLE)) {
                    leather = stack;
                }
            }

            if (Constants.VALID_ARMOR.contains(leather.getItem())) {
                int damagePercent = 100 - (int) ((double) (leather.getDamageValue()) / (double) leather.getMaxDamage() * 100);
                return new ItemStack(Items.LEATHER, damagePercent >= 50 ? 2 : 1);
            } else {
                return new ItemStack(Items.LEATHER, 3);
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRegistry.LEATHER_RECYCLE_RECIPE.value();
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> nonnulllist = NonNullList.withSize(input.size(), ItemStack.EMPTY);

        for (int i = 0; i < nonnulllist.size(); ++i) {
            ItemStack itemstack = input.getItem(i);
            if (itemstack.getItem().getCraftingRemainingItem() != null) {
                nonnulllist.set(i, new ItemStack(itemstack.getItem().getCraftingRemainingItem()));
            } else if (itemstack.is(Items.SHEARS)) {
                ItemStack shears = itemstack.copy();
                shears.setDamageValue(itemstack.getDamageValue() + 2);

                if(shears.getDamageValue() > shears.getMaxDamage())
                    shears = ItemStack.EMPTY;

                nonnulllist.set(i, shears);
                break;
            }
        }
        return nonnulllist;
    }

    private boolean validRecipe(List<ItemStack> list, CraftingInput input) {
        boolean hasShears = false;
        boolean hasLeather = false;

        for (int i = 0; i < input.size(); ++i) {
            ItemStack itemstack = input.getItem(i);
            if (itemstack.is(Items.SHEARS)) {
                list.add(itemstack);
                hasShears = true;
            } else if (Constants.VALID_ARMOR.contains(itemstack.getItem()) || itemstack.is(Items.LEATHER_HORSE_ARMOR) || itemstack.is(Items.SADDLE)) {
                list.add(itemstack);
                hasLeather = true;
            }
        }
        return list.size() == 2 && hasShears && hasLeather;
    }
}
