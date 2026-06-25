package com.pixxxar.echofrombeyond.system;

import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.loading.FMLPaths;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class EchoReportWriter {
    public static String writeReport(ServerPlayerEntity player, boolean fin) {
        File dir = new File(FMLPaths.GAMEDIR.get().toFile(), "echo_reports"); if (!dir.exists()) dir.mkdirs();
        String name = fin ? "final_echo_report.txt" : "echo_crash_" + System.currentTimeMillis() + ".txt";
        File f = new File(dir, name);
        BlockPos p = player.getPosition();
        int stage = PlayerProgressManager.getStage(player);
        try (FileWriter w = new FileWriter(f)) {
            w.write("== Echo From Beyond fake crash report ==\n");
            w.write("Time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "\n");
            w.write("Player: " + player.getName().getString() + "\n");
            w.write("World: " + player.world.getDimensionKey().getLocation() + "\n");
            w.write("Last event coordinates: X=" + p.getX() + " Y=" + p.getY() + " Z=" + p.getZ() + "\n");
            w.write("ARG stage: " + stage + "\n\n");
            w.write("The Echo was watching.\nCamera entity mismatch.\nUnknown observer detected.\nDo not trust the player log.\n");
            w.write("Cipher: " + cipher(stage) + "\n");
            if (fin) w.write("GOOD ENDING HINT: Bring the Old Key to the Echo Altar at midnight. Do not look at The Echo before the altar answers.\n");
        } catch (IOException ignored) {}
        return name;
    }
    private static String cipher(int stage) { String src = "LOOK BEHIND THE STATIC"; int shift = 1 + new Random().nextInt(5) + stage; StringBuilder sb = new StringBuilder(); for(char c: src.toCharArray()) sb.append(c==' ' ? '/' : (char)('A' + (c - 'A' + shift) % 26)); return sb.toString(); }
}
