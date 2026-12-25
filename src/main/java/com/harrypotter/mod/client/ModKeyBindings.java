package com.harrypotter.mod.client;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class ModKeyBindings {

    public static final String CATEGORY = "key.categories.harrypotter";

    public static KeyBinding CYCLE_SPELL;

    public static void register() {
        CYCLE_SPELL = new KeyBinding(
                "key.harrypotter.cycle_spell",
                GLFW.GLFW_KEY_R,
                CATEGORY
        );

        ClientRegistry.registerKeyBinding(CYCLE_SPELL);
    }
}
