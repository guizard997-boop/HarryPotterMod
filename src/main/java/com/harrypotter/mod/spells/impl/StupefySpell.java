package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class StupefySpell extends Spell {

    public StupefySpell() {
        super("stupefy", "Остолбеней", 25, 12, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 12.0 * powerMultiplier;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.2);

        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, aabb,
                e -> e != player && e.isAlive());

        LivingEntity closest = null;
        double closestDist = Double.MAX_VALUE;

        for (LivingEntity target : targets) {
            double dist = target.distanceToSqr(player);
            if (dist < range * range && dist < closestDist) {
                Vector3d toTarget = target.position().add(0, target.getBbHeight() / 2, 0).subtract(start).normalize();
                if (look.dot(toTarget) > 0.75) {
                    closest = target;
                    closestDist = dist;
                }
            }
        }

        if (closest != null) {
            float damage = 4.0f * powerMultiplier;
            closest.hurt(DamageSource.indirectMagic(player, player), damage);

            // Оглушение
            int duration = (int) (60 * powerMultiplier); // 3 секунды
            closest.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, duration, 3));
            closest.addEffect(new EffectInstance(Effects.BLINDNESS, duration / 2, 0));
            closest.addEffect(new EffectInstance(Effects.CONFUSION, duration, 0));

            player.displayClientMessage(new StringTextComponent("§cОстолбеней!"), true);
            player.playSound(SoundEvents.PLAYER_ATTACK_CRIT, 1.0f, 0.8f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Цель не найдена."), true);
        return false;
    }
}
