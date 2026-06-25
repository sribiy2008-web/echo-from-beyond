package com.pixxxar.echofrombeyond.client.render;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import com.pixxxar.echofrombeyond.entity.TheEchoEntity;
import net.minecraft.client.renderer.entity.BipedRenderer;
import net.minecraft.client.renderer.entity.EntityRendererManager;
import net.minecraft.client.renderer.entity.model.BipedModel;
import net.minecraft.util.ResourceLocation;

public class TheEchoRenderer extends BipedRenderer<TheEchoEntity, BipedModel<TheEchoEntity>> {
    private static final ResourceLocation TEX = new ResourceLocation(EchoFromBeyond.MODID, "textures/entity/the_echo.png");
    public TheEchoRenderer(EntityRendererManager mgr) { super(mgr, new BipedModel<>(0.0F), 0.65F); }
    @Override public ResourceLocation getEntityTexture(TheEchoEntity entity) { return TEX; }
}
