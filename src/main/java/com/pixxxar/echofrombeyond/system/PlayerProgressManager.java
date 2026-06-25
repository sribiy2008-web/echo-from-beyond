package com.pixxxar.echofrombeyond.system;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.CompoundNBT;

public class PlayerProgressManager {
    private static CompoundNBT tag(PlayerEntity p) { return p.getPersistentData().getCompound(PlayerEntity.PERSISTED_NBT_TAG); }
    private static void save(PlayerEntity p, CompoundNBT t) { p.getPersistentData().put(PlayerEntity.PERSISTED_NBT_TAG, t); }
    public static int getStage(PlayerEntity p) { return tag(p).getInt("EchoStage"); }
    public static void setStage(PlayerEntity p, int s) { CompoundNBT t = tag(p); t.putInt("EchoStage", s); save(p, t); }
    public static void reset(PlayerEntity p) { CompoundNBT t = tag(p); t.remove("EchoStage"); t.remove("EchoEnding"); save(p, t); }
    public static void start(PlayerEntity p) { setStage(p, 1); }
    public static String getEnding(PlayerEntity p) { return tag(p).getString("EchoEnding"); }
    public static void setEnding(PlayerEntity p, String ending) { CompoundNBT t = tag(p); t.putString("EchoEnding", ending); save(p, t); }
}
