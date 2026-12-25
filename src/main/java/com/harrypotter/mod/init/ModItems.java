package com.harrypotter.mod.init;

import com.harrypotter.mod.HarryPotterMod;
import com.harrypotter.mod.items.WandItem;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import com.harrypotter.mod.items.ModSpawnEggItem;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, HarryPotterMod.MOD_ID);

    // ========== CHARACTER WANDS ==========

    public static final RegistryObject<Item> HARRY_WAND = ITEMS.register("harry_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Harry Potter", "Holly", "Phoenix Feather", 1.2f));

    public static final RegistryObject<Item> HERMIONE_WAND = ITEMS.register("hermione_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Hermione Granger", "Vine", "Dragon Heartstring", 1.15f));

    public static final RegistryObject<Item> RON_WAND = ITEMS.register("ron_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Ron Weasley", "Willow", "Unicorn Hair", 1.0f));

    public static final RegistryObject<Item> VOLDEMORT_WAND = ITEMS.register("voldemort_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Lord Voldemort", "Yew", "Phoenix Feather", 1.4f));

    public static final RegistryObject<Item> ELDER_WAND = ITEMS.register("elder_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Elder Wand", "Elder", "Thestral Tail Hair", 1.8f));

    public static final RegistryObject<Item> SNAPE_WAND = ITEMS.register("snape_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Severus Snape", "Unknown", "Unknown", 1.25f));

    public static final RegistryObject<Item> DRACO_WAND = ITEMS.register("draco_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Draco Malfoy", "Hawthorn", "Unicorn Hair", 1.1f));

    public static final RegistryObject<Item> BELLATRIX_WAND = ITEMS.register("bellatrix_wand",
            () -> new WandItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1),
                    "Bellatrix Lestrange", "Walnut", "Dragon Heartstring", 1.35f));

    // ========== МЁТЛЫ ==========

    public static final RegistryObject<Item> BROOM = ITEMS.register("broom",
            () -> new com.harrypotter.mod.items.BroomItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1), 0.6D));

    public static final RegistryObject<Item> RACING_BROOM = ITEMS.register("racing_broom",
            () -> new com.harrypotter.mod.items.BroomItem(new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB).stacksTo(1), 1.1D));

    // ========== SPAWN EGGS ==========

    public static final RegistryObject<Item> DEMENTOR_SPAWN_EGG = ITEMS.register("dementor_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.DEMENTOR, 0x1a1a1a, 0x4a0080,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> DEATH_EATER_SPAWN_EGG = ITEMS.register("death_eater_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.DEATH_EATER, 0x111111, 0x8B0000,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> ACROMANTULA_SPAWN_EGG = ITEMS.register("acromantula_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.ACROMANTULA, 0x2F1B0C, 0x8B4513,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> HOUSE_ELF_SPAWN_EGG = ITEMS.register("house_elf_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.HOUSE_ELF, 0xD2B48C, 0x8B4513,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> PHOENIX_SPAWN_EGG = ITEMS.register("phoenix_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.PHOENIX, 0xFF4500, 0xFFD700,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> HARRY_SPAWN_EGG = ITEMS.register("harry_potter_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.HARRY_POTTER, 0x1E90FF, 0x228B22,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> HERMIONE_SPAWN_EGG = ITEMS.register("hermione_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.HERMIONE, 0x8B4513, 0xFFD700,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> RON_SPAWN_EGG = ITEMS.register("ron_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.RON, 0xFF4500, 0x1E90FF,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> VOLDEMORT_SPAWN_EGG = ITEMS.register("voldemort_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.VOLDEMORT, 0x000000, 0x006400,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> DUMBLEDORE_SPAWN_EGG = ITEMS.register("dumbledore_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.DUMBLEDORE, 0x4B0082, 0xFFD700,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    public static final RegistryObject<Item> SNAPE_SPAWN_EGG = ITEMS.register("snape_spawn_egg",
            () -> new ModSpawnEggItem(ModEntities.SNAPE, 0x000000, 0x2F4F4F,
                    new Item.Properties().tab(ModItemGroup.HARRY_POTTER_TAB)));

    // Creative Tab
    public static class ModItemGroup {
        public static final ItemGroup HARRY_POTTER_TAB = new ItemGroup("harrypottertab") {
            @Override
            public ItemStack makeIcon() {
                return new ItemStack(HARRY_WAND.get());
            }
        };
    }
}
