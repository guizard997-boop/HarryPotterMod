package com.harrypotter.mod.init;

import com.harrypotter.mod.HarryPotterMod;
import com.harrypotter.mod.entities.*;
import com.harrypotter.mod.entities.npc.*;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEntities {

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITIES, HarryPotterMod.MOD_ID);

    // === Враждебные существа ===
    public static final RegistryObject<EntityType<DementorEntity>> DEMENTOR =
            ENTITIES.register("dementor",
                    () -> EntityType.Builder.of(DementorEntity::new, EntityClassification.MONSTER)
                            .sized(0.8f, 2.4f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "dementor").toString()));

    public static final RegistryObject<EntityType<DeathEaterEntity>> DEATH_EATER =
            ENTITIES.register("death_eater",
                    () -> EntityType.Builder.of(DeathEaterEntity::new, EntityClassification.MONSTER)
                            .sized(0.6f, 1.95f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "death_eater").toString()));

    public static final RegistryObject<EntityType<AcromantulaEntity>> ACROMANTULA =
            ENTITIES.register("acromantula",
                    () -> EntityType.Builder.of(AcromantulaEntity::new, EntityClassification.MONSTER)
                            .sized(1.6f, 1.2f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "acromantula").toString()));

    // === Дружелюбные / Нейтральные ===
    public static final RegistryObject<EntityType<HouseElfEntity>> HOUSE_ELF =
            ENTITIES.register("house_elf",
                    () -> EntityType.Builder.of(HouseElfEntity::new, EntityClassification.CREATURE)
                            .sized(0.5f, 1.2f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "house_elf").toString()));

    public static final RegistryObject<EntityType<PhoenixEntity>> PHOENIX =
            ENTITIES.register("phoenix",
                    () -> EntityType.Builder.of(PhoenixEntity::new, EntityClassification.CREATURE)
                            .sized(0.7f, 0.9f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "phoenix").toString()));

    // === NPC ===
    public static final RegistryObject<EntityType<HarryPotterNPC>> HARRY_POTTER =
            ENTITIES.register("harry_potter",
                    () -> EntityType.Builder.of(HarryPotterNPC::new, EntityClassification.CREATURE)
                            .sized(0.6f, 1.8f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "harry_potter").toString()));

    public static final RegistryObject<EntityType<HermioneNPC>> HERMIONE =
            ENTITIES.register("hermione",
                    () -> EntityType.Builder.of(HermioneNPC::new, EntityClassification.CREATURE)
                            .sized(0.6f, 1.7f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "hermione").toString()));

    public static final RegistryObject<EntityType<RonNPC>> RON =
            ENTITIES.register("ron",
                    () -> EntityType.Builder.of(RonNPC::new, EntityClassification.CREATURE)
                            .sized(0.6f, 1.85f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "ron").toString()));

    public static final RegistryObject<EntityType<VoldemortNPC>> VOLDEMORT =
            ENTITIES.register("voldemort",
                    () -> EntityType.Builder.of(VoldemortNPC::new, EntityClassification.MONSTER)
                            .sized(0.6f, 1.9f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "voldemort").toString()));

    public static final RegistryObject<EntityType<DumbledoreNPC>> DUMBLEDORE =
            ENTITIES.register("dumbledore",
                    () -> EntityType.Builder.of(DumbledoreNPC::new, EntityClassification.CREATURE)
                            .sized(0.6f, 1.9f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "dumbledore").toString()));

    public static final RegistryObject<EntityType<SnapeNPC>> SNAPE =
            ENTITIES.register("snape",
                    () -> EntityType.Builder.of(SnapeNPC::new, EntityClassification.CREATURE)
                            .sized(0.6f, 1.9f)
                            .build(new ResourceLocation(HarryPotterMod.MOD_ID, "snape").toString()));

    public static final java.util.Map<String, RegistryObject<EntityType<WizardNPC>>> WIZARDS = new java.util.LinkedHashMap<>();
    static {
        for (String id : new String[]{"arthur", "molly", "slughorn", "trelawney", "sprout", "tonks", "moody", "kingsley", "cedric", "cho", "ollivander", "pomfrey", "mcgonagall", "hagrid", "flitwick", "lupin", "sirius", "neville", "luna", "ginny", "draco"}) {
            WIZARDS.put(id, ENTITIES.register(id, () -> EntityType.Builder
                    .<WizardNPC>of(WizardNPC::new, EntityClassification.CREATURE)
                    .sized(0.6f, 1.8f)
                    .build("harrypotter:" + id)));
        }
    }
    public static final java.util.Map<String, RegistryObject<EntityType<DarkWizardNPC>>> DARK_WIZARDS = new java.util.LinkedHashMap<>();
    static {
        for (String id : new String[]{"greyback", "umbridge", "quirrell", "pettigrew", "bellatrix", "lucius"}) {
            DARK_WIZARDS.put(id, ENTITIES.register(id, () -> EntityType.Builder
                    .<DarkWizardNPC>of(DarkWizardNPC::new, EntityClassification.MONSTER)
                    .sized(0.6f, 1.8f)
                    .build("harrypotter:" + id)));
        }
    }
}
