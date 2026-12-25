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

public class CrucioSpell extends Spell {

    public CrucioSpell() {
        super("crucio", "Crucio", 40, 30, SpellType.DARK);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        if (powerMultiplier < 1.2f) {
            player.displayClientMessage(new StringTextComponent("§4You lack the hatred necessary..."), true);
            return false;
        }

        double range = 12.0;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.2);
        List<LivingEntity> targets = world.getEntitiesOfClass(LivingEntity.class, aabb, e -> e != player && e.isAlive());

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
            closest.hurt(DamageSource.MAGIC, 2.0f * powerMultiplier);
            closest.addEffect(new EffectInstance(Effects.WITHER, 60, 1));
            closest.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, 60, 2));
            closest.addEffect(new EffectInstance(Effects.CONFUSION, 80, 0));

            player.displayClientMessage(new StringTextComponent("§4Crucio!"), true);
            player.playSound(SoundEvents.GHAST_SCREAM, 0.6f, 0.7f);
            return true;
        }

        return false;
    }
}
