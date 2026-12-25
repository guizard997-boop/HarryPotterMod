package com.harrypotter.mod.events;

import com.harrypotter.mod.HarryPotterMod;
import com.harrypotter.mod.client.ModKeyBindings;
import com.harrypotter.mod.network.Network;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = HarryPotterMod.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;
        if (ModKeyBindings.CYCLE_SPELL != null && ModKeyBindings.CYCLE_SPELL.consumeClick()) {
            Network.CHANNEL.sendToServer(new Network.CycleSpell());
        }
    }
}
