package com.guest.mod;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = GuestMod.ID)
public class Events {
    // The Visitor comes at night, at most once in 7 days
    @SubscribeEvent
    public static void tick(TickEvent.ServerTickEvent e) {
        if (e.phase != TickEvent.Phase.END || e.getServer().getTickCount() % 200 != 0) return;
        ServerLevel level = e.getServer().overworld();
        long day = level.getDayTime() / 24000;
        long time = level.getDayTime() % 24000;
        if (time < 14000 || time > 22000 || level.getDifficulty() == Difficulty.PEACEFUL || level.players().isEmpty()) return;
        VisitData data = level.getDataStorage().computeIfAbsent(VisitData.FACTORY, "guest_visits");
        if (day - data.lastDay < 7) return;
        var p = level.players().get(level.random.nextInt(level.players().size()));
        if (p.isSpectator()) return;
        double angle = level.random.nextDouble() * Math.PI * 2;
        BlockPos pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
                p.blockPosition().offset((int) (Math.cos(angle) * 24), 0, (int) (Math.sin(angle) * 24)));
        if (GuestMod.GUEST.get().spawn(level, pos, MobSpawnType.EVENT) != null) {
            data.lastDay = day;
            data.setDirty();
        }
    }

    @SubscribeEvent
    public static void login(PlayerEvent.PlayerLoggedInEvent e) { HeartItem.apply(e.getEntity()); }

    @SubscribeEvent
    public static void respawn(PlayerEvent.PlayerRespawnEvent e) { HeartItem.apply(e.getEntity()); }
}
