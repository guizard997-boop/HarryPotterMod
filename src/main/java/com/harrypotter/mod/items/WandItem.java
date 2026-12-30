package com.harrypotter.mod.items;

import com.harrypotter.mod.spells.Spell;
import com.harrypotter.mod.spells.SpellRegistry;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

import javax.annotation.Nullable;
import java.util.List;

public class WandItem extends Item {

    private final String ownerName;
    private final String wood;
    private final String core;
    private final float powerMultiplier;

    public WandItem(Properties properties, String ownerName, String wood, String core, float powerMultiplier) {
        super(properties);
        this.ownerName = ownerName;
        this.wood = wood;
        this.core = core;
        this.powerMultiplier = powerMultiplier;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getWood() {
        return wood;
    }

    public String getCore() {
        return core;
    }

    public float getPowerMultiplier() {
        return powerMultiplier;
    }

    @Override
    public ActionResult<ItemStack> use(World world, PlayerEntity player, Hand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!world.isClientSide) {
            // Получаем текущее выбранное заклинание
            String spellId = getSelectedSpell(stack);
            Spell spell = SpellRegistry.getSpell(spellId);

            if (spell != null) {
                if (!player.isCreative()) {
                    int need = com.harrypotter.mod.story.Story.requiredYear(spell.getId());
                    if (com.harrypotter.mod.story.Story.year(player) < need) {
                        player.displayClientMessage(new net.minecraft.util.text.StringTextComponent(
                                need > 7 ? "§cЭто заклятие откроется только после прохождения." : "§cЭто изучают на " + need + " курсе."), true);
                        return net.minecraft.util.ActionResult.fail(stack);
                    }
                }
                boolean success = spell.cast(world, player, stack, com.harrypotter.mod.story.Story.power(player));
                if (success) {
                    spawnParticles((net.minecraft.world.server.ServerWorld) world, player, spell);
                    com.harrypotter.mod.story.Story.onCast(player, spell.getId());
                    // Можно добавить кулдаун или расход маны позже
                }
            } else {
                player.displayClientMessage(new StringTextComponent("§cЗаклинание не выбрано!"), true);
            }
        }

        return ActionResult.sidedSuccess(stack, world.isClientSide());
    }

    public static String getSelectedSpell(ItemStack stack) {
        CompoundNBT nbt = stack.getOrCreateTag();
        return nbt.contains("SelectedSpell") ? nbt.getString("SelectedSpell") : "lumos";
    }

    public static void setSelectedSpell(ItemStack stack, String spellId) {
        CompoundNBT nbt = stack.getOrCreateTag();
        nbt.putString("SelectedSpell", spellId);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        if (!ownerName.isEmpty())         tooltip.add(new StringTextComponent("Владелец: " + ru(ownerName)).withStyle(TextFormatting.GOLD));
        tooltip.add(new StringTextComponent("Древесина: " + ru(wood)).withStyle(TextFormatting.GRAY));
        tooltip.add(new StringTextComponent("Сердцевина: " + ru(core)).withStyle(TextFormatting.GRAY));

        String selected = getSelectedSpell(stack);
        tooltip.add(new StringTextComponent("Заклинание: " + (SpellRegistry.getSpell(selected) != null ? SpellRegistry.getSpell(selected).getDisplayName() : selected)).withStyle(TextFormatting.GREEN));

        super.appendHoverText(stack, world, tooltip, flag);
    }

    private static String ru(String value) {
        switch (value) {
            case "Harry Potter": return "Гарри Поттер";
            case "Hermione Granger": return "Гермиона Грейнджер";
            case "Ron Weasley": return "Рон Уизли";
            case "Lord Voldemort": return "Волан-де-Морт";
            case "Elder Wand": return "Бузинная палочка";
            case "Severus Snape": return "Северус Снейп";
            case "Draco Malfoy": return "Драко Малфой";
            case "Bellatrix Lestrange": return "Беллатриса Лестрейндж";
            case "Holly": return "остролист";
            case "Vine": return "виноградная лоза";
            case "Willow": return "ива";
            case "Yew": return "тис";
            case "Elder": return "бузина";
            case "Hawthorn": return "боярышник";
            case "Walnut": return "грецкий орех";
            case "Unknown": return "неизвестно";
            case "Phoenix Feather": return "перо феникса";
            case "Dragon Heartstring": return "сердечная жила дракона";
            case "Unicorn Hair": return "волос единорога";
            case "Thestral Tail Hair": return "волос из хвоста фестрала";
            default: return value;
        }
    }

    private static void spawnParticles(net.minecraft.world.server.ServerWorld world, PlayerEntity player, Spell spell) {
        net.minecraft.particles.IParticleData particle;
        switch (spell.getType()) {
            case DARK:
            case CURSE: particle = net.minecraft.particles.ParticleTypes.SMOKE; break;
            case HEX:
            case JINX: particle = net.minecraft.particles.ParticleTypes.WITCH; break;
            case HEALING: particle = net.minecraft.particles.ParticleTypes.HAPPY_VILLAGER; break;
            case CHARM: particle = net.minecraft.particles.ParticleTypes.END_ROD; break;
            default: particle = net.minecraft.particles.ParticleTypes.ENCHANTED_HIT;
        }
        net.minecraft.util.math.vector.Vector3d from = player.getEyePosition(1.0F);
        double length = from.distanceTo(player.pick(16.0D, 1.0F, false).getLocation());
        for (double d = 1.0D; d <= length; d += 0.5D) {
            net.minecraft.util.math.vector.Vector3d p = from.add(player.getLookAngle().scale(d));
            world.sendParticles(particle, p.x, p.y - 0.2D, p.z, 2, 0.05D, 0.05D, 0.05D, 0.01D);
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, net.minecraft.entity.Entity entity, int slot, boolean selected) {
        if (world.isClientSide || !(entity instanceof PlayerEntity)) return;
        PlayerEntity player = (PlayerEntity) entity;
        int year = com.harrypotter.mod.story.Story.year(player);
        String task = com.harrypotter.mod.story.Story.task(player);
        if (stack.getOrCreateTag().getInt("Year") != year) stack.getOrCreateTag().putInt("Year", year);
        if (!stack.getOrCreateTag().getString("Task").equals(task)) stack.getOrCreateTag().putString("Task", task);
    }
}
