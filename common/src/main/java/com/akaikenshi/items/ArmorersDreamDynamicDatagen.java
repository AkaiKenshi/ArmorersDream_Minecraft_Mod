package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.SimpleTagBuilder;
import net.mehvahdjukaar.moonlight.api.resources.pack.DynamicServerResourceProvider;
import net.mehvahdjukaar.moonlight.api.resources.pack.PackGenerationStrategy;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ArmorItem.Type;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class ArmorersDreamDynamicDatagen extends DynamicServerResourceProvider {
    public ArmorersDreamDynamicDatagen() {
        super(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "dynamic_assets"),
                PackGenerationStrategy.REGEN_ON_EVERY_RELOAD);
    }

    @Override
    protected Collection<String> gatherSupportedNamespaces() {
        return List.of(ArmorersDreamMod.MOD_ID, "minecraft");
    }


    @Override
    protected void regenerateDynamicAssets(Consumer<ResourceGenTask> executor) {
        executor.accept((manager, sink) -> {
            SimpleTagBuilder head = SimpleTagBuilder.of(ItemTags.HEAD_ARMOR);
            SimpleTagBuilder chest = SimpleTagBuilder.of(ItemTags.CHEST_ARMOR);
            SimpleTagBuilder legs = SimpleTagBuilder.of(ItemTags.LEG_ARMOR);
            SimpleTagBuilder feet = SimpleTagBuilder.of(ItemTags.FOOT_ARMOR);
            SimpleTagBuilder trimmable = SimpleTagBuilder.of(ItemTags.TRIMMABLE_ARMOR);
            SimpleTagBuilder dyeable = SimpleTagBuilder.of(ItemTags.DYEABLE);

            for(ArmorersDreamArmor.ArmorSet set : ArmorersDreamArmor.ARMOR_SETS.values()) {
                ResourceLocation helmId = set.helmet().getId();
                ResourceLocation chestId = set.chestplate().getId();
                ResourceLocation legsId = set.leggings().getId();
                ResourceLocation feetId = set.boots().getId();

                head.add(helmId);
                chest.add(chestId);
                legs.add(legsId);
                feet.add(feetId);
                for(var piece : set.getAllArmorPieces()) {
                    trimmable.add(piece.getId());
                }
                for(var piece : set.getAllDyeableArmorPieces()) {
                    dyeable.add(piece.getId());
                }
                if(!set.tier().id().equals("netherite")) {
                    String materialId = BuiltInRegistries.ITEM.getKey(set.tier().paletteItem().get()).toString();
                    for (Type slot : List.of(Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS)) {
                        ResourceLocation pieceId = set.getPiece(slot).getId();
                        JsonObject recipe = createShapedArmorRecipe(slot, materialId, pieceId.toString());
                        sink.addJson(pieceId, recipe, ResType.RECIPES);
                    }
                }
            }
            sink.addTag(head, Registries.ITEM);
            sink.addTag(chest, Registries.ITEM);
            sink.addTag(legs, Registries.ITEM);
            sink.addTag(feet, Registries.ITEM);
            sink.addTag(trimmable, Registries.ITEM);
            sink.addTag(dyeable, Registries.ITEM);
        });
    }

    private static JsonObject createShapedArmorRecipe(Type slot, String materialItemId, String resultItemId) {
        JsonArray pattern = new JsonArray();
        switch (slot) {
            case HELMET -> {}
            case CHESTPLATE -> {}
            case LEGGINGS -> {}
            case BOOTS -> {}
            default -> throw new IllegalArgumentException("Unsupported armor slot " + slot);
        }

        JsonObject keyItem = new JsonObject();
        keyItem.addProperty("item", materialItemId);
        JsonObject key = new JsonObject();
        key.add("#", keyItem);

        JsonObject result = new JsonObject();
        result.addProperty("id", resultItemId);
        result.addProperty("count", 1);

        JsonObject recipe = new JsonObject();
        recipe.addProperty("type", "minecraft:crafting_shaped");
        recipe.add("pattern", pattern);
        recipe.add("key", key);
        recipe.add("result", result);
        return recipe;
    }
}
