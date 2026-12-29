package com.akaikenshi.client;


import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.items.equipment.ArmorersDreamArmor.CustomTieredIngredient;
import com.akaikenshi.items.equipment.ArmorersDreamArmor.Tier;
import com.google.gson.JsonObject;
import net.mehvahdjukaar.moonlight.api.events.AfterLanguageLoadEvent;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.pack.DynamicClientResourceProvider;
import net.mehvahdjukaar.moonlight.api.resources.pack.PackGenerationStrategy;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceSink;
import net.mehvahdjukaar.moonlight.api.resources.textures.Palette;
import net.mehvahdjukaar.moonlight.api.resources.textures.Respriter;
import net.mehvahdjukaar.moonlight.api.resources.textures.TextureImage;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.Item;

import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ArmorersDreamDynamicAssets extends DynamicClientResourceProvider {

    protected ArmorersDreamDynamicAssets() {
        super(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "dynamic_assets"),
                PackGenerationStrategy.REGEN_ON_EVERY_RELOAD);
    }

    @Override
    protected Collection<String> gatherSupportedNamespaces() {
        return List.of(ArmorersDreamMod.MOD_ID, "minecraft");
    }

    @Override
    public void regenerateDynamicAssets(Consumer<ResourceGenTask> executor) {
        executor.accept((manager, sink) -> {
            generateArmorResources(manager, sink);
            generateItemResources(manager, sink);
        });
    }

    private void generateItemResources(ResourceManager manager, ResourceSink sink) {
        for (Tier tier : ArmorersDreamArmor.TIERS) {
            if (tier.armorRecipe().getRecipeType() == ArmorersDreamArmor.RecipeType.SMITH) continue;
            List<CustomTieredIngredient> customTieredIngredients = ArmorersDreamArmor.CUSTOM_INGREDIENTS.get(tier.ingredientType());
            for (var ingredient : customTieredIngredients)  {
                String itemId = ingredient.tierIngredientId().formatted(tier.id());
                String templateId = ingredient.tierIngredientId().formatted(tier.ingredientType());
                ResourceLocation templatePath = ResourceLocation.fromNamespaceAndPath(
                        ArmorersDreamMod.MOD_ID, "templates/item/"+templateId+".png");
                ResourceLocation outputId = ResourceLocation.fromNamespaceAndPath(
                        ArmorersDreamMod.MOD_ID, "item/"+itemId);

                sink.addTextureIfNotPresent(manager, outputId, () ->
                        createRecoloredTexture(manager, templatePath, tier.paletteItem().get()));

                ResourceLocation ingredientId = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, itemId);
                JsonObject textures = new JsonObject();
                textures.addProperty("layer0", ArmorersDreamMod.MOD_ID+":item/" + ingredientId.getPath());

                JsonObject model = new JsonObject();
                model.addProperty("parent", "minecraft:item/generated");
                model.add("textures",textures);

                sink.addItemModel(ingredientId, model);
            }
        }
    }

    private static void generateArmorResources(ResourceManager manager, ResourceSink sink) {
        for (ArmorersDreamArmor.ArmorSet set : ArmorersDreamArmor.ARMOR_SETS.values() )
        {
            String styleId = set.style().id();
            String tierId = set.tier().id();
            Item paletteItem = set.tier().paletteItem().get();

            ResourceLocation templatePath = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "templates/armor/"+styleId+"_armor_metal.png");
            ResourceLocation outputId = ResourceLocation.fromNamespaceAndPath(
                    ArmorersDreamMod.MOD_ID, "armor/"+styleId+"_armor_"+tierId);
            sink.addTextureIfNotPresent(manager, outputId, () ->
                    createRecoloredTexture(manager, templatePath, paletteItem));

            for (Type armorPiece : List.of(Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS)) {
                ResourceLocation pieceId = set.getPiece(armorPiece).getId();
                ResourceLocation armorPieceTemplatePath = ResourceLocation.fromNamespaceAndPath(
                        ArmorersDreamMod.MOD_ID, "templates/item/metal_" + styleId + "_" + armorPiece.getName() +".png");
                ResourceLocation armorPieceOutputId = ResourceLocation.fromNamespaceAndPath(
                        ArmorersDreamMod.MOD_ID, "item/" + pieceId.getPath());
                sink.addTextureIfNotPresent(manager, armorPieceOutputId, () ->
                        createRecoloredTexture(manager, armorPieceTemplatePath, paletteItem));
                JsonObject textures = new JsonObject();
                if (set.dyeableSlots().contains(armorPiece)){
                    textures.addProperty("layer0", ArmorersDreamMod.MOD_ID+":item/"+styleId+"_tunic_"+armorPiece.getName());
                    textures.addProperty("layer1", ArmorersDreamMod.MOD_ID+":item/" + pieceId.getPath());
                } else {
                    textures.addProperty("layer0", ArmorersDreamMod.MOD_ID+":item/" + pieceId.getPath());
                }

                JsonObject model = new JsonObject();
                model.addProperty("parent", "minecraft:item/generated");
                model.add("textures",textures);

                sink.addItemModel(pieceId,model);
            }
        }
    }


    @Override
    public void addDynamicTranslations(AfterLanguageLoadEvent languageEvent) {
        languageEvent.addEntry(
                "category.armorers_tab",
                "Armorer's Dream"
        );
        for (ArmorersDreamArmor.ArmorSet set : ArmorersDreamArmor.ARMOR_SETS.values()){
            for (var armorPiece : set.getAllArmorPieces()){
                ResourceLocation pieceId = armorPiece.getId();
                String key = "item." + pieceId.getNamespace()+"."+pieceId.getPath();
                languageEvent.addEntry(key, formatId(pieceId.getPath()));
            }
        }
        for (Tier tier: ArmorersDreamArmor.TIERS ) {
            if(tier.armorRecipe().getRecipeType() == ArmorersDreamArmor.RecipeType.SMITH) continue;
            for(var ingredient : ArmorersDreamArmor.CUSTOM_INGREDIENTS.get(tier.ingredientType())){
                String id = ingredient.tierIngredientId().formatted(tier.id());
                ResourceLocation itemId = ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, id);
                String key = "item." + itemId.getNamespace()+"."+itemId.getPath();
                languageEvent.addEntry(key, formatId(itemId.getPath()));
            }
        }
    }

    private static String formatId(String path) {
        return Arrays.stream(path.split("_"))
                .filter(word -> !word.isEmpty())
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }

    private static TextureImage createRecoloredTexture(
            ResourceManager manager,
            ResourceLocation templatePath,
            Item paletteItem
    ) {
        try {
            ResourceLocation palettePath = RPUtils.findFirstItemTextureLocation(manager, paletteItem);
            try (TextureImage template = TextureImage.open(manager, templatePath);
                 TextureImage paletteSource = TextureImage.open(manager, palettePath)){
                Palette targetPalette = Palette.fromImage(paletteSource);
                return Respriter.of(template).recolor(targetPalette);
            }
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to generate dynamic texture for " + paletteItem + " using " + templatePath,
                    e
            );
        }
    }
}
