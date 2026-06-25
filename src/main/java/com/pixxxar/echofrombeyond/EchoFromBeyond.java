package com.pixxxar.echofrombeyond;

import com.pixxxar.echofrombeyond.client.ClientSetup;
import com.pixxxar.echofrombeyond.command.EchoCommands;
import com.pixxxar.echofrombeyond.config.EchoConfig;
import com.pixxxar.echofrombeyond.event.CommonEvents;
import com.pixxxar.echofrombeyond.network.EchoNetwork;
import com.pixxxar.echofrombeyond.registry.ModBlocks;
import com.pixxxar.echofrombeyond.registry.ModEntities;
import com.pixxxar.echofrombeyond.registry.ModItems;
import com.pixxxar.echofrombeyond.registry.ModSounds;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import com.pixxxar.echofrombeyond.entity.TheEchoEntity;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(EchoFromBeyond.MODID)
public class EchoFromBeyond {
    public static final String MODID = "echofrombeyond";

    public EchoFromBeyond() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModSounds.SOUNDS.register(modBus);
        modBus.addListener(this::commonSetup);
        modBus.addListener(this::clientSetup);
        modBus.addListener(this::entityAttributes);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, EchoConfig.SPEC, "echofrombeyond-common.toml");
        MinecraftForge.EVENT_BUS.register(new CommonEvents());
        MinecraftForge.EVENT_BUS.addListener(this::registerCommands);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(EchoNetwork::register);
    }

    private void clientSetup(FMLClientSetupEvent event) {
        ClientSetup.init();
    }

    private void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.THE_ECHO.get(), TheEchoEntity.createAttributes().create());
    }

    private void registerCommands(RegisterCommandsEvent event) {
        EchoCommands.register(event.getDispatcher());
    }
}
