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

public class DiffindoSpell extends Spell {
    public DiffindoSpell() {
        super("diffindo", "Диффиндо", 20, 10, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 8.0 * powerMultiplier;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);
        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.0);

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
            closest.hurt(DamageSource.indirectMagic(player, player), 5.0f * powerMultiplier);
            player.displayClientMessage(new StringTextComponent("§cДиффиндо!"), true);
            player.playSound(SoundEvents.PLAYER_ATTACK_STRONG, 1.0f, 1.4f);
            return true;
        }
        return false;
    }
}
