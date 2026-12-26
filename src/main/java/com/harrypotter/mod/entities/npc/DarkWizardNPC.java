package com.harrypotter.mod.entities.npc;

import com.harrypotter.mod.entities.WizardAI;
import net.minecraft.entity.monster.MonsterEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.ai.attributes.Attributes;
import net.minecraft.entity.ai.goal.LookAtGoal;
import net.minecraft.entity.ai.goal.LookRandomlyGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WaterAvoidingRandomWalkingGoal;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;

public class DarkWizardNPC extends MonsterEntity {
    public DarkWizardNPC(EntityType<? extends MonsterEntity> type, World world) {
        super(type, world);
        WizardAI.setup(this, this.goalSelector, this.targetSelector,
                net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(
                        new net.minecraft.util.ResourceLocation("harrypotter:wand_oak_dragon")), true);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new SwimGoal(this));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomWalkingGoal(this, 0.8D));
        this.goalSelector.addGoal(6, new LookAtGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.addGoal(7, new LookRandomlyGoal(this));
        this.targetSelector.addGoal(2, new net.minecraft.entity.ai.goal.NearestAttackableTargetGoal<>(this, PlayerEntity.class, true));
    }

    public static net.minecraft.entity.ai.attributes.AttributeModifierMap.MutableAttribute createAttributes() {
        return MonsterEntity.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.3D)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }
}
