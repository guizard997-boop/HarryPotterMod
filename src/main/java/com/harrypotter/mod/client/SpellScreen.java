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
    private static final java.util.Map<String, String> DESCRIPTIONS = new java.util.HashMap<>();

    static {
        DESCRIPTIONS.put("accio", "Притягивает к вам лежащие рядом предметы");
        DESCRIPTIONS.put("alohomora", "Открывает или закрывает дверь перед вами");
        DESCRIPTIONS.put("avada_kedavra", "Мгновенно убивает цель");
        DESCRIPTIONS.put("bombarda", "Взрыв там, куда вы смотрите. Ломает блоки");
        DESCRIPTIONS.put("crucio", "Урон, иссушение и замедление");
        DESCRIPTIONS.put("diffindo", "Режущий удар по цели");
        DESCRIPTIONS.put("expecto_patronum", "Защита, регенерация и ночное зрение");
        DESCRIPTIONS.put("expelliarmus", "Выбивает предмет из руки и отталкивает");
        DESCRIPTIONS.put("finite_incantatem", "Снимает все эффекты с вас и существ рядом");
        DESCRIPTIONS.put("homenum_revelio", "Подсвечивает живых существ вокруг");
        DESCRIPTIONS.put("imperio", "Моб перестаёт нападать");
        DESCRIPTIONS.put("incarcerous", "Связывает цель, сильно замедляя");
        DESCRIPTIONS.put("incendio", "Поджигает место, куда вы смотрите");
        DESCRIPTIONS.put("levicorpus", "Подбрасывает цель вверх");
        DESCRIPTIONS.put("lumos", "Даёт ночное зрение");
        DESCRIPTIONS.put("nox", "Отменяет Люмос");
        DESCRIPTIONS.put("petrificus_totalus", "Почти полностью обездвиживает цель");
        DESCRIPTIONS.put("protego", "Временно защищает от урона");
        DESCRIPTIONS.put("reparo", "Чинит один предмет или часть брони");
        DESCRIPTIONS.put("sectumsempra", "Тяжёлая рана с сильным уроном");
        DESCRIPTIONS.put("stupefy", "Урон, замедление и слепота цели");
        DESCRIPTIONS.put("wingardium_leviosa", "Поднимает в воздух предметы и мобов");
    }

    private final java.util.Map<Button, String> hints = new java.util.LinkedHashMap<>();
    private final ItemStack wand;

    public SpellScreen(ItemStack wand) {
        super(new StringTextComponent(wand.getOrCreateTag().getString("Task")));
        this.wand = wand;
    }

    public static List<String> sortedIds() {
        List<String> ids = new ArrayList<>(SpellRegistry.getAllSpells().keySet());
        ids.sort(String::compareTo);
        return ids;
    }

    public static boolean known(ItemStack wand, String id) {
        net.minecraft.entity.player.PlayerEntity player = net.minecraft.client.Minecraft.getInstance().player;
        return player.isCreative() || Math.max(1, wand.getOrCreateTag().getInt("Year"))
                >= com.harrypotter.mod.story.Story.requiredYear(id);
    }

    public static void choose(ItemStack wand, String id) {
        WandItem.setSelectedSpell(wand, id);
        Network.CHANNEL.sendToServer(new Network.SelectSpell(id));
    }

    private int page;

    private void turn(int step) {
        page += step;
        this.buttons.clear();
        this.children.clear();
        init();
    }

    @Override
    protected void init() {
        hints.clear();
        List<String> all = sortedIds();
        all.sort((a, b) -> Boolean.compare(!known(wand, a), !known(wand, b)));
        int pages = (all.size() + 23) / 24;
        page = Math.floorMod(page, pages);
        List<String> ids = all.subList(page * 24, Math.min(all.size(), page * 24 + 24));
        addButton(new Button(this.width / 2 - 105, 20, 50, 20, new StringTextComponent("<"), b -> turn(-1)));
        addButton(new Button(this.width / 2 + 55, 20, 50, 20, new StringTextComponent(">"), b -> turn(1)));
        int columns = 3;
        int rows = (ids.size() + columns - 1) / columns;
        int w = Math.min(130, (this.width - 20) / columns);
        int left = (this.width - w * columns) / 2;
        int top = Math.max(44, (this.height - rows * 22) / 2 + 8);
        String selected = WandItem.getSelectedSpell(wand);

        for (int i = 0; i < ids.size(); i++) {
            String id = ids.get(i);
            String name = SpellRegistry.getSpell(id).getDisplayName();
            if (id.equals(selected)) name = "§e> " + name;
            Button added = addButton(new Button(left + (i % columns) * w, top + (i / columns) * 22, w - 2, 20,
                    new StringTextComponent(name), button -> {
                choose(wand, id);
                this.minecraft.setScreen(null);
            }));
            added.active = known(wand, id);
            int need = com.harrypotter.mod.story.Story.requiredYear(id);
            hints.put(added, added.active ? (SpellRegistry.getSpell(id) instanceof com.harrypotter.mod.spells.SimpleSpell
                    ? ((com.harrypotter.mod.spells.SimpleSpell) SpellRegistry.getSpell(id)).getDescription()
                    : DESCRIPTIONS.getOrDefault(id, ""))
                    : need > 7 ? "Откроется после прохождения" : "Изучается на " + need + " курсе");
        }
    }

    @Override
    public void render(MatrixStack stack, int mouseX, int mouseY, float partialTicks) {
        renderBackground(stack);
        drawCenteredString(stack, this.font, this.title, this.width / 2, 10, 0xFFFFFF);
        super.render(stack, mouseX, mouseY, partialTicks);
        for (java.util.Map.Entry<Button, String> hint : hints.entrySet()) {
            if (hint.getKey().isHovered()) {
                drawCenteredString(stack, this.font, hint.getValue(), this.width / 2, this.height - 14, 0xFFFF80);
            }
        }
    }

    @Override
    public boolean isPauseScreen() {
        return true;
    }
}
