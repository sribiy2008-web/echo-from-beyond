package com.pixxxar.echofrombeyond.client;

import com.pixxxar.echofrombeyond.client.overlay.EchoOverlay;
import com.pixxxar.echofrombeyond.client.render.TheEchoRenderer;
import com.pixxxar.echofrombeyond.entity.TheEchoEntity;
import com.pixxxar.echofrombeyond.registry.ModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.common.Mod;
import com.pixxxar.echofrombeyond.EchoFromBeyond;

@OnlyIn(Dist.CLIENT)
public class ClientSetup {
    public static void init() {
        RenderingRegistry.registerEntityRenderingHandler(ModEntities.THE_ECHO.get(), TheEchoRenderer::new);
        MinecraftForge.EVENT_BUS.register(new EchoOverlay());
    }
}
