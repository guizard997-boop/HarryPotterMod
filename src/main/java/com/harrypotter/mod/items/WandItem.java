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
                boolean success = spell.cast(world, player, stack, this.powerMultiplier);
                if (success) {
                    // Можно добавить кулдаун или расход маны позже
                    player.getCooldowns().addCooldown(this, spell.getCooldown());
                }
            } else {
                player.displayClientMessage(new StringTextComponent("§cNo spell selected!"), true);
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
        tooltip.add(new StringTextComponent("Owner: " + ownerName).withStyle(TextFormatting.GOLD));
        tooltip.add(new StringTextComponent("Wood: " + wood).withStyle(TextFormatting.GRAY));
        tooltip.add(new StringTextComponent("Core: " + core).withStyle(TextFormatting.GRAY));
        tooltip.add(new StringTextComponent("Power: x" + powerMultiplier).withStyle(TextFormatting.AQUA));

        String selected = getSelectedSpell(stack);
        tooltip.add(new StringTextComponent("Selected Spell: " + selected).withStyle(TextFormatting.GREEN));

        super.appendHoverText(stack, world, tooltip, flag);
    }
}
