package com.pixxxar.echofrombeyond.client;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ScreenShotHelper;
import net.minecraft.util.text.StringTextComponent;
import java.io.File;

public class ClientScreenshotHelper {
    public static void captureEchoScreenshot(String chatMessage) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getFramebuffer() == null) return;
        File dir = new File(mc.gameDir, "echo_screenshots");
        if (!dir.exists()) dir.mkdirs();
        ScreenShotHelper.saveScreenshot(dir, mc.getMainWindow().getFramebufferWidth(), mc.getMainWindow().getFramebufferHeight(), mc.getFramebuffer(), text -> {
            if (mc.player != null) mc.player.sendMessage(new StringTextComponent(chatMessage + " Look in echo_screenshots."), mc.player.getUniqueID());
        });
    }
}
