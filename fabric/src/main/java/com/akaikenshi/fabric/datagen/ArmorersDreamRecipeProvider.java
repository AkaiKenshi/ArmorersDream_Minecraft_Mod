package com.akaikenshi.fabric.datagen;

import com.akaikenshi.items.ArmorersDreamItems;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.items.equipment.ArmorersDreamArmor.Tier;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class ArmorersDreamRecipeProvider extends FabricRecipeProvider {
    public ArmorersDreamRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput recipeOutput) {
        var basicPlate = "II";
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.IRON_ARMOR_PLATING.get(), 1)
                .pattern(basicPlate)
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), 1)
                .pattern(basicPlate)
                .define('I', Items.GOLD_INGOT)
                .unlockedBy(getHasName(Items.GOLD_INGOT), has(Items.GOLD_INGOT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ArmorersDreamItems.CUT_DIAMOND.get(), 1)
                .pattern(basicPlate)
                .define('I', Items.DIAMOND)
                .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                .save(recipeOutput);

        SetPatterns knightRecipePatterns = new SetPatterns(
                List.of("PXP", "X X"),
                List.of("P P", "XPX", "WWW"),
                List.of("PXP", "P P", "W W"),
                List.of("P P", "X X")
        );
        var knightExtraIngredients = Map.of('W', Ingredient.of(ItemTags.WOOL));
        buildArmorTierRecipe(ArmorersDreamArmor.KNIGHT_ARMOR, knightRecipePatterns, knightExtraIngredients, recipeOutput);

        SetPatterns archerRecipePatterns = new SetPatterns(
                List.of("XPX", "X X"),
                List.of("X X", "PXP", "WWW"),
                List.of("XXX", "P P", "W W"),
                List.of("X X", "P P")
        );
        var archerExtraIngredients = Map.of('W', Ingredient.of(ItemTags.WOOL));
        buildArmorTierRecipe(ArmorersDreamArmor.ARCHER_ARMOR, archerRecipePatterns, archerExtraIngredients, recipeOutput);

        SetPatterns paladinRecipePatterns = new SetPatterns(
                List.of("PXP", "P P"),
                List.of("P P", "PXP", "WWW"),
                List.of("PXP", "P P", "W W"),
                List.of("P P", "P P")
        );
        var paladinExtraIngredients = Map.of('W', Ingredient.of(ItemTags.WOOL));
        buildArmorTierRecipe(ArmorersDreamArmor.PALADIN_ARMOR, paladinRecipePatterns, paladinExtraIngredients, recipeOutput);

    }

    private void buildArmorTierRecipe(
            ArmorersDreamArmor.TieredArmorSet tieredArmorSet,
            SetPatterns recipes,
            Map<Character, Ingredient> extraIngredients,
            RecipeOutput recipeOutput) {
        for (Tier tier : List.of(Tier.IRON, Tier.GOLDEN, Tier.DIAMOND)) {
            Map<Character, Ingredient> ingredients = new HashMap<>(extraIngredients);
            ingredients.put('X', Ingredient.of(tier.mainIngredient.get()));
            ingredients.put('P', Ingredient.of(tier.secondaryIngredient.get()));
            buildArmorSetRecipe(tieredArmorSet.getTierSet(tier), recipes, ingredients, recipeOutput);
        }
        buildNetheriteArmorSetRecipe(tieredArmorSet.getTierSet(Tier.DIAMOND), tieredArmorSet.getTierSet(Tier.NETHERITE), recipeOutput);
    }

    private void buildArmorSetRecipe(ArmorersDreamArmor.ArmorSet armorSet, SetPatterns recipes, Map<Character, Ingredient> ingredients, RecipeOutput recipeOutput) {
        for (Type type : List.of(Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS)) {
            List<String> currentRecipe = switch (type) {
                case HELMET -> recipes.helmet;
                case CHESTPLATE -> recipes.chestplate;
                case LEGGINGS -> recipes.leggings;
                case BOOTS -> recipes.boots;
                default -> throw new IllegalArgumentException("Unsupported Slot");
            };
            var recipe = ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, armorSet.getPiece(type).get(), 1);
            for (var recipeLine : currentRecipe) {
                recipe.pattern(recipeLine);
            }
            for (Character character : ingredients.keySet()) {
                if (currentRecipe.stream().anyMatch(line -> line.indexOf(character) >= 0)) {
                    recipe.define(character, ingredients.get(character));
                }
            }

            ItemLike secondary = armorSet.tier().secondaryIngredient.get();
            recipe.unlockedBy(getHasName(secondary), has(secondary))
                    .save(recipeOutput);
        }
    }

    private void buildNetheriteArmorSetRecipe(ArmorersDreamArmor.ArmorSet diamondSet, ArmorersDreamArmor.ArmorSet netheriteSet, RecipeOutput recipeOutput) {
        for (Type type : List.of(Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS)) {
            var diamondPiece = diamondSet.getPiece(type).get();
            var netheritePiece = netheriteSet.getPiece(type).get();
            SmithingTransformRecipeBuilder.smithing(
                            Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                            Ingredient.of(diamondPiece),
                            Ingredient.of(Items.NETHERITE_INGOT), RecipeCategory.COMBAT,
                            netheritePiece)
                    .unlocks(getHasName(diamondPiece), has(diamondPiece))
                    .save(recipeOutput, getItemName(netheritePiece) + "_smithing");
        }
    }

    private record SetPatterns(List<String> helmet, List<String> chestplate,
                               List<String> leggings, List<String> boots) {
    }
}
