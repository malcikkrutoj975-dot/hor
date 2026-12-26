package com.guest.mod;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.saveddata.SavedData;

public class VisitData extends SavedData {
    public long lastDay = 0;
    public boolean maskDropped = false;

    public static final SavedData.Factory<VisitData> FACTORY = new SavedData.Factory<>(VisitData::new, VisitData::load, null);

    static VisitData load(CompoundTag tag, HolderLookup.Provider p) {
        VisitData d = new VisitData();
        d.lastDay = tag.getLong("lastDay");
        d.maskDropped = tag.getBoolean("mask");
        return d;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider p) {
        tag.putLong("lastDay", lastDay);
        tag.putBoolean("mask", maskDropped);
        return tag;
    }
}
