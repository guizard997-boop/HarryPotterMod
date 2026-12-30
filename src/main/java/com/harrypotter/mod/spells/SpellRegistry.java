package com.harrypotter.mod.spells;

import com.harrypotter.mod.spells.impl.*;

import java.util.HashMap;
import java.util.Map;

public class SpellRegistry {

    private static final Map<String, Spell> SPELLS = new HashMap<>();

    static {
        // === Базовые утилиты ===
        register(new LumosSpell());
        register(new NoxSpell());
        register(new AccioSpell());
        register(new AlohomoraSpell());
        register(new WingardiumLeviosaSpell());
        register(new ReparoSpell());
        register(new FiniteIncantatemSpell());
        register(new HomenumRevelioSpell());

        // === Боевые ===
        register(new ExpelliarmusSpell());
        register(new StupefySpell());
        register(new PetrificusTotalusSpell());
        register(new ProtegoSpell());
        register(new IncendioSpell());
        register(new BombardaSpell());
        register(new DiffindoSpell());
        register(new IncarcerousSpell());
        register(new LevicorpusSpell());

        // === Тёмные ===
        register(new AvadaKedavraSpell());
        register(new CrucioSpell());
        register(new ImperioSpell());
        register(new SectumsempraSpell());

        SimpleSpell.registerAll();

        // === Особые ===
        register(new ExpectoPatronumSpell());
    }


    public static void register(Spell spell) {
        SPELLS.put(spell.getId(), spell);
    }

    public static Spell getSpell(String id) {
        return SPELLS.get(id);
    }

    public static Map<String, Spell> getAllSpells() {
        return SPELLS;
    }
}
