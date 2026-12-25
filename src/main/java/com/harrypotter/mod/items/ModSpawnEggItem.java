package com.harrypotter.mod.items;

import net.minecraft.entity.EntityType;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.nbt.CompoundNBT;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public class ModSpawnEggItem extends SpawnEggItem {
    private final Supplier<? extends EntityType<?>> type;

    public ModSpawnEggItem(Supplier<? extends EntityType<?>> type, int primary, int secondary, Properties props) {
        super(null, primary, secondary, props);
        this.type = type;
    }

    @Override
    public EntityType<?> getType(@Nullable CompoundNBT nbt) {
        if (nbt != null && nbt.contains("EntityTag", 10)) {
            CompoundNBT tag = nbt.getCompound("EntityTag");
            if (tag.contains("id", 8)) {
                return EntityType.byString(tag.getString("id")).orElse(type.get());
            }
        }
        return type.get();
    }
}
