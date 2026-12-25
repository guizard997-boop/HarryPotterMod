package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class ImperioSpell extends Spell {

    public ImperioSpell() {
        super("imperio", "Imperio", 80, 40, SpellType.DARK);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        if (powerMultiplier < 1.25f) {
            player.displayClientMessage(new StringTextComponent("§4Your will is not strong enough..."), true);
            return false;
        }

        double range = 8.0;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.0);
        List<MobEntity> targets = world.getEntitiesOfClass(MobEntity.class, aabb, e -> e.isAlive());

        MobEntity closest = null;
        double closestDist = Double.MAX_VALUE;

        for (MobEntity target : targets) {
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
            // Упрощённый контроль: делаем моба временным союзником (убираем агро на игрока)
            closest.setTarget(null);
            closest.setLastHurtByMob(null);
            // В будущем можно добавить полноценный mind control

            player.displayClientMessage(new StringTextComponent("§5Imperio!"), true);
            player.playSound(SoundEvents.ILLUSIONER_PREPARE_MIRROR, 1.0f, 0.8f);
            return true;
        }

        return false;
    }
}
