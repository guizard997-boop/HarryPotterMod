package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class ReparoSpell extends Spell {

    public ReparoSpell() {
        super("reparo", "Reparo", 30, 15, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        // Чиним предмет в левой руке или броню
        boolean repaired = false;

        for (ItemStack stack : player.inventory.items) {
            if (stack.isDamageableItem() && stack.isDamaged()) {
                int repairAmount = (int) (stack.getMaxDamage() * 0.3f * powerMultiplier);
                stack.setDamageValue(Math.max(0, stack.getDamageValue() - repairAmount));
                repaired = true;
                break; // чиним один предмет за раз
            }
        }

        // Также проверяем броню
        if (!repaired) {
            for (ItemStack armor : player.inventory.armor) {
                if (armor.isDamageableItem() && armor.isDamaged()) {
                    int repairAmount = (int) (armor.getMaxDamage() * 0.25f * powerMultiplier);
                    armor.setDamageValue(Math.max(0, armor.getDamageValue() - repairAmount));
                    repaired = true;
                    break;
                }
            }
        }

        if (repaired) {
            player.displayClientMessage(new StringTextComponent("§aReparo!"), true);
            player.playSound(SoundEvents.ANVIL_USE, 0.8f, 1.5f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Nothing to repair."), true);
        return false;
    }
}
