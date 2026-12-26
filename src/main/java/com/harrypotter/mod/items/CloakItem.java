package com.harrypotter.mod.items;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.world.World;

public class CloakItem extends ArmorItem {
    public CloakItem(Properties properties) {
        super(new RobeMaterial("cloak"), EquipmentSlotType.CHEST, properties);
    }

    @Override
    public void onArmorTick(ItemStack stack, World world, PlayerEntity player) {
        if (!world.isClientSide) {
            player.addEffect(new EffectInstance(Effects.INVISIBILITY, 10, 0, false, false));
        }
    }
}
