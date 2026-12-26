package com.harrypotter.mod.init;

import com.harrypotter.mod.entities.*;
import com.harrypotter.mod.entities.npc.*;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "harrypotter", bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntityAttributes {

    @SubscribeEvent
    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        // Creatures
        event.put(ModEntities.DEMENTOR.get(), DementorEntity.createAttributes().build());
        event.put(ModEntities.DEATH_EATER.get(), DeathEaterEntity.createAttributes().build());
        event.put(ModEntities.ACROMANTULA.get(), AcromantulaEntity.createAttributes().build());
        event.put(ModEntities.HOUSE_ELF.get(), HouseElfEntity.createAttributes().build());
        event.put(ModEntities.PHOENIX.get(), PhoenixEntity.createAttributes().build());

        ModEntities.WIZARDS.values().forEach(t -> event.put(t.get(), WizardNPC.createAttributes().build()));
        ModEntities.DARK_WIZARDS.values().forEach(t -> event.put(t.get(), DarkWizardNPC.createAttributes().build()));

        // NPCs
        event.put(ModEntities.HARRY_POTTER.get(), HarryPotterNPC.createAttributes().build());
        event.put(ModEntities.HERMIONE.get(), HermioneNPC.createAttributes().build());
        event.put(ModEntities.RON.get(), RonNPC.createAttributes().build());
        event.put(ModEntities.VOLDEMORT.get(), VoldemortNPC.createAttributes().build());
        event.put(ModEntities.DUMBLEDORE.get(), DumbledoreNPC.createAttributes().build());
        event.put(ModEntities.SNAPE.get(), SnapeNPC.createAttributes().build());
    }
}
