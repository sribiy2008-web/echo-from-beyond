package com.pixxxar.echofrombeyond.registry;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import com.pixxxar.echofrombeyond.entity.TheEchoEntity;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITIES, EchoFromBeyond.MODID);
    public static final RegistryObject<EntityType<TheEchoEntity>> THE_ECHO = ENTITIES.register("the_echo", () -> EntityType.Builder.create(TheEchoEntity::new, EntityClassification.MONSTER).size(0.65F, 2.8F).trackingRange(48).updateInterval(3).build("the_echo"));
}
