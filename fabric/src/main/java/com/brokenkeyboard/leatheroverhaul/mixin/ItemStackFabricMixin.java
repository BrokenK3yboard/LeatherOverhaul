package com.brokenkeyboard.leatheroverhaul.mixin;

import com.brokenkeyboard.leatheroverhaul.CommonUtil;
import com.brokenkeyboard.leatheroverhaul.LeatherOverhaul;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemStack.class)
public class ItemStackFabricMixin {

    @WrapOperation(method = "addAttributeTooltips", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"))
    private Object modifyAttributeModifiersTooltip(ItemStack itemStack, DataComponentType<ItemAttributeModifiers> dataComponentType, Object o, Operation<Object> original) {
        ItemAttributeModifiers modifiers = (ItemAttributeModifiers) original.call(itemStack, dataComponentType, o);
        return LeatherOverhaul.modifyArmorAttributes(itemStack, modifiers);
    }

    @WrapOperation(method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlot;Ljava/util/function/BiConsumer;)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/Item;getDefaultAttributeModifiers()Lnet/minecraft/world/item/component/ItemAttributeModifiers;"))
    private ItemAttributeModifiers modifyForEach1(Item item, Operation<ItemAttributeModifiers> original) {
        ItemAttributeModifiers modifiers = original.call(item);
        return LeatherOverhaul.modifyArmorAttributes((ItemStack) (Object) this, modifiers);
    }

    @WrapOperation(method = "forEachModifier(Lnet/minecraft/world/entity/EquipmentSlotGroup;Ljava/util/function/BiConsumer;)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/Item;getDefaultAttributeModifiers()Lnet/minecraft/world/item/component/ItemAttributeModifiers;"))
    private ItemAttributeModifiers modifyForEach2(Item item, Operation<ItemAttributeModifiers> original) {
        ItemAttributeModifiers modifiers = original.call(item);
        return LeatherOverhaul.modifyArmorAttributes((ItemStack) (Object) this, modifiers);
    }

    @WrapOperation(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;processDurabilityChange(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;I)I"))
    private int absorbDurabilityDamage(ServerLevel level, ItemStack stack, int damage, Operation<Integer> original) {
        return CommonUtil.absorbDurabilityDamage(stack, original.call(level, stack, damage));
    }
}
