package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceContext;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;

public class BombardaSpell extends Spell {

    public BombardaSpell() {
        super("bombarda", "Bombarda", 50, 25, SpellType.CURSE);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        Vector3d start = player.getEyePosition(1.0f);
        Vector3d end = start.add(player.getLookAngle().scale(15.0));

        RayTraceResult result = world.clip(new RayTraceContext(start, end,
                RayTraceContext.BlockMode.COLLIDER, RayTraceContext.FluidMode.NONE, player));

        Vector3d hitPos;
        if (result.getType() == RayTraceResult.Type.BLOCK) {
            hitPos = result.getLocation();
        } else {
            hitPos = end;
        }

        float power = 2.0f * powerMultiplier;
        world.explode(player, hitPos.x, hitPos.y, hitPos.z, power, Explosion.Mode.BREAK);

        player.displayClientMessage(new StringTextComponent("§cBombarda!"), true);
        player.playSound(SoundEvents.GENERIC_EXPLODE, 1.0f, 1.0f);
        return true;
    }
}
