package com.harrypotter.mod.spells.impl;

import com.harrypotter.mod.spells.Spell;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;

import java.util.List;

public class WingardiumLeviosaSpell extends Spell {

    public WingardiumLeviosaSpell() {
        super("wingardium_leviosa", "Wingardium Leviosa", 25, 12, SpellType.CHARM);
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier) {
        double range = 6.0 * powerMultiplier;
        Vector3d look = player.getLookAngle();
        Vector3d start = player.getEyePosition(1.0f);

        AxisAlignedBB aabb = player.getBoundingBox().expandTowards(look.scale(range)).inflate(1.5);

        // Поднимаем предметы
        List<ItemEntity> items = world.getEntitiesOfClass(ItemEntity.class, aabb);
        for (ItemEntity item : items) {
            item.setDeltaMovement(0, 0.4 * powerMultiplier, 0);
            item.hasImpulse = true;
            // Через пару секунд гравитация вернётся сама (можно улучшить позже)
        }

        // Поднимаем мобов немного
        List<LivingEntity> entities = world.getEntitiesOfClass(LivingEntity.class, aabb, e -> e != player);
        for (LivingEntity entity : entities) {
            entity.setDeltaMovement(entity.getDeltaMovement().x, 0.5 * powerMultiplier, entity.getDeltaMovement().z);
            entity.hurtMarked = true;
        }

        if (!items.isEmpty() || !entities.isEmpty()) {
            player.displayClientMessage(new StringTextComponent("§aWingardium Leviosa!"), true);
            player.playSound(SoundEvents.ENDER_DRAGON_FLAP, 0.5f, 1.8f);
            return true;
        }

        player.displayClientMessage(new StringTextComponent("§7Nothing to levitate."), true);
        return false;
    }
}
