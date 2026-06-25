package com.pixxxar.echofrombeyond.client.overlay;

import com.mojang.blaze3d.matrix.MatrixStack;
import com.pixxxar.echofrombeyond.network.ClientEffectPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.AbstractGui;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

@OnlyIn(Dist.CLIENT)
public class EchoOverlay {
    private static int ticksLeft = 0;
    private static ClientEffectPacket.Type active = ClientEffectPacket.Type.GLITCH;
    public static void start(ClientEffectPacket.Type type, int ticks) { active = type; ticksLeft = Math.max(ticksLeft, ticks); }
    @SubscribeEvent public void tick(TickEvent.ClientTickEvent e) { if (e.phase == TickEvent.Phase.END && ticksLeft > 0) ticksLeft--; }
    @SubscribeEvent public void render(RenderGameOverlayEvent.Post e) {
        if (ticksLeft <= 0 || e.getType() != RenderGameOverlayEvent.ElementType.ALL) return;
        Minecraft mc = Minecraft.getInstance();
        MatrixStack ms = e.getMatrixStack();
        int w = mc.getMainWindow().getScaledWidth(); int h = mc.getMainWindow().getScaledHeight();
        int alpha = Math.min(180, 40 + ticksLeft * 2);
        if (active == ClientEffectPacket.Type.DARKNESS) AbstractGui.fill(ms, 0, 0, w, h, (alpha << 24));
        else if (active == ClientEffectPacket.Type.VHS) {
            for (int y = 0; y < h; y += 4) AbstractGui.fill(ms, 0, y, w, y + 1, 0x55000000);
            mc.fontRenderer.drawStringWithShadow(ms, "REC 00:00:?", 8, 8, 0xAAAAAA);
        } else if (active == ClientEffectPacket.Type.WATCHED) {
            mc.fontRenderer.drawStringWithShadow(ms, new StringTextComponent("You are being watched.").getString(), w / 2f - 45, h / 2f + 20, 0xAA0000);
        } else {
            AbstractGui.fill(ms, 0, 0, w, h, 0x2200FFFF);
            for (int i = 0; i < 8; i++) AbstractGui.fill(ms, (i * 43 + ticksLeft * 5) % w, 0, ((i * 43 + ticksLeft * 5) % w) + 2, h, 0x55FF00FF);
        }
    }
}
