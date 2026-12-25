package com.harrypotter.mod.entities.npc;

import net.minecraft.entity.CreatureEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.ai.attributes.AttributeModifierMap;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class DumbledoreNPC extends CreatureEntity {

    public DumbledoreNPC(EntityType<? extends CreatureEntity> type, World world) {
        super(type, world);
        com.harrypotter.mod.entities.WizardAI.setup(this, this.goalSelector, this.targetSelector,
                com.harrypotter.mod.init.ModItems.ELDER_WAND.get(), false);
    }

    public static AttributeModifierMap.MutableAttribute createAttributes() {
        return MobEntity.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 80.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.28D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new SwimGoal(this));
        this.goalSelector.addGoal(1, new WaterAvoidingRandomWalkingGoal(this, 0.9D));
        this.goalSelector.addGoal(2, new LookAtGoal(this, PlayerEntity.class, 12.0F));
        this.goalSelector.addGoal(3, new LookRandomlyGoal(this));
        this.goalSelector.addGoal(4, new OpenDoorGoal(this, true));
    }
}
