package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class LumosSpell extends Spell {

    public LumosSpell() {
        super("lumos", "Люмос", 10, 5, SpellType.UTILITY);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        // Даём эффект ночного зрения на время (имитация света от палочки)
        int duration = (int) (200 * powerMultiplier); // 10 секунд * множитель
        player.addEffect(new EffectInstance(Effects.NIGHT_VISION, duration, 0, false, false));

        player.displayClientMessage(new StringTextComponent("§eЛюмос!"), true);
        player.playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1.0f, 1.5f);

        return true;
    }
}
