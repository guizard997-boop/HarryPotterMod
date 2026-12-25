package com.harrypotter.mod.spells;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundEvents;
import net.minecraft.world.World;

public abstract class Spell {

    private final String id;
    private final String displayName;
    private final int cooldown;          // в тиках (20 тиков = 1 секунда)
    private final int manaCost;          // пока просто заглушка
    private final SpellType type;

    public Spell(String id, String displayName, int cooldown, int manaCost, SpellType type) {
        this.id = id;
        this.displayName = displayName;
        this.cooldown = cooldown;
        this.manaCost = manaCost;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getCooldown() {
        return cooldown;
    }

    public int getManaCost() {
        return manaCost;
    }

    public SpellType getType() {
        return type;
    }

    /**
     * Основной метод каста заклинания.
     * @return true если заклинание успешно применено
     */
    public abstract boolean cast(World world, PlayerEntity player, ItemStack wand, float powerMultiplier);

    public SoundEvent getCastSound() {
        return SoundEvents.ENCHANTMENT_TABLE_USE;
    }

    public enum SpellType {
        CHARM,
        CURSE,
        JINX,
        HEX,
        TRANSFIGURATION,
        HEALING,
        DARK,
        UTILITY
    }
}
