package com.harrypotter.mod.story;

import com.harrypotter.mod.init.ModEntities;
import com.harrypotter.mod.init.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;

@Mod.EventBusSubscriber(modid = "harrypotter")
public class Story {
    private static final Map<String, Integer> SPELL_YEAR = new HashMap<>();
    private static final String[] TASKS = {
            "Тролль в подземелье: победите 5 зомби",
            "Тайны Запретного леса: победите 3 акромантулов",
            "Узник Азкабана: победите 3 дементоров",
            "Кладбище: победите 6 скелетов",
            "Отдел тайн: победите 4 Пожирателей смерти",
            "Пещера инферналов: победите 10 зомби",
            "Битва за Хогвартс: победите Волан-де-Морта",
            "История пройдена!"
    };
    private static final int[] GOALS = {5, 3, 3, 6, 4, 10, 1};

    static {
        year(1, "lumos", "nox", "wingardium_leviosa", "alohomora", "petrificus_totalus");
        year(2, "expelliarmus", "finite_incantatem", "incendio");
        year(3, "expecto_patronum", "reparo");
        year(4, "accio", "stupefy", "diffindo");
        year(5, "protego", "incarcerous", "bombarda");
        year(6, "levicorpus", "sectumsempra");
        year(7, "homenum_revelio", "imperio", "crucio");
        year(8, "avada_kedavra");
    }

    private static void year(int year, String... ids) {
        for (String id : ids) SPELL_YEAR.put(id, year);
    }

    public static int requiredYear(String id) {
        return SPELL_YEAR.getOrDefault(id, 1);
    }

    public static CompoundNBT data(PlayerEntity player) {
        CompoundNBT root = player.getPersistentData();
        CompoundNBT persisted = root.getCompound(PlayerEntity.PERSISTED_NBT_TAG);
        root.put(PlayerEntity.PERSISTED_NBT_TAG, persisted);
        CompoundNBT data = persisted.getCompound("harrypotter");
        persisted.put("harrypotter", data);
        return data;
    }

    public static int year(PlayerEntity player) {
        return Math.max(1, data(player).getInt("year"));
    }

    public static float power(PlayerEntity player) {
        if (player.isCreative()) return 2.0F;
        return 1.0F + 0.1F * (year(player) - 1) + 0.005F * Math.min(player.experienceLevel, 60);
    }

    public static String task(PlayerEntity player) {
        int year = year(player);
        if (year > 7) return TASKS[7];
        return year + " курс. " + TASKS[year - 1] + " (" + data(player).getInt("kills") + "/" + GOALS[year - 1] + ")";
    }

    private static EntityType<?> target(int year) {
        switch (year) {
            case 2: return ModEntities.ACROMANTULA.get();
            case 3: return ModEntities.DEMENTOR.get();
            case 4: return EntityType.SKELETON;
            case 5: return ModEntities.DEATH_EATER.get();
            case 7: return ModEntities.VOLDEMORT.get();
            default: return EntityType.ZOMBIE;
        }
    }

    public static EntityType<?> enemy(int year) {
        return target(Math.min(year, 7));
    }

    public static int goal(int year) {
        return GOALS[Math.min(year, 7) - 1];
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        LivingEntity dead = event.getEntityLiving();
        if (dead.level.isClientSide || !(dead.getKillCredit() instanceof PlayerEntity)) return;
        PlayerEntity player = (PlayerEntity) dead.getKillCredit();
        int year = year(player);
        if (year > 7 || dead.getType() != target(year)) return;

        CompoundNBT data = data(player);
        data.putInt("kills", data.getInt("kills") + 1);
        if (data.getInt("kills") >= GOALS[year - 1]) {
            data.putInt("year", year + 1);
            data.putInt("kills", 0);
            data.remove("place");
            player.giveExperienceLevels(5);
        }
        player.displayClientMessage(new StringTextComponent("§6" + task(player)), false);
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        PlayerEntity player = event.getPlayer();
        CompoundNBT data = data(player);
        if (!data.getBoolean("started")) {
            data.putBoolean("started", true);
            player.inventory.add(new ItemStack(net.minecraftforge.registries.ForgeRegistries.ITEMS.getValue(
                    new net.minecraft.util.ResourceLocation("harrypotter:wand_holly_phoenix"))));
            player.inventory.add(new ItemStack(ModItems.PORTKEY.get()));
            player.inventory.add(new ItemStack(net.minecraft.item.Items.IRON_SWORD));
            player.displayClientMessage(new StringTextComponent("§6Вам пришло письмо из Хогвартса! Используйте портключ."), false);
        }
        player.displayClientMessage(new StringTextComponent("§e" + task(player)), false);
    }
}
