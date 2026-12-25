package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class FiniteIncantatemSpell extends Spell {
    public FiniteIncantatemSpell() {
        super("finite_incantatem", "Фините Инкантатем", 25, 10, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        // Снимаем все эффекты с себя и ближайших существ
        player.removeAllEffects();

        AxisAlignedBB aabb = player.getBoundingBox().inflate(6.0 * powerMultiplier);
        List<LivingEntity> entities = world.getEntitiesOfClass(LivingEntity.class, aabb);
        for (LivingEntity e : entities) {
            e.removeAllEffects();
        }

        player.displayClientMessage(new StringTextComponent("§fФините Инкантатем!"), true);
        player.playSound(SoundEvents.BEACON_DEACTIVATE, 0.8f, 1.2f);
        return true;
    }
}
