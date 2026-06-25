package com.pixxxar.echofrombeyond.network;

import com.pixxxar.echofrombeyond.client.ClientScreenshotHelper;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import java.util.function.Supplier;

public class ScreenshotRequestPacket {
    public final String message;
    public ScreenshotRequestPacket(String message) { this.message = message; }
    public static void encode(ScreenshotRequestPacket msg, PacketBuffer buf) { buf.writeString(msg.message, 256); }
    public static ScreenshotRequestPacket decode(PacketBuffer buf) { return new ScreenshotRequestPacket(buf.readString(256)); }
    public static void handle(ScreenshotRequestPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> ClientScreenshotHelper.captureEchoScreenshot(msg.message));
        ctx.get().setPacketHandled(true);
    }
}
