package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.items.equipment.ArmorersDreamArmor.CraftingPattern;
import com.akaikenshi.items.equipment.ArmorersDreamArmor.SmithingRecipe;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.mehvahdjukaar.moonlight.api.resources.RPUtils;
import net.mehvahdjukaar.moonlight.api.resources.ResType;
import net.mehvahdjukaar.moonlight.api.resources.SimpleTagBuilder;
import net.mehvahdjukaar.moonlight.api.resources.pack.DynamicServerResourceProvider;
import net.mehvahdjukaar.moonlight.api.resources.pack.PackGenerationStrategy;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceSink;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;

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
            buildTags(sink);
            buildRecipes(sink);
        });
    }

    private static void buildRecipes(ResourceSink sink) {
        for (ArmorersDreamArmor.ArmorSet set : ArmorersDreamArmor.ARMOR_SETS.values()) {
            for (Type type : List.of(Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS)) {
                ResourceLocation recipeId = set.getPiece(type).getId();
                switch (set.tier().armorRecipe().getRecipeType()) {
                    case CRAFT -> {
                        CraftingPattern pattern = set.style().pattern();
                        List<String> piecePattern = switch (type) {
                            case HELMET -> pattern.helmetRecipe();
                            case CHESTPLATE -> pattern.chestplateRecipe();
                            case LEGGINGS -> pattern.leggingsRecipe();
                            case BOOTS -> pattern.bootsRecipe();
                            default -> throw new IllegalArgumentException("No pattern exists for " + type);
                        };

                        JsonObject recipeJson = buildCraftingRecipe(
                                piecePattern,
                                pattern.getTieredIngredients(set.tier()),
                                set.getPiece(type));
                        sink.addJson(recipeId, recipeJson, ResType.RECIPES);
                    }
                    case SMITH -> {
                        SmithingRecipe recipe = (SmithingRecipe) set.tier().armorRecipe();
                        String baseSetId = recipe.baseTier().id() + "_" + set.style().id();
                        var baseSet = ArmorersDreamArmor.ARMOR_SETS.get(baseSetId);
                        if (baseSet == null) {
                            throw new IllegalStateException("Missing base armor set for smithing recipe: " + baseSetId);
                        }
                        JsonObject recipeJson = buildSmithingRecipe(
                                recipe.Template(),
                                () -> Ingredient.of(baseSet.getPiece(type).get()),
                                recipe.additionalIngredient(), set.getPiece(type));

                        sink.addJson(recipeId, recipeJson, ResType.RECIPES);
                    }
                }
                JsonElement unlockAdvancement = buildRecipeUnlockAdvancement(recipeId, set.tier().repairIngredient());
                sink.addJson(recipeId.withPrefix("recipes/combat/"), unlockAdvancement, ResType.ADVANCEMENTS);
            }
        }
    }

    private static void buildTags(ResourceSink sink) {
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
        }
        sink.addTag(head, Registries.ITEM);
        sink.addTag(chest, Registries.ITEM);
        sink.addTag(legs, Registries.ITEM);
        sink.addTag(feet, Registries.ITEM);
        sink.addTag(trimmable, Registries.ITEM);
        sink.addTag(dyeable, Registries.ITEM);
    }

    public static JsonObject buildCraftingRecipe(
            List<String> recipe,
            Map<Character, Supplier<Ingredient>> ingredients,
            Supplier<Item> resultingItem
    ) {
        JsonObject json = new JsonObject();
        json.addProperty("type", "minecraft:crafting_shaped");
        json.addProperty("category", "equipment");

        String resultId = BuiltInRegistries.ITEM.getKey(resultingItem.get()).toString();
        JsonArray patternJson = new JsonArray();
        recipe.forEach(patternJson::add);
        JsonObject key = new JsonObject();
        recipe.stream()
                .flatMapToInt(String::chars)
                .filter(c -> c != ' ')
                .distinct()
                .mapToObj(c -> (char) c).forEach(k -> {
                    Supplier<Ingredient> ingredient = ingredients.get(k);
                    key.add(k.toString(), encodeIngredient(ingredient));
                });

        JsonObject result = new JsonObject();
        result.addProperty("id", resultId);
        result.addProperty("count", 1);
        json.add("pattern", patternJson);
        json.add("key", key);
        json.add("result", result);
        return json;
    }

    public static JsonObject buildSmithingRecipe(
            Supplier<Ingredient> templateItem, Supplier<Ingredient> baseItem,
            Supplier<Ingredient> additionItem, Supplier<Item> resultingItem) {
        JsonObject json = new JsonObject();

        json.addProperty("type", "minecraft:smithing_transform");
        json.add("template", encodeIngredient(templateItem));
        json.add("base", encodeIngredient(baseItem));
        json.add("addition", encodeIngredient(additionItem));
        JsonObject result = new JsonObject();
        String resultingItemId = BuiltInRegistries.ITEM.getKey(resultingItem.get()).toString();
        result.addProperty("id", resultingItemId);
        result.addProperty("count", 1);
        json.add("result", result);
        return json;
    }

    private static JsonElement encodeIngredient(Supplier<Ingredient> ingredient) {
        if (ingredient == null) throw new IllegalArgumentException("ingredient supplier is null");
        if (ingredient.get() == null) throw new IllegalArgumentException("ingredient is null");
        return Ingredient.CODEC_NONEMPTY
                .encodeStart(JsonOps.INSTANCE, ingredient.get())
                .getOrThrow();
    }


    private static JsonElement buildRecipeUnlockAdvancement(
            ResourceLocation recipeId,
            Supplier<Ingredient> unlockIngredient
    ) {
        if (unlockIngredient == null) throw new IllegalArgumentException("unlock ingredient supplier is null");
        Ingredient ingredient = unlockIngredient.get();
        if (ingredient == null || ingredient.isEmpty()) {
            throw new IllegalArgumentException("unlock ingredient is null or empty for " + recipeId);
        }

        ResourceLocation advancementId = recipeId.withPrefix("recipes/combat/");
        Advancement.Builder builder = Advancement.Builder.recipeAdvancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
                .rewards(AdvancementRewards.Builder.recipe(recipeId))
                .requirements(AdvancementRequirements.Strategy.OR);

        addUnlockCriteria(builder, ingredient);

        Advancement built = builder.build(advancementId).value();
        Advancement advancement = new Advancement(
                Optional.of(RecipeBuilder.ROOT_RECIPE_ADVANCEMENT),
                built.display(),
                built.rewards(),
                built.criteria(),
                built.requirements(),
                built.sendsTelemetryEvent()
        );
        return Advancement.CODEC
                .encodeStart(RPUtils.staticRegistryOps(), advancement)
                .getOrThrow();
    }

    private static void addUnlockCriteria(Advancement.Builder builder, Ingredient unlockIngredient) {
        JsonElement encoded = Ingredient.CODEC_NONEMPTY
                .encodeStart(JsonOps.INSTANCE, unlockIngredient)
                .getOrThrow();
        List<ItemLike> items = new ArrayList<>();
        List<TagKey<Item>> tags = new ArrayList<>();
        collectIngredientEntries(encoded, items, tags);

        if (!items.isEmpty()) {
            builder.addCriterion(
                    "has_repair_item",
                    InventoryChangeTrigger.TriggerInstance.hasItems(items.toArray(ItemLike[]::new)));
        }
        for (int i = 0; i < tags.size(); i++) {
            builder.addCriterion(
                    "has_repair_tag_" + i,
                    InventoryChangeTrigger.TriggerInstance.hasItems(
                            ItemPredicate.Builder.item().of(tags.get(i))));
        }
        if (items.isEmpty() && tags.isEmpty()) {
            ItemLike[] resolvedItems = Arrays.stream(unlockIngredient.getItems())
                    .map(ItemStack::getItem)
                    .distinct()
                    .toArray(ItemLike[]::new);
            if (resolvedItems.length == 0) {
                throw new IllegalArgumentException("Unlock ingredient has no items or tags");
            }
            builder.addCriterion(
                    "has_repair_item",
                    InventoryChangeTrigger.TriggerInstance.hasItems(resolvedItems));
        }
    }

    private static void collectIngredientEntries(JsonElement element, List<ItemLike> items, List<TagKey<Item>> tags) {
        if (element.isJsonArray()) {
            for (JsonElement child : element.getAsJsonArray()) {
                collectIngredientEntries(child, items, tags);
            }
        } else if (element.isJsonObject()) {
            JsonObject obj = element.getAsJsonObject();
            if (obj.has("item")) {
                ResourceLocation itemId = ResourceLocation.parse(obj.get("item").getAsString());
                BuiltInRegistries.ITEM.getOptional(itemId).ifPresent(items::add);
            } else if (obj.has("tag")) {
                ResourceLocation tagId = ResourceLocation.parse(obj.get("tag").getAsString());
                tags.add(TagKey.create(Registries.ITEM, tagId));
            }
        }
    }
}
