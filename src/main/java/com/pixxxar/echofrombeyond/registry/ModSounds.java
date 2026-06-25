package com.pixxxar.echofrombeyond.registry;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, EchoFromBeyond.MODID);
    public static final RegistryObject<SoundEvent> WHISPER = reg("whisper");
    public static final RegistryObject<SoundEvent> DISTANT_STEP = reg("distant_step");
    public static final RegistryObject<SoundEvent> GLITCH = reg("glitch");
    public static final RegistryObject<SoundEvent> ECHO_SCREAM = reg("echo_scream");
    public static final RegistryObject<SoundEvent> STATIC_NOISE = reg("static_noise");
    private static RegistryObject<SoundEvent> reg(String name) { return SOUNDS.register(name, () -> new SoundEvent(new ResourceLocation(EchoFromBeyond.MODID, name))); }
}
