package com.akaikenshi.items.equipment;

import com.akaikenshi.ArmorersDreamMod;
import com.google.common.base.Suppliers;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Supplier;

public class ArmorersDreamArmorItem extends ArmorItem {
    private final Supplier<ItemAttributeModifiers> combinedModifiers;
    private final List<ArmorersDreamArmor.Effect> effects;

    public ArmorersDreamArmorItem(
            Holder<ArmorMaterial> material,
            Type type,
            Properties properties,
            ArmorersDreamArmor.PieceStat pieceStats) {
        super(material, type, properties);

        effects = pieceStats.effects();

        var attributes = List.copyOf(pieceStats.extraStats());
        this.combinedModifiers = Suppliers.memoize(() -> {
            ItemAttributeModifiers modifiers = super.getDefaultAttributeModifiers();
            EquipmentSlotGroup slotGroup = EquipmentSlotGroup.bySlot(this.getEquipmentSlot());
            String slotName = this.getEquipmentSlot().getName();

            for (var attribute : attributes) {
                ResourceLocation modifierId = ResourceLocation.fromNamespaceAndPath(
                        ArmorersDreamMod.MOD_ID,
                        "armor." + slotName + "." + attribute.id().getNamespace() + "." + attribute.id().getPath()
                );

                modifiers = modifiers.withModifierAdded(
                        attribute.loadAttributeFromId().orElseThrow(() -> new IllegalArgumentException("Iligal Attribute: "+ attribute.id())),
                        new AttributeModifier(modifierId, attribute.value(), attribute.operation()),
                        slotGroup);
            }
            return modifiers;
        });
    }

    @Override
    public @NotNull ItemAttributeModifiers getDefaultAttributeModifiers() {
        return this.combinedModifiers.get();
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        super.inventoryTick(stack, level, entity, slotId, isSelected);
        if (entity.tickCount % 20 != 0) return;
        if (level.isClientSide || effects.isEmpty() || !(entity instanceof LivingEntity living))
            return;
        if (living.getItemBySlot(this.getEquipmentSlot()) != stack)
            return;
        for (var effect: effects){
            MobEffectInstance existing = living.getEffect(effect.effect());
            if(shouldApplyEffect(existing, effect))
                living.addEffect(effect.getInstance());
        }
    }

    private static boolean shouldApplyEffect(MobEffectInstance existing, ArmorersDreamArmor.Effect desired){
        if (existing == null || existing.getAmplifier() < desired.amplifier()) return true;
        if (existing.getAmplifier() > desired.amplifier()) return false;
        if (desired.duration() == -1) return  !existing.isInfiniteDuration();
        if (existing.isInfiniteDuration()) return false;

        int refreshThreshold = desired.duration() > 240 ? 220 : Math.max(1, desired.duration()/2);
        return existing.getDuration() <= refreshThreshold;
    }
}
