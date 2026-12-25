package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class ExpectoPatronumSpell extends Spell {

    public ExpectoPatronumSpell() {
        super("expecto_patronum", "Экспекто Патронум", 120, 40, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        // Сильный бафф + защита от "дементоров" (пока просто сильные положительные эффекты)
        int duration = (int) (200 * powerMultiplier);

        player.addEffect(new EffectInstance(Effects.DAMAGE_RESISTANCE, duration, 1));
        player.addEffect(new EffectInstance(Effects.REGENERATION, duration / 2, 1));
        player.addEffect(new EffectInstance(Effects.NIGHT_VISION, duration, 0));
        player.addEffect(new EffectInstance(Effects.GLOWING, 40, 0)); // визуальный эффект патронуса

        player.displayClientMessage(new StringTextComponent("§b§lЭкспекто Патронум!"), true);
        player.playSound(SoundEvents.BEACON_ACTIVATE, 1.0f, 1.5f);
        return true;
    }
}
