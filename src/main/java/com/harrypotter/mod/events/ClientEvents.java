package com.harrypotter.mod.events;

import com.harrypotter.mod.HarryPotterMod;
import com.harrypotter.mod.client.ModKeyBindings;
import com.harrypotter.mod.client.SpellScreen;
import com.harrypotter.mod.items.WandItem;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = HarryPotterMod.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {
    private static ItemStack heldWand(Minecraft mc) {
        ItemStack wand = mc.player.getMainHandItem();
        if (!(wand.getItem() instanceof WandItem)) wand = mc.player.getOffhandItem();
        return wand.getItem() instanceof WandItem ? wand : null;
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.KeyInputEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;
        if (ModKeyBindings.CYCLE_SPELL != null && ModKeyBindings.CYCLE_SPELL.consumeClick()) {
            ItemStack wand = heldWand(mc);
            if (wand != null) mc.setScreen(new SpellScreen(wand));
        }
    }

    @SubscribeEvent
    public static void onScroll(InputEvent.MouseScrollEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null || !mc.player.isShiftKeyDown()) return;
        ItemStack wand = heldWand(mc);
        if (wand == null || event.getScrollDelta() == 0) return;

        List<String> ids = SpellScreen.sortedIds();
        ids.removeIf(id -> !SpellScreen.known(wand, id));
        int step = event.getScrollDelta() > 0 ? -1 : 1;
        int next = Math.floorMod(ids.indexOf(WandItem.getSelectedSpell(wand)) + step, ids.size());
        SpellScreen.choose(wand, ids.get(next));
        event.setCanceled(true);
    }
}
