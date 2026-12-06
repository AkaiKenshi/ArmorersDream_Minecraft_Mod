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
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.chestplate(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.leggings(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.chestplate(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.leggings(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.chestplate(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.leggings(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.chestplate(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.leggings()
        );
    }

    private static void ArmorModelAPIRegister() {
        ResourceLocation model = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "geo/knight_armor.geo.json");
        ResourceLocation knightArmorTunic = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_tunic.png");
        ResourceLocation knightArmorIron = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_iron.png");
        ResourceLocation knightArmorGold = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_gold.png");
        ResourceLocation knightArmorDiamond = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_diamond.png");
        ResourceLocation knightArmorNetherite = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor_netherite.png");

        registerKnightArmorSet(
                model, knightArmorTunic, knightArmorIron,
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.helmet().get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.chestplate().get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.leggings().get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR.boots().get()
        );

        registerKnightArmorSet(
                model, knightArmorTunic, knightArmorGold,
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.helmet().get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.chestplate().get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.leggings().get(),
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.boots().get()
        );

        registerKnightArmorSet(
                model, knightArmorTunic, knightArmorDiamond,
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.helmet().get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.chestplate().get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.leggings().get(),
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.boots().get()
        );

        registerKnightArmorSet(
                model, knightArmorTunic, knightArmorNetherite,
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.helmet().get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.chestplate().get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.leggings().get(),
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.boots().get()
        );
    }

    private static void registerKnightArmorSet(
            ResourceLocation model,
            ResourceLocation tunicTexture,
            ResourceLocation metalTexture,
            Item helmet,
            Item chestplate,
            Item leggings,
            Item boots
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
                helmet,
                chestplate,
                leggings,
                boots
        );
    }
}