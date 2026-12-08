package com.akaikenshi.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.ItemLike;
import net.rpg_foundation.armor_api.client.ArmorRenderContext;
import net.rpg_foundation.armor_api.client.ArmorRenderLayer;
import net.rpg_foundation.armor_api.client.ArmorRenderers;
import net.rpg_foundation.armor_api.client.GeoArmorRenderer;

import java.util.function.Supplier;

public class ArmorersDreamClient {

    public static void init() {
        armorModelAPIRegister();
        dyedColorItemRegister();
    }

    public static void dyedColorItemRegister() {
        @SuppressWarnings("unchecked")
        Supplier<? extends ItemLike>[] dyeableItems = ArmorersDreamItems.ARMOR_SETS.stream()
                .flatMap(set -> set.getAllDyeableArmorPieces().stream())
                .toArray(Supplier[]::new);

        ColorHandlerRegistry.registerItemColors(
                (stack, tintIndex) -> tintIndex == 0
                        ? FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(stack, 0xFFFFFF))
                        : -1,
                dyeableItems
        );
    }

    public static void armorModelAPIRegister() {

        for (var armorSet : ArmorersDreamItems.ARMOR_SETS) {
            ResourceLocation armorModel = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "geo/" + armorSet.style() + "_armor.geo.json");
            ResourceLocation tunicTexture = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/" + armorSet.style() + "_armor_tunic.png");
            ResourceLocation metalTexture = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/" + armorSet.style() + "_armor_" + armorSet.tier() + ".png");

            registerArmorSetModel(
                    armorModel, tunicTexture, metalTexture,
                    armorSet.helmet().get(),
                    armorSet.chestplate().get(),
                    armorSet.leggings().get(),
                    armorSet.boots().get()
            );
        }

    }

    private static void registerArmorSetModel(
            ResourceLocation model,
            ResourceLocation tunicTexture,
            ResourceLocation metalTexture,
            Item helmet, Item chestplate, Item leggings, Item boots
    ) {
        ArmorRenderers.register(
                GeoArmorRenderer.of(model, tunicTexture)
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                int tunicColor = FastColor.ARGB32.opaque(
                                        DyedItemColor.getOrDefault(ctx.stack(), 0xFFFFFF)
                                );
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(tunicTexture),
                                        ctx.stack().hasFoil()
                                );
                                ctx.model().renderToBuffer(
                                        ctx.matrices(),
                                        vc,
                                        ctx.light(),
                                        OverlayTexture.NO_OVERLAY,
                                        tunicColor
                                );
                            }
                        })
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(metalTexture),
                                        ctx.stack().hasFoil()
                                );
                                ctx.model().renderToBuffer(
                                        ctx.matrices(),
                                        vc,
                                        ctx.light(),
                                        OverlayTexture.NO_OVERLAY,
                                        0xFFFFFFFF
                                );
                            }
                        }),
                helmet, chestplate, leggings, boots
        );
    }
}