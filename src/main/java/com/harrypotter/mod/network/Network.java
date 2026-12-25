package com.harrypotter.mod.network;

import com.harrypotter.mod.HarryPotterMod;
import com.harrypotter.mod.items.WandItem;
import com.harrypotter.mod.spells.SpellRegistry;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

import java.util.ArrayList;
import java.util.List;

public class Network {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(HarryPotterMod.MOD_ID, "main"),
            () -> VERSION, VERSION::equals, VERSION::equals);

    public static class CycleSpell { }

    public static void register() {
        CHANNEL.registerMessage(0, CycleSpell.class,
                (msg, buf) -> { },
                buf -> new CycleSpell(),
                (msg, ctx) -> {
                    ctx.get().enqueueWork(() -> cycle(ctx.get().getSender()));
                    ctx.get().setPacketHandled(true);
                });
    }

    private static void cycle(ServerPlayerEntity player) {
        if (player == null) return;
        ItemStack wand = player.getMainHandItem();
        if (!(wand.getItem() instanceof WandItem)) wand = player.getOffhandItem();
        if (!(wand.getItem() instanceof WandItem)) return;

        List<String> ids = new ArrayList<>(SpellRegistry.getAllSpells().keySet());
        ids.sort(String::compareTo);
        String next = ids.get((ids.indexOf(WandItem.getSelectedSpell(wand)) + 1) % ids.size());
        WandItem.setSelectedSpell(wand, next);
        player.displayClientMessage(new StringTextComponent("§b" + SpellRegistry.getSpell(next).getDisplayName()), true);
    }
}
