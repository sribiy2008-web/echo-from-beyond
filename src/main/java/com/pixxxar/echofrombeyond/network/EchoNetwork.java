package com.pixxxar.echofrombeyond.network;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import com.pixxxar.echofrombeyond.config.EchoConfig;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkDirection;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

public class EchoNetwork {
    private static final String PROTOCOL = "1";
    public static SimpleChannel CHANNEL;
    public static void register() {
        CHANNEL = NetworkRegistry.newSimpleChannel(new ResourceLocation(EchoFromBeyond.MODID, "main"), () -> PROTOCOL, PROTOCOL::equals, PROTOCOL::equals);
        int id = 0;
        CHANNEL.messageBuilder(ClientEffectPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT).encoder(ClientEffectPacket::encode).decoder(ClientEffectPacket::decode).consumer(ClientEffectPacket::handle).add();
        CHANNEL.messageBuilder(ScreenshotRequestPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT).encoder(ScreenshotRequestPacket::encode).decoder(ScreenshotRequestPacket::decode).consumer(ScreenshotRequestPacket::handle).add();
        CHANNEL.messageBuilder(FakeCrashPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT).encoder(FakeCrashPacket::encode).decoder(FakeCrashPacket::decode).consumer(FakeCrashPacket::handle).add();
    }
    public static void sendEffect(ServerPlayerEntity player, ClientEffectPacket.Type type, int ticks) { CHANNEL.sendTo(new ClientEffectPacket(type, ticks), player.connection.netManager, NetworkDirection.PLAY_TO_CLIENT); }
    public static void requestScreenshot(ServerPlayerEntity player, String msg) { if (EchoConfig.ENABLE_ECHO_SCREENSHOTS.get() && Math.random() <= EchoConfig.SCREENSHOT_CHANCE.get()) CHANNEL.sendTo(new ScreenshotRequestPacket(msg), player.connection.netManager, NetworkDirection.PLAY_TO_CLIENT); }
    public static void fakeCrash(ServerPlayerEntity player, String report) { if (EchoConfig.ENABLE_FAKE_CRASHES.get()) CHANNEL.sendTo(new FakeCrashPacket(report), player.connection.netManager, NetworkDirection.PLAY_TO_CLIENT); }
}
