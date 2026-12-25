package com.harrypotter.mod.items;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.UseAction;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.World;

public class BroomItem extends Item {
    private final double speed;

    public BroomItem(Properties properties, double speed) {
        super(properties);
        this.speed = speed;
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        player.startUsingItem(hand);
        return ActionResult.consume(player.getItemInHand(hand));
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 72000;
    }

    @Override
    public UseAction getUseAnimation(ItemStack stack) {
        return UseAction.NONE;
    }

    @Override
    public void onUseTick(World world, LivingEntity user, ItemStack stack, int remaining) {
        Vector3d motion = user.isShiftKeyDown() ? Vector3d.ZERO : user.getLookAngle().scale(speed);
        user.setDeltaMovement(motion);
        user.fallDistance = 0.0F;
        if (!world.isClientSide) {
            user.addEffect(new EffectInstance(Effects.SLOW_FALLING, 100, 0, false, false));
        } else {
            world.addParticle(ParticleTypes.CLOUD, user.getX(), user.getY() + 0.3D, user.getZ(), 0.0D, 0.0D, 0.0D);
        }
    }
}
