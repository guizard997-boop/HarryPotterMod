package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

public class AlohomoraSpell extends Spell {

    public AlohomoraSpell() {
        super("alohomora", "Alohomora", 15, 5, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        Vector3d start = player.getEyePosition(1.0f);
        Vector3d end = start.add(player.getLookAngle().scale(5.0));

        RayTraceResult result = world.clip(new RayTraceContext(start, end,
                RayTraceContext.BlockMode.OUTLINE, RayTraceContext.FluidMode.NONE, player));

        if (result.getType() == RayTraceResult.Type.BLOCK) {
            BlockPos pos = ((BlockRayTraceResult) result).getBlockPos();
            BlockState state = world.getBlockState(pos);

            if (state.getBlock() instanceof DoorBlock) {
                if (state.hasProperty(BlockStateProperties.OPEN)) {
                    boolean open = state.getValue(BlockStateProperties.OPEN);
                    world.setBlock(pos, state.setValue(BlockStateProperties.OPEN, !open), 3);
                    player.displayClientMessage(new StringTextComponent("§eAlohomora!"), true);
                    player.playSound(SoundEvents.IRON_DOOR_OPEN, 1.0f, 1.2f);
                    return true;
                }
            }

            // Можно добавить сундуки и т.д. позже
        }

        player.displayClientMessage(new StringTextComponent("§7Nothing to unlock."), true);
        return false;
    }
}
