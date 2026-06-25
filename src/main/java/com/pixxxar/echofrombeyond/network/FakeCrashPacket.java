package com.pixxxar.echofrombeyond.network;

import com.pixxxar.echofrombeyond.client.screen.FakeCrashScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import java.util.function.Supplier;

public class FakeCrashPacket {
    public final String reportName;
    public FakeCrashPacket(String reportName) { this.reportName = reportName; }
    public static void encode(FakeCrashPacket msg, PacketBuffer buf) { buf.writeString(msg.reportName, 128); }
    public static FakeCrashPacket decode(PacketBuffer buf) { return new FakeCrashPacket(buf.readString(128)); }
    public static void handle(FakeCrashPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> Minecraft.getInstance().displayGuiScreen(new FakeCrashScreen(msg.reportName)));
        ctx.get().setPacketHandled(true);
    }
}
