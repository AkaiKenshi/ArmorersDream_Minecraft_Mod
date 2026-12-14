package com.akaikenshi.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.ItemLike;
import net.rpg_foundation.armor_api.client.ArmorRenderLayer;
import net.rpg_foundation.armor_api.client.ArmorRenderers;
import net.rpg_foundation.armor_api.client.GeoArmorRenderer;
import net.rpg_foundation.armor_api.client.layer.TrimLayer;

import java.util.List;
import java.util.function.Supplier;

public class ArmorersDreamClient {

    public static void init() {
        registerArmorRenderers();
        registerDyedColorItem();
    }

    public static void registerDyedColorItem() {
        @SuppressWarnings("unchecked")
        Supplier<ItemLike>[] dyeableItems = ArmorersDreamArmor.ARMOR_SETS.stream()
                .flatMap(set -> set.getAllDyeableArmorPieces().stream())
                .toArray(Supplier[]::new);


        ColorHandlerRegistry.registerItemColors(
                (stack, tintIndex) -> tintIndex == 0
                        ? FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(stack, 0xFFFFFFFF))
                        : -1,
                dyeableItems
        );
    }

    public static void registerArmorRenderers() {

        for (var armorSet : ArmorersDreamArmor.ARMOR_SETS) {
            ResourceLocation armorModel = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "geo/" + armorSet.style().id + "_armor.geo.json");
            ResourceLocation tunicTexture = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/" + armorSet.style().id + "_armor_tunic.png");
            ResourceLocation metalTexture = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/" + armorSet.style().id + "_armor_" + armorSet.tier().id + ".png");

            registerArmorSetModel(
                    armorModel, tunicTexture, metalTexture,
                    armorSet
            );
        }

    }

    private static void registerArmorSetModel(
            ResourceLocation model,
            ResourceLocation tunicTexture,
            ResourceLocation metalTexture,
            ArmorersDreamArmor.ArmorSet armorSet
    ) {
        ResourceLocation trimLocation = ResourceLocation.fromNamespaceAndPath
                (ArmorersDreamMod.MOD_ID, "trims/models/" + armorSet.style().id + "_armor_coast_trim");
        ArmorRenderLayer tunicLayer = ctx -> {
            int tunicColor = FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(ctx.stack(), 0xFFFFFFFF));

            var vc = ItemRenderer.getArmorFoilBuffer(
                    ctx.vertexConsumers(),
                    RenderType.armorCutoutNoCull(tunicTexture),
                    false
            );
            ctx.model().renderToBuffer(
                    ctx.matrices(),
                    vc,
                    ctx.light(),
                    OverlayTexture.NO_OVERLAY,
                    tunicColor
            );
        };
        ArmorRenderLayer metalLayer = ctx -> {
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
                    -1
            );
        };
        ArmorRenderLayer trimLayer = new TrimLayer(trimLocation, false);

        ArmorRenderers.register(
                new GeoArmorRenderer(model, tunicTexture, List.of(tunicLayer, metalLayer, trimLayer)),
                armorSet.getAllArmorPieces().stream()
                        .map(Supplier::get)
                        .toArray(ItemLike[]::new)
        );
    }
}