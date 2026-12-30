package com.harrypotter.mod.story;

import com.harrypotter.mod.init.ModItems;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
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
    // тип, цель, сколько, задание
    private static final String[][][] QUESTS = {
        {
            {"TALK", "harrypotter:dumbledore", "1", "Поговорите с Дамблдором (ПКМ)"},
            {"CAST", "alohomora", "1", "Откройте дверь заклинанием Алохомора"},
            {"KILL", "minecraft:zombie", "3", "Защитите замок от тролля и его свиты"},
            {"ITEM", "harrypotter:philosopher_stone", "1", "Найдите Философский камень в дальнем конце зала"},
            {"TALK", "harrypotter:dumbledore", "1", "Вернитесь к Дамблдору"}
        },
        {
            {"TALK", "harrypotter:hermione", "1", "Расспросите Гермиону"},
            {"CAST", "rictusempra", "2", "Дуэльный клуб: примените Риктусемпру по цели"},
            {"KILL", "harrypotter:acromantula", "3", "Отбейтесь в логове акромантулов"},
            {"ITEM", "harrypotter:basilisk_fang", "1", "Добудьте клык василиска"},
            {"TALK", "harrypotter:ginny", "1", "Найдите Джинни"}
        },
        {
            {"TALK", "harrypotter:lupin", "1", "Поговорите с Люпином"},
            {"CAST", "riddikulus", "1", "Урок: Риддикулус по существу"},
            {"CAST", "expecto_patronum", "3", "Отработайте Патронуса"},
            {"ITEM", "harrypotter:time_turner", "1", "Найдите Маховик времени"},
            {"KILL", "harrypotter:dementor", "3", "Прогоните дементоров"},
            {"TALK", "harrypotter:sirius", "1", "Поговорите с Сириусом"}
        },
        {
            {"TALK", "harrypotter:mcgonagall", "1", "Запишитесь у Макгонагалл на Турнир"},
            {"CAST", "accio", "1", "Выбросьте предмет и притяните его Акцио"},
            {"ITEM", "harrypotter:golden_egg", "1", "Заберите золотое яйцо"},
            {"CAST", "point_me", "1", "Лабиринт: заклинание Укажи мне"},
            {"KILL", "minecraft:skeleton", "5", "Вырвитесь с кладбища"},
            {"TALK", "harrypotter:dumbledore", "1", "Доложите Дамблдору"}
        },
        {
            {"TALK", "harrypotter:neville", "1", "Соберите отряд: поговорите с Невиллом"},
            {"CAST", "protego", "3", "Тренировка отряда: Протего"},
            {"TALK", "harrypotter:luna", "1", "Поговорите с Полумной"},
            {"ITEM", "harrypotter:prophecy", "1", "Найдите шар пророчества"},
            {"KILL", "harrypotter:death_eater", "4", "Бой в Отделе тайн"}
        },
        {
            {"TALK", "harrypotter:slughorn", "1", "Поговорите со Слизнортом"},
            {"ITEM", "harrypotter:memory_vial", "1", "Добудьте воспоминание"},
            {"CAST", "apparate", "1", "Сдайте экзамен по аппарации"},
            {"ITEM", "harrypotter:locket", "1", "Достаньте медальон из пещеры"},
            {"KILL", "minecraft:zombie", "8", "Отбейтесь от инферналов"},
            {"TALK", "harrypotter:mcgonagall", "1", "Вернитесь к Макгонагалл"}
        },
        {
            {"TALK", "harrypotter:neville", "1", "Вернитесь в Хогвартс: найдите Невилла"},
            {"ITEM", "harrypotter:cup", "1", "Найдите чашу"},
            {"ITEM", "harrypotter:diadem", "1", "Найдите диадему"},
            {"CAST", "protego_totalum", "1", "Поставьте защиту замка"},
            {"KILL", "harrypotter:death_eater", "4", "Отразите нападение Пожирателей"},
            {"KILL", "harrypotter:voldemort", "1", "Победите Волан-де-Морта"}
        }
    };

    static {
        year(1, "lumos", "nox", "wingardium_leviosa", "alohomora", "petrificus_totalus");
        year(2, "expelliarmus", "finite_incantatem", "incendio");
        year(3, "expecto_patronum", "reparo");
        year(4, "accio", "stupefy", "diffindo");
        year(5, "protego", "incarcerous", "bombarda");
        year(6, "levicorpus", "sectumsempra");
        year(7, "homenum_revelio", "imperio", "crucio");
        year(8, "avada_kedavra");
        year(1, "aguamenti");
        year(1, "locomotor_mortis");
        year(1, "colloportus");
        year(1, "flagrate");
        year(2, "rictusempra");
        year(2, "tarantallegra");
        year(2, "serpensortia");
        year(2, "obliviate");
        year(3, "riddikulus");
        year(3, "impervius");
        year(3, "ferula");
        year(3, "aresto_momentum");
        year(4, "point_me");
        year(4, "depulso");
        year(4, "impedimenta");
        year(4, "reducto");
        year(4, "sonorus");
        year(4, "orchideous");
        year(4, "avis");
        year(5, "silencio");
        year(5, "evanesco");
        year(5, "episkey");
        year(5, "relashio");
        year(5, "mobiliarbus");
        year(5, "confundo");
        year(5, "glacius");
        year(6, "muffliato");
        year(6, "langlock");
        year(6, "vulnera_sanentur");
        year(6, "anapneo");
        year(7, "geminio");
        year(6, "apparate");
        year(4, "ascendio");
        year(6, "confringo");
        year(7, "expulso");
        year(7, "protego_totalum");
        year(7, "cave_inimicum");
        year(7, "meteolojinx");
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

    /** Текущий этап или null, если история пройдена. */
    public static String[] current(PlayerEntity player) {
        int year = year(player);
        if (year > 7) return null;
        return QUESTS[year - 1][Math.min(data(player).getInt("step"), QUESTS[year - 1].length - 1)];
    }

    public static String task(PlayerEntity player) {
        String[] q = current(player);
        if (q == null) return "История пройдена!";
        String progress = q[2].equals("1") ? "" : " (" + data(player).getInt("kills") + "/" + q[2] + ")";
        return year(player) + " курс. " + q[3] + progress;
    }

    private static void progress(PlayerEntity player) {
        CompoundNBT data = data(player);
        String[] q = current(player);
        data.putInt("kills", data.getInt("kills") + 1);
        if (data.getInt("kills") >= Integer.parseInt(q[2])) {
            data.putInt("kills", 0);
            data.putInt("step", data.getInt("step") + 1);
            player.giveExperienceLevels(1);
            if (data.getInt("step") >= QUESTS[year(player) - 1].length) {
                data.putInt("year", year(player) + 1);
                data.putInt("step", 0);
                data.remove("place");
                player.giveExperienceLevels(5);
                player.displayClientMessage(new StringTextComponent("§aКурс окончен! Используйте портключ."), false);
            } else if (data.contains("place")) {
                PortkeyItem.populate((ServerWorld) player.level, BlockPos.of(data.getLong("place")), player);
            }
        }
        player.displayClientMessage(new StringTextComponent("§6" + task(player)), false);
    }

    private static boolean matches(PlayerEntity player, String type, String id) {
        String[] q = current(player);
        return q != null && q[0].equals(type) && q[1].equals(id);
    }

    public static void onCast(PlayerEntity player, String spell) {
        if (matches(player, "CAST", spell)) progress(player);
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        LivingEntity dead = event.getEntityLiving();
        if (dead.level.isClientSide) return;
        String id = String.valueOf(dead.getType().getRegistryName());
        for (PlayerEntity player : dead.level.players()) {
            boolean near = data(player).contains("place")
                    && player.distanceToSqr(dead) < 48 * 48;
            if ((dead.getKillCredit() == player || near) && matches(player, "KILL", id)) progress(player);
        }
    }

    @SubscribeEvent
    public static void onTalk(PlayerInteractEvent.EntityInteract event) {
        PlayerEntity player = event.getPlayer();
        if (player.level.isClientSide || event.getHand() != Hand.MAIN_HAND) return;
        String id = String.valueOf(event.getTarget().getType().getRegistryName());
        if (!matches(player, "TALK", id)) return;
        player.displayClientMessage(new StringTextComponent("§b")
                .append(event.getTarget().getDisplayName())
                .append(": Рад тебя видеть. Вот что нужно сделать дальше."), false);
        progress(player);
        event.setCanceled(true);
    }

    @SubscribeEvent
    public static void onTick(TickEvent.PlayerTickEvent event) {
        PlayerEntity player = event.player;
        if (event.phase != TickEvent.Phase.END || player.level.isClientSide || player.tickCount % 20 != 0) return;
        String[] q = current(player);
        if (q == null || !q[0].equals("ITEM")) return;
        for (ItemStack stack : player.inventory.items) {
            if (!stack.isEmpty() && String.valueOf(stack.getItem().getRegistryName()).equals(q[1])) {
                stack.shrink(1);
                progress(player);
                return;
            }
        }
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
