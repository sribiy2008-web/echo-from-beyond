package com.pixxxar.echofrombeyond.network;

import com.pixxxar.echofrombeyond.client.overlay.EchoOverlay;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.network.NetworkEvent;
import java.util.function.Supplier;

public class ClientEffectPacket {
    public enum Type { GLITCH, DARKNESS, VHS, WATCHED }
    public final Type type; public final int ticks;
    public ClientEffectPacket(Type type, int ticks) { this.type = type; this.ticks = ticks; }
    public static void encode(ClientEffectPacket msg, PacketBuffer buf) { buf.writeEnumValue(msg.type); buf.writeInt(msg.ticks); }
    public static ClientEffectPacket decode(PacketBuffer buf) { return new ClientEffectPacket(buf.readEnumValue(Type.class), buf.readInt()); }
    public static void handle(ClientEffectPacket msg, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> EchoOverlay.start(msg.type, msg.ticks));
        ctx.get().setPacketHandled(true);
    }
}
