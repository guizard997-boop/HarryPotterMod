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

public class Network {
    private static final String VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(HarryPotterMod.MOD_ID, "main"),
            () -> VERSION, VERSION::equals, VERSION::equals);

    public static class SelectSpell {
        public final String id;

        public SelectSpell(String id) {
            this.id = id;
        }
    }

    public static void register() {
        CHANNEL.registerMessage(0, SelectSpell.class,
                (msg, buf) -> buf.writeUtf(msg.id, 64),
                buf -> new SelectSpell(buf.readUtf(64)),
                (msg, ctx) -> {
                    ctx.get().enqueueWork(() -> select(ctx.get().getSender(), msg.id));
                    ctx.get().setPacketHandled(true);
                });
    }

    private static void select(ServerPlayerEntity player, String id) {
        if (player == null || SpellRegistry.getSpell(id) == null) return;
        ItemStack wand = player.getMainHandItem();
        if (!(wand.getItem() instanceof WandItem)) wand = player.getOffhandItem();
        if (!(wand.getItem() instanceof WandItem)) return;

        WandItem.setSelectedSpell(wand, id);
        player.displayClientMessage(new StringTextComponent("§b" + SpellRegistry.getSpell(id).getDisplayName()), true);
    }
}
