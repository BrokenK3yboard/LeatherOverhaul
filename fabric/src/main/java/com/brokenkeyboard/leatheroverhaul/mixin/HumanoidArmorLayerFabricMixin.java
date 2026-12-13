package com.brokenkeyboard.leatheroverhaul.mixin;

import com.brokenkeyboard.leatheroverhaul.ClientUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerFabricMixin {

    @WrapOperation(method = "renderArmorPiece", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ArmorMaterial$Layer;texture(Z)Lnet/minecraft/resources/ResourceLocation;"))
    private ResourceLocation changeArmorTexture(ArmorMaterial.Layer layer, boolean innerTexture, Operation<ResourceLocation> original, @Local(ordinal = 0) ItemStack itemStack) {
        return ClientUtil.resolveArmorTexture(itemStack, original.call(layer, innerTexture));
    }
}
