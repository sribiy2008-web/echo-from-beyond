package com.pixxxar.echofrombeyond.event;

import com.pixxxar.echofrombeyond.system.AnomalyManager;
import com.pixxxar.echofrombeyond.system.PlayerProgressManager;
import com.pixxxar.echofrombeyond.world.EchoStructurePlacer;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CommonEvents {
    @SubscribeEvent
    public void playerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.player instanceof ServerPlayerEntity) {
            ServerPlayerEntity p = (ServerPlayerEntity) event.player;
            if (PlayerProgressManager.getStage(p) > 0) AnomalyManager.randomTick(p);
        }
    }
    @SubscribeEvent
    public void login(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getPlayer() instanceof ServerPlayerEntity && PlayerProgressManager.getStage(event.getPlayer()) == 0) {
            event.getPlayer().sendMessage(new net.minecraft.util.text.StringTextComponent("The world feels quieter than it should. Use /echo start."), event.getPlayer().getUniqueID());
        }
    }
}
