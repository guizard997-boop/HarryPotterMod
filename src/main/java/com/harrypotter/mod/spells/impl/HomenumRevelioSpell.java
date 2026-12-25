package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class HomenumRevelioSpell extends Spell {
    public HomenumRevelioSpell() {
        super("homenum_revelio", "Гоменум Ревелио", 40, 15, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 20.0 * powerMultiplier;
        AxisAlignedBB aabb = player.getBoundingBox().inflate(range);
        List<LivingEntity> entities = world.getEntitiesOfClass(LivingEntity.class, aabb, e -> e != player);

        int count = 0;
        for (LivingEntity e : entities) {
            e.addEffect(new EffectInstance(Effects.GLOWING, 200, 0));
            count++;
        }

        player.displayClientMessage(new StringTextComponent("§eГоменум Ревелио! Найдено: " + count), true);
        player.playSound(SoundEvents.ENCHANTMENT_TABLE_USE, 1.0f, 0.7f);
        return true;
    }
}
