package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class ProtegoSpell extends Spell {

    public ProtegoSpell() {
        super("protego", "Protego", 40, 20, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        int duration = (int) (100 * powerMultiplier); // 5 секунд
        player.addEffect(new EffectInstance(Effects.DAMAGE_RESISTANCE, duration, 2, false, true));
        player.addEffect(new EffectInstance(Effects.ABSORPTION, duration, 1, false, true));

        player.displayClientMessage(new StringTextComponent("§bProtego!"), true);
        player.playSound(SoundEvents.SHIELD_BLOCK, 1.0f, 1.0f);
        return true;
    }
}
