package com.pixxxar.echofrombeyond.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.pixxxar.echofrombeyond.config.EchoConfig;
import com.pixxxar.echofrombeyond.system.AnomalyManager;
import com.pixxxar.echofrombeyond.system.PlayerProgressManager;
import com.pixxxar.echofrombeyond.world.EchoStructurePlacer;
import net.minecraft.command.CommandSource;
import net.minecraft.command.Commands;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;

public class EchoCommands {
    public static void register(CommandDispatcher<CommandSource> d) {
        d.register(Commands.literal("echo")
            .then(Commands.literal("start").executes(ctx -> { ServerPlayerEntity p = ctx.getSource().asPlayer(); PlayerProgressManager.start(p); msg(p, "ARG started. The Echo has noticed you."); return 1; }))
            .then(Commands.literal("reset").executes(ctx -> { ServerPlayerEntity p = ctx.getSource().asPlayer(); PlayerProgressManager.reset(p); msg(p, "Echo progress reset."); return 1; }))
            .then(Commands.literal("stage").requires(s -> s.hasPermissionLevel(2)).then(Commands.argument("number", IntegerArgumentType.integer(0, 6)).executes(ctx -> { ServerPlayerEntity p = ctx.getSource().asPlayer(); PlayerProgressManager.setStage(p, IntegerArgumentType.getInteger(ctx, "number")); msg(p, "Stage set."); return 1; })))
            .then(Commands.literal("summon").requires(s -> s.hasPermissionLevel(2)).executes(ctx -> { AnomalyManager.spawnEchoBehind(ctx.getSource().asPlayer(), true); return 1; }))
            .then(Commands.literal("anomaly").requires(s -> s.hasPermissionLevel(2)).executes(ctx -> { AnomalyManager.triggerRandom(ctx.getSource().asPlayer()); return 1; }))
            .then(Commands.literal("final_crash").requires(s -> s.hasPermissionLevel(2)).executes(ctx -> { AnomalyManager.finalFakeCrash(ctx.getSource().asPlayer()); return 1; }))
            .then(Commands.literal("debug_crash").requires(s -> s.hasPermissionLevel(2)).executes(ctx -> {
                if (!EchoConfig.ENABLE_DEBUG_CRASH_COMMAND.get()) { ctx.getSource().sendFeedback(new StringTextComponent("enableDebugCrashCommand=false. Enable it manually in config to test a controlled real crash."), true); return 0; }
                // WARNING: Developer-only controlled crash test. It is disabled by default and never used by random ARG events.
                throw new RuntimeException("EchoFromBeyond controlled debug crash: The Echo was watching.");
            }))
        );
    }
    private static void msg(ServerPlayerEntity p, String s) { p.sendMessage(new StringTextComponent(s).mergeStyle(TextFormatting.DARK_PURPLE), p.getUniqueID()); }
}
