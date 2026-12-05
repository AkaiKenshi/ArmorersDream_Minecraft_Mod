package com.akaikenshi.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.component.DyedItemColor;
import net.rpg_foundation.armor_api.client.ArmorRenderContext;
import net.rpg_foundation.armor_api.client.ArmorRenderLayer;
import net.rpg_foundation.armor_api.client.ArmorRenderers;
import net.rpg_foundation.armor_api.client.GeoArmorRenderer;

public class ArmorersDreamClient {

    public static void init() {
        ArmorModelAPIRegister();
        DyedColorItemRegister();
    }

    private static void DyedColorItemRegister() {
        ColorHandlerRegistry.registerItemColors(
                (stack, tintIndex) -> tintIndex == 0
                        ? FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(stack, 0xFFFFFF))
                        : -1,
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE,
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS,
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE,
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS,
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE,
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS,
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE,
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS
        );
    }

    private static void ArmorModelAPIRegister() {
        ResourceLocation model = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "geo/knight_armor.geo.json");
        ResourceLocation knightArmorTunic = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_tunic.png");
        ResourceLocation knightArmorIron = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_iron.png");
        ResourceLocation knightArmorGold = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_gold.png");
        ResourceLocation knightArmorDiamond = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_diamond.png");
        ResourceLocation knightArmorNetherite = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_netherite.png");

        ArmorRenderers.register(
                GeoArmorRenderer.of(model, knightArmorTunic)
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(knightArmorIron),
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
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get()
        );

        ArmorRenderers.register(
                GeoArmorRenderer.of(model, knightArmorTunic)
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(knightArmorGold),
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
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get()
        );

        ArmorRenderers.register(
                GeoArmorRenderer.of(model, knightArmorTunic)
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(knightArmorDiamond),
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
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get()
        );

        ArmorRenderers.register(
                GeoArmorRenderer.of(model, knightArmorTunic)
                        .layer(new ArmorRenderLayer() {
                            @Override
                            public void render(ArmorRenderContext ctx) {
                                var vc = ItemRenderer.getArmorFoilBuffer(
                                        ctx.vertexConsumers(),
                                        RenderType.armorCutoutNoCull(knightArmorNetherite),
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
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get()
        );
    }


}
