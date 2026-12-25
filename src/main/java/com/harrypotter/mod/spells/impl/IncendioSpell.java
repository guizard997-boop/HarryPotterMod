package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class IncendioSpell extends Spell {

    public IncendioSpell() {
        super("incendio", "Инсендио", 20, 10, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        Vector3d start = player.getEyePosition(1.0f);
        Vector3d end = start.add(player.getLookAngle().scale(8.0 * powerMultiplier));

        RayTraceResult result = world.clip(new RayTraceContext(start, end,
                RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, player));

        if (result.getType() == RayTraceResult.Type.BLOCK) {
            BlockPos pos = ((BlockRayTraceResult) result).getBlockPos().relative(((BlockRayTraceResult) result).getDirection());

            if (world.isEmptyBlock(pos)) {
                world.setBlock(pos, Blocks.FIRE.defaultBlockState(), 3);
                player.displayClientMessage(new StringTextComponent("§6Инсендио!"), true);
                player.playSound(SoundEvents.FIRECHARGE_USE, 1.0f, 1.0f);
                return true;
            }
        }

        // Можно добавить поджигание сущностей позже
        player.displayClientMessage(new StringTextComponent("§7Нет подходящей цели."), true);
        return false;
    }
}
