package com.harrypotter.mod;

import com.harrypotter.mod.init.ModEntities;
import com.harrypotter.mod.init.ModItems;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(HarryPotterMod.MOD_ID)
public class HarryPotterMod {

    public static final String MOD_ID = "harrypotter";
    public static final Logger LOGGER = LogManager.getLogger();

    public HarryPotterMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register items and entities
        ModItems.ITEMS.register(modEventBus);
        ModEntities.ENTITIES.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);

        MinecraftForge.EVENT_BUS.register(this);

        LOGGER.info("Harry Potter Mod is loading...");
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("Harry Potter Mod common setup complete.");
        com.harrypotter.mod.network.Network.register();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        LOGGER.info("Harry Potter Mod client setup complete.");
        com.harrypotter.mod.client.ModKeyBindings.register();
        com.harrypotter.mod.client.ModRenderers.register();
    }
}

