package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class ExpelliarmusSpell extends Spell {

    public ExpelliarmusSpell() {
        super("expelliarmus", "Экспеллиармус", 30, 15, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 8.0 * powerMultiplier;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);
        Vector3d end = start.add(look.scale(range));

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.5);

        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, aabb,
                e -> e != player && e.isAlive() && e.distanceToSqr(player) < range * range);

        LivingEntity closest = null;
        double closestDist = Double.MAX_VALUE;

        for (LivingEntity target : targets) {
            double dist = target.distanceToSqr(player);
            if (dist < closestDist) {
                // Простая проверка, что цель примерно в направлении взгляда
                Vector3d toTarget = target.position().add(0, target.getBbHeight() / 2, 0).subtract(start).normalize();
                if (look.dot(toTarget) > 0.7) {
                    closest = target;
                    closestDist = dist;
                }
            }
        }

        if (closest != null) {
            // Выбиваем предмет из руки
            ItemStack mainHand = closest.getMainHandItem();
            if (!mainHand.isEmpty()) {
                closest.spawnAtLocation(mainHand.copy());
                closest.setItemInHand(net.minecraft.util.Hand.MAIN_HAND, ItemStack.EMPTY);
            }

            // Небольшой отброс
            Vector3d knockback = look.scale(0.8 * powerMultiplier);
            closest.setDeltaMovement(closest.getDeltaMovement().add(knockback));
            closest.hurtMarked = true;

            player.displayClientMessage(new StringTextComponent("§bЭкспеллиармус!"), true);
            player.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.0f, 1.3f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Цель не найдена."), true);
        return false;
    }
}
