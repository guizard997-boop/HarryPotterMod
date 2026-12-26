package com.harrypotter.mod.items;

import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.IArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;

public class RobeMaterial implements IArmorMaterial {
    private final String set;

    public RobeMaterial(String set) {
        this.set = set;
    }

    @Override
    public int getDurabilityForSlot(EquipmentSlotType slot) {
        return 300;
    }

    @Override
    public int getDefenseForSlot(EquipmentSlotType slot) {
        return slot == EquipmentSlotType.CHEST ? 6 : slot == EquipmentSlotType.LEGS ? 5 : 2;
    }

    @Override
    public int getEnchantmentValue() {
        return 20;
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ARMOR_EQUIP_LEATHER;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.of(Items.LEATHER);
    }

    @Override
    public String getName() {
        return "harrypotter:" + set;
    }

    @Override
    public float getToughness() {
        return 0.0F;
    }

    @Override
    public float getKnockbackResistance() {
        return 0.0F;
    }
}
