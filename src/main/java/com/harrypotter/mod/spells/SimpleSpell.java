package com.harrypotter.mod.spells;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DoorBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;

public class SimpleSpell extends Spell {
    public interface Effect {
        boolean apply(ServerWorld w, PlayerEntity p, float k);
    }

    private final String description;
    private final Effect effect;

    private SimpleSpell(String id, String name, SpellType type, String description, Effect effect) {
        super(id, name, 30, 0, type);
        this.description = description;
        this.effect = effect;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public boolean cast(World world, PlayerEntity player, ItemStack wand, float power) {
        return effect.apply((ServerWorld) world, player, power);
    }

    private static void add(String id, String name, SpellType type, String description, Effect effect) {
        SpellRegistry.register(new SimpleSpell(id, name, type, description, effect));
    }

    private static LivingEntity target(PlayerEntity p) {
        Vector3d from = p.getEyePosition(1.0F);
        Vector3d reach = p.getLookAngle().scale(16.0D);
        Vector3d to = from.add(reach);
        LivingEntity best = null;
        for (LivingEntity e : p.level.getEntitiesOfClass(LivingEntity.class,
                p.getBoundingBox().expandTowards(reach).inflate(1.0D))) {
            if (e == p || !e.getBoundingBox().inflate(0.3D).clip(from, to).isPresent() || !p.canSee(e)) continue;
            if (best == null || p.distanceToSqr(e) < p.distanceToSqr(best)) best = e;
        }
        return best;
    }

    private static BlockPos block(PlayerEntity p) {
        RayTraceResult hit = p.pick(16.0D, 1.0F, false);
        return hit.getType() == RayTraceResult.Type.BLOCK ? ((BlockRayTraceResult) hit).getBlockPos() : null;
    }

    private static BlockPos face(PlayerEntity p) {
        RayTraceResult hit = p.pick(8.0D, 1.0F, false);
        if (hit.getType() != RayTraceResult.Type.BLOCK) return null;
        BlockRayTraceResult b = (BlockRayTraceResult) hit;
        return b.getBlockPos().relative(b.getDirection());
    }

    public static void registerAll() {
        add("aguamenti", "Агуаменти", Spell.SpellType.CHARM, "Создаёт воду", (w, p, k) -> {
            BlockPos b = face(p); if (b == null || w.dimensionType().ultraWarm() || !w.isEmptyBlock(b)) return false; w.setBlock(b, Blocks.WATER.defaultBlockState(), 3); return true;
        });
        add("locomotor_mortis", "Локомотор Мортис", Spell.SpellType.CURSE, "Связывает ноги цели", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, (int) (160 * k), 5)); return true;
        });
        add("colloportus", "Коллопортус", Spell.SpellType.CHARM, "Запирает (закрывает) дверь", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; BlockState s = w.getBlockState(b); if (!(s.getBlock() instanceof DoorBlock)) return false; w.setBlock(b, s.setValue(DoorBlock.OPEN, false), 10); return true;
        });
        add("flagrate", "Флаграте", Spell.SpellType.CHARM, "Огненная отметка на блоке", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; w.sendParticles(ParticleTypes.FLAME, b.getX() + 0.5D, b.getY() + 1.2D, b.getZ() + 0.5D, 60, 0.3D, 0.3D, 0.3D, 0.0D); return true;
        });
        add("rictusempra", "Риктусемпра", Spell.SpellType.JINX, "Щекотка: цель теряет равновесие", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.CONFUSION, (int) (200 * k), 0)); t.addEffect(new EffectInstance(Effects.WEAKNESS, (int) (120 * k), 0)); return true;
        });
        add("tarantallegra", "Таранталлегра", Spell.SpellType.JINX, "Цель пускается в пляс", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.JUMP, (int) (120 * k), 3)); t.addEffect(new EffectInstance(Effects.CONFUSION, (int) (120 * k), 0)); return true;
        });
        add("serpensortia", "Серпенсортиа", Spell.SpellType.DARK, "Призывает ядовитую тварь", (w, p, k) -> {
            EntityType.CAVE_SPIDER.spawn(w, null, null, p.blockPosition().relative(p.getDirection(), 3), SpawnReason.MOB_SUMMONED, false, false); return true;
        });
        add("obliviate", "Обливиэйт", Spell.SpellType.CHARM, "Цель забывает о нападении", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; if (t instanceof MobEntity) ((MobEntity) t).setTarget(null); t.setLastHurtByMob(null); return true;
        });
        add("riddikulus", "Риддикулус", Spell.SpellType.CHARM, "Прогоняет страх и отталкивает его", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; p.removeEffect(Effects.BLINDNESS); t.knockback(2.0F, p.getX() - t.getX(), p.getZ() - t.getZ()); t.addEffect(new EffectInstance(Effects.WEAKNESS, (int) (200 * k), 1)); return true;
        });
        add("impervius", "Импервиус", Spell.SpellType.CHARM, "Позволяет дышать под водой", (w, p, k) -> {
            p.addEffect(new EffectInstance(Effects.WATER_BREATHING, (int) (1200 * k), 0)); return true;
        });
        add("ferula", "Ферула", Spell.SpellType.HEALING, "Шина и постепенное лечение", (w, p, k) -> {
            p.addEffect(new EffectInstance(Effects.REGENERATION, (int) (200 * k), 0)); return true;
        });
        add("aresto_momentum", "Арресто Моментум", Spell.SpellType.CHARM, "Мягкое падение", (w, p, k) -> {
            p.addEffect(new EffectInstance(Effects.SLOW_FALLING, (int) (300 * k), 0)); return true;
        });
        add("point_me", "Укажи мне", Spell.SpellType.UTILITY, "Показывает, где север", (w, p, k) -> {
            p.displayClientMessage(new StringTextComponent("Север там, где координата Z уменьшается. Вы смотрите: " + p.getDirection().getName()), true); return true;
        });
        add("depulso", "Депульсо", Spell.SpellType.CHARM, "Отбрасывает цель", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.knockback(3.0F, p.getX() - t.getX(), p.getZ() - t.getZ()); t.hurtMarked = true; return true;
        });
        add("impedimenta", "Импедимента", Spell.SpellType.JINX, "Замедляет цель", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, (int) (200 * k), 3)); return true;
        });
        add("reducto", "Редукто", Spell.SpellType.CURSE, "Разрушает блок", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; float h = w.getBlockState(b).getDestroySpeed(w, b); if (h < 0 || h > 30) return false; w.destroyBlock(b, true); return true;
        });
        add("sonorus", "Сонорус", Spell.SpellType.CHARM, "Подсвечивает вас и пугает тишину", (w, p, k) -> {
            p.addEffect(new EffectInstance(Effects.GLOWING, (int) (200 * k), 0)); return true;
        });
        add("orchideous", "Орхидеус", Spell.SpellType.CHARM, "Выращивает цветы на траве", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; if (!w.getBlockState(b).is(Blocks.GRASS_BLOCK) || !w.isEmptyBlock(b.above())) return false; w.setBlock(b.above(), Blocks.POPPY.defaultBlockState(), 3); return true;
        });
        add("avis", "Авис", Spell.SpellType.CHARM, "Выпускает птицу", (w, p, k) -> {
            EntityType.PARROT.spawn(w, null, null, p.blockPosition().above(2), SpawnReason.MOB_SUMMONED, false, false); return true;
        });
        add("silencio", "Силенцио", Spell.SpellType.CHARM, "Ослабляет цель", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.WEAKNESS, (int) (240 * k), 2)); return true;
        });
        add("evanesco", "Эванеско", Spell.SpellType.TRANSFIGURATION, "Исчезает блок без остатка", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; float h = w.getBlockState(b).getDestroySpeed(w, b); if (h < 0 || h > 5) return false; w.removeBlock(b, false); return true;
        });
        add("episkey", "Эпискей", Spell.SpellType.HEALING, "Лечит раны", (w, p, k) -> {
            if (p.getHealth() >= p.getMaxHealth()) return false; p.heal(6.0F * k); p.removeEffect(Effects.POISON); return true;
        });
        add("relashio", "Релашио", Spell.SpellType.CHARM, "Заставляет отпустить вас", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.stopRiding(); t.ejectPassengers(); t.knockback(1.5F, p.getX() - t.getX(), p.getZ() - t.getZ()); return true;
        });
        add("mobiliarbus", "Мобилиарбус", Spell.SpellType.CHARM, "Приподнимает цель", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.LEVITATION, (int) (40 * k), 0)); return true;
        });
        add("confundo", "Конфундус", Spell.SpellType.CHARM, "Путает моба", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.CONFUSION, (int) (200 * k), 0)); if (t instanceof MobEntity) ((MobEntity) t).setTarget(null); return true;
        });
        add("glacius", "Глациус", Spell.SpellType.CHARM, "Замораживает цель", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.clearFire(); t.addEffect(new EffectInstance(Effects.MOVEMENT_SLOWDOWN, (int) (120 * k), 6)); t.hurt(DamageSource.indirectMagic(p, p), 2.0F * k); return true;
        });
        add("muffliato", "Муффлиато", Spell.SpellType.CHARM, "Мобы рядом теряют вас из виду", (w, p, k) -> {
            for (MobEntity m : w.getEntitiesOfClass(MobEntity.class, p.getBoundingBox().inflate(12.0D))) m.setTarget(null); return true;
        });
        add("langlock", "Ленглок", Spell.SpellType.JINX, "Склеивает язык: цель слабеет", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.addEffect(new EffectInstance(Effects.WEAKNESS, (int) (160 * k), 3)); return true;
        });
        add("vulnera_sanentur", "Вулнера Санентур", Spell.SpellType.HEALING, "Полностью исцеляет", (w, p, k) -> {
            if (p.getHealth() >= p.getMaxHealth()) return false; p.setHealth(p.getMaxHealth()); p.removeEffect(Effects.WITHER); return true;
        });
        add("anapneo", "Анапнео", Spell.SpellType.HEALING, "Восстанавливает дыхание", (w, p, k) -> {
            p.setAirSupply(p.getMaxAirSupply()); return true;
        });
        add("geminio", "Геминио", Spell.SpellType.CURSE, "Удваивает предмет в левой руке", (w, p, k) -> {
            ItemStack s = p.getOffhandItem(); if (s.isEmpty() || s.getMaxStackSize() == 1) return false; ItemStack copy = s.copy(); copy.setCount(1); p.spawnAtLocation(copy); return true;
        });
        add("apparate", "Аппарация", Spell.SpellType.UTILITY, "Переносит туда, куда вы смотрите", (w, p, k) -> {
            BlockPos b = block(p); if (b == null) return false; BlockPos up = b.above(); if (!w.isEmptyBlock(up) || !w.isEmptyBlock(up.above())) return false; p.teleportTo(up.getX() + 0.5D, up.getY(), up.getZ() + 0.5D); return true;
        });
        add("ascendio", "Асцендио", Spell.SpellType.CHARM, "Подбрасывает вас вверх", (w, p, k) -> {
            p.push(0.0D, 1.4D, 0.0D); p.hurtMarked = true; p.addEffect(new EffectInstance(Effects.SLOW_FALLING, 100)); return true;
        });
        add("confringo", "Конфринго", Spell.SpellType.CURSE, "Огненный взрыв без разрушений", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; t.setSecondsOnFire(6); t.hurt(DamageSource.indirectMagic(p, p), 7.0F * k); return true;
        });
        add("expulso", "Экспульсо", Spell.SpellType.CURSE, "Взрывная волна вокруг цели", (w, p, k) -> {
            LivingEntity t = target(p); if (t == null) return false; for (LivingEntity m : w.getEntitiesOfClass(LivingEntity.class, t.getBoundingBox().inflate(3.0D))) if (m != p) { m.hurt(DamageSource.indirectMagic(p, p), 6.0F * k); m.knockback(1.5F, p.getX() - m.getX(), p.getZ() - m.getZ()); } return true;
        });
        add("protego_totalum", "Протего Тоталум", Spell.SpellType.CHARM, "Сильная защита", (w, p, k) -> {
            p.addEffect(new EffectInstance(Effects.ABSORPTION, (int) (600 * k), 3)); p.addEffect(new EffectInstance(Effects.DAMAGE_RESISTANCE, (int) (300 * k), 1)); return true;
        });
        add("cave_inimicum", "Каве Инимикум", Spell.SpellType.CHARM, "Выдаёт врагов поблизости", (w, p, k) -> {
            for (MobEntity m : w.getEntitiesOfClass(MobEntity.class, p.getBoundingBox().inflate(32.0D))) if (m instanceof IMob) m.addEffect(new EffectInstance(Effects.GLOWING, 300)); return true;
        });
        add("meteolojinx", "Метеолоджинкс", Spell.SpellType.JINX, "Вызывает дождь", (w, p, k) -> {
            w.setWeatherParameters(0, 6000, true, false); return true;
        });
    }
}
