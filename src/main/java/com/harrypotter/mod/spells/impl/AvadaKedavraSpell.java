package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class AvadaKedavraSpell extends Spell {

    public AvadaKedavraSpell() {
        super("avada_kedavra", "Авада Кедавра", 100, 50, SpellType.DARK);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        // Только на палочках с высоким множителем (Voldemort / Elder) будет реально сильным
        if (powerMultiplier < 1.3f) {
            player.displayClientMessage(new StringTextComponent("§4Палочка противится Тёмным искусствам..."), true);
            return false;
        }

        double range = 20.0 * powerMultiplier;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.5);

        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, aabb,
                e -> e != player && e.isAlive());

        LivingEntity closest = null;
        double closestDist = Double.MAX_VALUE;

        for (LivingEntity target : targets) {
            double dist = target.distanceToSqr(player);
            if (dist < range * range && dist < closestDist) {
                Vector3d toTarget = target.position().add(0, target.getBbHeight() / 2, 0).subtract(start).normalize();
                if (look.dot(toTarget) > 0.8) {
                    closest = target;
                    closestDist = dist;
                }
            }
        }

        if (closest != null) {
            // Мгновенная смерть (в креативе не убивает игроков обычно, но мобов да)
            closest.hurt(DamageSource.MAGIC, Float.MAX_VALUE);
            // Дополнительно на всякий случай
            if (closest.getHealth() > 0) {
                closest.setHealth(0);
            }

            player.displayClientMessage(new StringTextComponent("§2§lАвада Кедавра!"), true);
            player.playSound(SoundEvents.WITHER_SPAWN, 0.8f, 0.5f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Цель не найдена."), true);
        return false;
    }
}
