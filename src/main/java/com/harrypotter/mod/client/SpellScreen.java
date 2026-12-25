package com.harrypotter.mod.client;

import com.harrypotter.mod.items.WandItem;
import com.harrypotter.mod.network.Network;
import com.harrypotter.mod.spells.SpellRegistry;
import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.StringTextComponent;

import java.util.ArrayList;
import java.util.List;

public class SpellScreen extends Screen {
    private final ItemStack wand;

    public SpellScreen(ItemStack wand) {
        super(new StringTextComponent("Заклинания"));
        this.wand = wand;
    }

    public static List<String> sortedIds() {
        List<String> ids = new ArrayList<>(SpellRegistry.getAllSpells().keySet());
        ids.sort(String::compareTo);
        return ids;
    }

    public static void choose(ItemStack wand, String id) {
        WandItem.setSelectedSpell(wand, id);
        Network.CHANNEL.sendToServer(new Network.SelectSpell(id));
    }

    @Override
    protected void init() {
        List<String> ids = sortedIds();
        int columns = 3;
        int rows = (ids.size() + columns - 1) / columns;
        int w = Math.min(130, (this.width - 20) / columns);
        int left = (this.width - w * columns) / 2;
        int top = (this.height - rows * 22) / 2 + 8;
        String selected = WandItem.getSelectedSpell(wand);

        for (int i = 0; i < ids.size(); i++) {
            String id = ids.get(i);
            String name = SpellRegistry.getSpell(id).getDisplayName();
            if (id.equals(selected)) name = "§e> " + name;
            addButton(new Button(left + (i % columns) * w, top + (i / columns) * 22, w - 2, 20,
                    new StringTextComponent(name), button -> {
                choose(wand, id);
                this.minecraft.setScreen(null);
            }));
        }
    }

    @Override
    public void render(MatrixStack stack, int mouseX, int mouseY, float partialTicks) {
        renderBackground(stack);
        drawCenteredString(stack, this.font, this.title, this.width / 2, 10, 0xFFFFFF);
        super.render(stack, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
