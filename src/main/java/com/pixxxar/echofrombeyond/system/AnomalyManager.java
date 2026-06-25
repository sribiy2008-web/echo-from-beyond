package com.pixxxar.echofrombeyond.system;

import com.pixxxar.echofrombeyond.config.EchoConfig;
import com.pixxxar.echofrombeyond.entity.TheEchoEntity;
import com.pixxxar.echofrombeyond.network.ClientEffectPacket;
import com.pixxxar.echofrombeyond.network.EchoNetwork;
import com.pixxxar.echofrombeyond.registry.ModBlocks;
import com.pixxxar.echofrombeyond.registry.ModEntities;
import com.pixxxar.echofrombeyond.registry.ModItems;
import com.pixxxar.echofrombeyond.world.EchoStructurePlacer;
import net.minecraft.block.Blocks;
import net.minecraft.block.StandingSignBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.tileentity.SignTileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;

public class AnomalyManager {
    private static final Random R = new Random();
    private static final String[] MSG = {"Do not look behind you.", "world corruption detected", "The Echo is not a mob.", "Your footsteps are delayed.", "Signal found: 7 / 12 / 5"};

    public static void randomTick(ServerPlayerEntity player) {
        if (player.world.isDaytime() && R.nextDouble() > 0.15D) return;
        if (R.nextDouble() < EchoConfig.ANOMALY_CHANCE.get()) triggerRandom(player);
        if (R.nextDouble() < EchoConfig.ECHO_SPAWN_CHANCE.get()) spawnEchoBehind(player, true);
    }

    public static void triggerRandom(ServerPlayerEntity player) {
        int pick = R.nextInt(9);
        switch (pick) {
            case 0: chat(player, MSG[R.nextInt(MSG.length)], TextFormatting.DARK_RED); break;
            case 1: EchoNetwork.sendEffect(player, ClientEffectPacket.Type.DARKNESS, 45); break;
            case 2: player.world.playSound(null, player.getPosition(), SoundEvents.ENTITY_ENDERMAN_STARE, SoundCategory.AMBIENT, 0.7f, 0.55f); break;
            case 3: placeSign(player); break;
            case 4: if (EchoConfig.ENABLE_FAKE_SYSTEM_MESSAGES.get()) chat(player, "[SYSTEM] world corruption detected near player_camera", TextFormatting.GRAY); break;
            case 5: ((ServerWorld)player.world).getWorldInfo().setRaining(true); ((ServerWorld)player.world).getWorldInfo().setThundering(true); break;
            case 6: EchoStructurePlacer.placeWorldError((ServerWorld)player.world, player.getPosition().add(R.nextInt(12)-6, -1, R.nextInt(12)-6)); break;
            case 7: EchoNetwork.sendEffect(player, ClientEffectPacket.Type.WATCHED, 80); break;
            default: maybeFakeCrash(player); break;
        }
    }

    public static void spawnEchoBehind(ServerPlayerEntity player, boolean screenshotFirst) {
        ServerWorld world = (ServerWorld) player.world;
        Vector3d look = player.getLookVec().normalize();
        BlockPos pos = new BlockPos(player.getPosX() - look.x * 8, player.getPosY(), player.getPosZ() - look.z * 8);
        pos = world.getHeight(net.minecraft.world.gen.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, pos);
        TheEchoEntity echo = ModEntities.THE_ECHO.get().create(world);
        if (echo != null) {
            echo.setPosition(pos.getX()+0.5, pos.getY(), pos.getZ()+0.5);
            world.addEntity(echo);
            if (screenshotFirst) EchoNetwork.requestScreenshot(player, R.nextBoolean() ? "It was behind you." : "I captured what you refused to see.");
        }
    }

    public static void placeSign(ServerPlayerEntity player) {
        ServerWorld w = (ServerWorld) player.world;
        BlockPos p = player.getPosition().add(R.nextInt(7)-3, 0, R.nextInt(7)-3);
        p = w.getHeight(net.minecraft.world.gen.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, p).up();
        w.setBlockState(p, Blocks.OAK_SIGN.getDefaultState(), 3);
        if (w.getTileEntity(p) instanceof SignTileEntity) {
            SignTileEntity sign = (SignTileEntity) w.getTileEntity(p);
            sign.setText(0, new StringTextComponent("DO NOT"));
            sign.setText(1, new StringTextComponent("LOOK"));
            sign.setText(2, new StringTextComponent("BEHIND"));
            sign.setText(3, new StringTextComponent("YOU"));
            sign.markDirty();
        }
    }

    public static void maybeFakeCrash(ServerPlayerEntity player) {
        if (!EchoConfig.ENABLE_FAKE_CRASHES.get()) return;
        if (EchoConfig.FAKE_CRASH_ONLY_AT_NIGHT.get() && player.world.isDaytime()) return;
        if (R.nextDouble() <= EchoConfig.FAKE_CRASH_CHANCE.get()) {
            EchoNetwork.sendEffect(player, ClientEffectPacket.Type.GLITCH, 80);
            String name = EchoReportWriter.writeReport(player, false);
            EchoNetwork.fakeCrash(player, name);
            placeSign(player);
        }
    }
    public static void finalFakeCrash(ServerPlayerEntity player) { String name = EchoReportWriter.writeReport(player, true); EchoNetwork.fakeCrash(player, name); }
    private static void chat(ServerPlayerEntity p, String msg, TextFormatting color) { p.sendMessage(new StringTextComponent(msg).mergeStyle(color), p.getUniqueID()); }
}
