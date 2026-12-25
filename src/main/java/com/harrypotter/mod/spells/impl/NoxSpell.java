package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Effects;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class NoxSpell extends Spell {

    public NoxSpell() {
        super("nox", "Нокс", 5, 0, SpellType.UTILITY);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        player.removeEffect(Effects.NIGHT_VISION);
        player.displayClientMessage(new StringTextComponent("§7Нокс."), true);
        player.playSound(SoundEvents.FIRE_EXTINGUISH, 0.7f, 1.2f);
        return true;
    }
}
