package com.akaikenshi.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.mehvahdjukaar.moonlight.api.platform.RegHelper;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.ItemLike;
import net.rpg_foundation.armor_api.client.ArmorRenderLayer;
import net.rpg_foundation.armor_api.client.ArmorRenderers;
import net.rpg_foundation.armor_api.client.GeoArmorRenderer;
import net.rpg_foundation.armor_api.client.layer.TrimLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class ArmorersDreamClient {

    public static void init() {
        RegHelper.registerDynamicResourceProvider(new ArmorersDreamDynamicAssets());
        registerDyeableItemColors();
    }

    public static void registerArmorSetsModel() {
        for (ArmorersDreamArmor.ArmorSet set : ArmorersDreamArmor.ARMOR_SETS.values()) {
            String styleId = set.style().id();
            String tierId = set.tier().id();
            ResourceLocation setModel = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "geo/" + styleId + "_armor.geo.json");
            ResourceLocation setTunicTexture = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "textures/armor/" + styleId + "_armor_tunic.png");
            ResourceLocation setUntintedTexture = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "textures/armor/" + styleId + "_armor_untinted.png");
            ResourceLocation setMetalTexture = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "textures/armor/" + styleId + "_armor_" + tierId + ".png");
            ResourceLocation setTrimTexture = styleId.equals("knight")
                    ? null
                    : ResourceLocation.fromNamespaceAndPath(
                            ArmorersDreamMod.MOD_ID, "trims/models/" + styleId + "_armor_coast_trim");
            Item[] dyeableItems = set.getAllDyeableArmorPieces().stream()
                    .map(Supplier::get)
                    .toArray(Item[]::new);
            Item[] undyeableItems = set.getAllArmorPieces().stream()
                    .filter(piece -> !set.getAllDyeableArmorPieces().contains(piece))
                    .map(Supplier::get)
                    .toArray(Item[]::new);

            if (dyeableItems.length > 0)
                registerDyeableArmorModel(setModel, setTunicTexture, setMetalTexture, setUntintedTexture, setTrimTexture, dyeableItems);
            if (undyeableItems.length > 0)
                registerArmorModel(setModel, setMetalTexture, setUntintedTexture, setTrimTexture, undyeableItems);
        }
    }

    private static void registerDyeableItemColors() {
        @SuppressWarnings("unchecked")
        Supplier<ItemLike>[] dyeableItems = ArmorersDreamArmor.ARMOR_SETS.values().stream()
                .flatMap(set -> set.getAllDyeableArmorPieces().stream())
                .toArray(Supplier[]::new);

        if (dyeableItems.length > 0) {
            ColorHandlerRegistry.registerItemColors(
                    (stack, tintIndex) -> tintIndex == 0
                            ? FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(stack, 0xFFFFFFFF))
                            : -1,
                    dyeableItems
            );
        }
    }
    private static void registerArmorModel(
            ResourceLocation model,
            ResourceLocation texture,
            ResourceLocation untintedTexture,
            ResourceLocation trimTexture,
            Item ... items
    ) {
        var renderer = GeoArmorRenderer.of(model, texture)
                .layer(ctx -> {
                    var vc = ItemRenderer.getArmorFoilBuffer(ctx.vertexConsumers(), RenderType.armorCutoutNoCull(untintedTexture), ctx.stack().hasFoil());
                    ctx.model().renderToBuffer(ctx.matrices(), vc, ctx.light(), OverlayTexture.NO_OVERLAY, -1);
                });
        if (trimTexture != null) {
            renderer = renderer.trim(trimTexture, false);
        }
        ArmorRenderers.register(renderer, items);
    }

    private static void registerDyeableArmorModel(
            ResourceLocation model,
            ResourceLocation tunicTexture,
            ResourceLocation metalTexture,
            ResourceLocation untintedTexture,
            ResourceLocation trimLocation,
            Item ... items
    ) {
        ArmorRenderLayer tunicLayer = ctx -> {
            int tunicColor = FastColor.ARGB32.opaque(DyedItemColor.getOrDefault(ctx.stack(), 0xFFFFFFFF));
            var vc = ItemRenderer.getArmorFoilBuffer(ctx.vertexConsumers(), RenderType.armorCutoutNoCull(tunicTexture), false);
            ctx.model().renderToBuffer(ctx.matrices(), vc, ctx.light(), OverlayTexture.NO_OVERLAY, tunicColor);
        };
        ArmorRenderLayer metalLayer = ctx -> {
            var vc = ItemRenderer.getArmorFoilBuffer(ctx.vertexConsumers(), RenderType.armorCutoutNoCull(metalTexture), ctx.stack().hasFoil());
            ctx.model().renderToBuffer(ctx.matrices(), vc, ctx.light(), OverlayTexture.NO_OVERLAY, -1);
        };
        ArmorRenderLayer untintedLayer = ctx -> {
            var vc = ItemRenderer.getArmorFoilBuffer(ctx.vertexConsumers(), RenderType.armorCutoutNoCull(untintedTexture), ctx.stack().hasFoil());
            ctx.model().renderToBuffer(ctx.matrices(), vc, ctx.light(), OverlayTexture.NO_OVERLAY, -1);
        };
        List<ArmorRenderLayer> layers = new ArrayList<>(List.of(tunicLayer, metalLayer, untintedLayer));
        if (trimLocation != null) {
            layers.add(new TrimLayer(trimLocation, false));
        }

        ArmorRenderers.register(
                new GeoArmorRenderer(model, tunicTexture, layers),
                items
        );
    }
}
