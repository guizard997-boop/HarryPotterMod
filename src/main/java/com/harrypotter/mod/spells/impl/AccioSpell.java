package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class AccioSpell extends Spell {

    public AccioSpell() {
        super("accio", "Accio", 20, 10, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 10.0 * powerMultiplier;
        AxisAlignedBB aabb = player.getBoundingBox().inflate(range);

        List<ItemEntity> items = world.getEntitiesOfClass(ItemEntity.class, aabb);

        int pulled = 0;
        for (ItemEntity item : items) {
            item.setPickUpDelay(0);
            item.playerTouch(player); // пытаемся подобрать
            // Или просто притягиваем
            item.setDeltaMovement(player.position().subtract(item.position()).normalize().scale(0.6));
            pulled++;
        }

        if (pulled > 0) {
            player.displayClientMessage(new StringTextComponent("§aAccio! (" + pulled + " items)"), true);
            player.playSound(SoundEvents.ENDERMAN_TELEPORT, 0.7f, 1.4f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Nothing to summon."), true);
        return false;
    }
}
