package com.brokenkeyboard.leatheroverhaul;


import com.brokenkeyboard.leatheroverhaul.datagen.LeatherDrops;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.event.RegisterItemDecorationsEvent;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@Mod(Constants.MOD_ID)
public class LeatherOverhaul {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID);
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, Constants.MOD_ID);
    public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Constants.MOD_ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Constants.MOD_ID);
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> GLM = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Constants.MOD_ID);
    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<LeatherDrops>> LEATHER_DROPS = GLM.register("bastion_loot", () -> LeatherDrops.CODEC);

    public LeatherOverhaul(ModContainer modContainer, IEventBus eventBus) {
        ModRegistry.bootstrap();
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ITEMS.register(eventBus);
        SOUNDS.register(eventBus);
        DATA_COMPONENTS.register(eventBus);
        RECIPE_SERIALIZERS.register(eventBus);
        GLM.register(eventBus);
    }

    @EventBusSubscriber(modid = Constants.MOD_ID)
    public static class Events {

        @SubscribeEvent
        public static void modifyItemAttributes(ItemAttributeModifierEvent event) {
            ItemStack itemStack = event.getItemStack();
            if (Constants.VALID_ARMOR.contains(itemStack.getItem()) && itemStack.getOrDefault(ModRegistry.LEATHER_BONUS_DURABILITY.value(), 0) > 0) {
                event.getModifiers().forEach(entry -> {
                    ResourceLocation modifierID = entry.modifier().id();
                    if (entry.attribute().equals(Attributes.ARMOR) && Constants.ARMOR_MODIFIERS.contains(modifierID)) {
                        event.replaceModifier(entry.attribute(), new AttributeModifier(modifierID, entry.modifier().amount() + 1, entry.modifier().operation()), entry.slot());
                    }
                });
            }
        }
    }

    @EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void renderDurability(RegisterItemDecorationsEvent event) {
            event.register(Items.LEATHER_HELMET, RenderBonusDurability.INSTANCE);
            event.register(Items.LEATHER_CHESTPLATE, RenderBonusDurability.INSTANCE);
            event.register(Items.LEATHER_LEGGINGS, RenderBonusDurability.INSTANCE);
            event.register(Items.LEATHER_BOOTS, RenderBonusDurability.INSTANCE);
        }
    }
}