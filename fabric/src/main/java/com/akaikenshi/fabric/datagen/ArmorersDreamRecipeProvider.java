package com.akaikenshi.fabric.datagen;

import com.akaikenshi.items.ArmorersDreamItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ArmorersDreamRecipeProvider extends FabricRecipeProvider {
    public ArmorersDreamRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.IRON_ARMOR_PLATING.get(), 1)
                .pattern("II ")
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), 1)
                .pattern("II ")
                .define('I', Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(recipeOutput);

    ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.CUT_DIAMOND.get(), 1)
                .pattern("II ")
                .define('I', Items.DIAMOND)
                .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                .save(recipeOutput);

        SetPatterns knightRecipePatterns = new SetPatterns(
                List.of("PXP", "X X"),
                List.of("P P", "XPX", "WWW"),
                List.of("PXP", "P P", "W W"),
                List.of("P P", "X X")
        );

        buildArmorSetRecipe(ArmorersDreamItems.IRON_KNIGHT_ARMOR, knightRecipePatterns,Items.IRON_INGOT, ArmorersDreamItems.IRON_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR, knightRecipePatterns,Items.GOLD_INGOT, ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR, knightRecipePatterns, Items.DIAMOND, ArmorersDreamItems.CUT_DIAMOND.get(), recipeOutput);
        buildNethirteArmorSetRecipe(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR, ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR, recipeOutput);

        SetPatterns archerRecipePatterns = new SetPatterns(
                List.of("XPX","X X"),
                List.of("X X", "PXP", "WWW"),
                List.of("XXX","P P","W W"),
                List.of("X X","P P")
        );

        buildArmorSetRecipe(ArmorersDreamItems.IRON_ARCHER_ARMOR, archerRecipePatterns, Items.IRON_INGOT, ArmorersDreamItems.IRON_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.GOLDEN_ARCHER_ARMOR, archerRecipePatterns, Items.GOLD_INGOT, ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.DIAMOND_ARCHER_ARMOR, archerRecipePatterns, Items.DIAMOND, ArmorersDreamItems.CUT_DIAMOND.get(), recipeOutput);
        buildNethirteArmorSetRecipe(ArmorersDreamItems.DIAMOND_ARCHER_ARMOR, ArmorersDreamItems.NETHERITE_ARCHER_ARMOR, recipeOutput);
    
        SetPatterns paladinRecipePatterns = new SetPatterns(
                List.of("PXP", "P P"),
                List.of("P P", "PXP", "WWW"),
                List.of("PXP","P P","W W"),
                List.of("P P","P P")
        );

        buildArmorSetRecipe(ArmorersDreamItems.IRON_PALADIN_ARMOR, paladinRecipePatterns, Items.IRON_INGOT, ArmorersDreamItems.IRON_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.GOLDEN_PALADIN_ARMOR, paladinRecipePatterns, Items.GOLD_INGOT, ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), recipeOutput);
        buildArmorSetRecipe(ArmorersDreamItems.DIAMOND_PALADIN_ARMOR, paladinRecipePatterns, Items.DIAMOND, ArmorersDreamItems.CUT_DIAMOND.get(), recipeOutput);
        buildNethirteArmorSetRecipe(ArmorersDreamItems.DIAMOND_PALADIN_ARMOR, ArmorersDreamItems.NETHERITE_PALADIN_ARMOR, recipeOutput);
    }

    private void buildArmorSetRecipe(ArmorersDreamItems.ArmorSet armorSet, SetPatterns recipes, Item ingot, Item plating, RecipeOutput recipeOutput) {
        for (var armorPiece : armorSet.getAllArmorPieces()) {
            List<String> currentRecipe = switch (((ArmorItem) armorPiece.get()).getType()) {
                case HELMET -> recipes.helmet;
                case CHESTPLATE -> recipes.chestplate;
                case LEGGINGS -> recipes.leggings;
                case BOOTS -> recipes.boots;
                default -> throw new IllegalArgumentException("Unsupported Slot");
            };
            var recipe = ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, armorPiece.get(), 1);
            for (var recipeLine : currentRecipe) {
                recipe.pattern(recipeLine);
            }
            if (currentRecipe.stream().anyMatch(line -> line.indexOf('W') >= 0)) {
                recipe.define('W', ItemTags.WOOL);
            }
            if (currentRecipe.stream().anyMatch(line -> line.indexOf('X') >= 0)) {
                recipe.define('X', ingot);
            }
            recipe.define('P', plating)
                    .unlockedBy(getHasName(plating), has(plating))
                    .save(recipeOutput);
        }
    }

    private void buildNethirteArmorSetRecipe(ArmorersDreamItems.ArmorSet diamondSet, ArmorersDreamItems.ArmorSet netheriteSet, RecipeOutput recipeOutput) {
        for (int i = 0; i < netheriteSet.getAllArmorPieces().size(); i++) {
            SmithingTransformRecipeBuilder.smithing(
                    Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                    Ingredient.of(diamondSet.getAllArmorPieces().get(i).get()),
                    Ingredient.of(Items.NETHERITE_INGOT), RecipeCategory.COMBAT,
                    netheriteSet.getAllArmorPieces().get(i).get())
                    .unlocks(getHasName(
                            diamondSet.getAllArmorPieces().get(i).get()),
                            has(diamondSet.getAllArmorPieces().get(i).get()))
                    .save(recipeOutput, getItemName(netheriteSet.getAllArmorPieces().get(i).get())+"_smithing");
        }
    }

    private record SetPatterns(List<String> helmet, List<String> chestplate, List<String> leggings,
                               List<String> boots) {
    }
}
