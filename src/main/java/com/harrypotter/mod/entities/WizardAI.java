package com.harrypotter.mod.entities;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.ai.goal.Goal;
import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.entity.ai.goal.NearestAttackableTargetGoal;
import net.minecraft.entity.monster.IMob;
import net.minecraft.inventory.EquipmentSlotType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particles.IParticleData;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.Hand;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;

import java.util.EnumSet;

public class WizardAI {

    public static void setup(MobEntity mob, GoalSelector goals, GoalSelector targets, Item wand, boolean dark) {
        mob.setItemSlot(EquipmentSlotType.MAINHAND, new ItemStack(wand));
        mob.setDropChance(EquipmentSlotType.MAINHAND, 0.0F);
        goals.addGoal(1, new CastGoal(mob, dark));
        if (!dark) {
            targets.addGoal(3, new NearestAttackableTargetGoal<>(mob, MobEntity.class, 10, true, false,
                    e -> e instanceof IMob));
        }
    }

    private static class CastGoal extends Goal {
        private final MobEntity mob;
        private final boolean dark;
        private int cooldown = 20;

        CastGoal(MobEntity mob, boolean dark) {
            this.mob = mob;
            this.dark = dark;
            setFlags(EnumSet.of(Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity target = mob.getTarget();
            return target != null && target.isAlive();
        }

        @Override
        public void tick() {
            LivingEntity target = mob.getTarget();
            if (target == null) return;
            mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
            if (--cooldown > 0 || mob.distanceToSqr(target) > 256.0D || !mob.canSee(target)) return;
            cooldown = 40 + mob.getRandom().nextInt(20);
            cast(target);
        }

        private void cast(LivingEntity target) {
            int spell = mob.getRandom().nextInt(3);
            DamageSource magic = DamageSource.indirectMagic(mob, mob);
            IParticleData particle;
            if (spell == 0) {
                particle = ParticleTypes.CRIT;
                target.hurt(magic, 4.0F);
                target.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, 60, 2));
            } else if (spell == 1) {
                particle = ParticleTypes.FLAME;
                target.hurt(magic, 3.0F);
                target.setSecondsOnFire(4);
            } else if (dark) {
                particle = ParticleTypes.SMOKE;
                target.hurt(magic, 5.0F);
                target.addEffect(new EffectInstance(Effects.WITHER, 60, 0));
            } else {
                particle = ParticleTypes.END_ROD;
                target.hurt(magic, 2.0F);
                Vector3d push = target.position().subtract(mob.position()).normalize().scale(1.2D);
                target.push(push.x, 0.4D, push.z);
                target.hurtMarked = true;
            }

            mob.swing(Hand.MAIN_HAND);
            mob.playSound(SoundEvents.EVOKER_CAST_SPELL, 1.0F, 1.2F);
            ServerWorld world = (ServerWorld) mob.level;
            Vector3d from = mob.getEyePosition(1.0F);
            Vector3d step = target.getEyePosition(1.0F).subtract(from).scale(1.0D / 20.0D);
            for (int i = 1; i <= 20; i++) {
                Vector3d p = from.add(step.scale(i));
                world.sendParticles(particle, p.x, p.y, p.z, 2, 0.03D, 0.03D, 0.03D, 0.0D);
            }
        }
    }
}
