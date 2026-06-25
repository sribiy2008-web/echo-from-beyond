package com.pixxxar.echofrombeyond.registry;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import com.pixxxar.echofrombeyond.item.DistortedDiaryItem;
import com.pixxxar.echofrombeyond.item.EchoLoreItem;
import com.pixxxar.echofrombeyond.item.SignalCompassItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final ItemGroup ECHO_TAB = new ItemGroup("echofrombeyond") { @Override public ItemStack createIcon() { return new ItemStack(ECHO_FRAGMENT.get()); } };
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, EchoFromBeyond.MODID);
    private static Item.Properties p() { return new Item.Properties().group(ECHO_TAB).maxStackSize(64); }
    public static final RegistryObject<Item> ECHO_FRAGMENT = ITEMS.register("echo_fragment", () -> new EchoLoreItem(p(), "A cold shard of a message that never arrived."));
    public static final RegistryObject<Item> DISTORTED_DIARY = ITEMS.register("distorted_diary", () -> new DistortedDiaryItem(new Item.Properties().group(ECHO_TAB).maxStackSize(1)));
    public static final RegistryObject<Item> BROKEN_TAPE = ITEMS.register("broken_tape", () -> new EchoLoreItem(new Item.Properties().group(ECHO_TAB).maxStackSize(16), "It plays silence backwards."));
    public static final RegistryObject<Item> OLD_KEY = ITEMS.register("old_key", () -> new EchoLoreItem(new Item.Properties().group(ECHO_TAB).maxStackSize(1), "For a door that appears after midnight."));
    public static final RegistryObject<Item> SIGNAL_COMPASS = ITEMS.register("signal_compass", () -> new SignalCompassItem(new Item.Properties().group(ECHO_TAB).maxStackSize(1)));
    public static final RegistryObject<Item> CORRUPTED_STONE_ITEM = ITEMS.register("corrupted_stone", () -> new BlockItem(ModBlocks.CORRUPTED_STONE.get(), p()));
    public static final RegistryObject<Item> ECHO_ALTAR_ITEM = ITEMS.register("echo_altar", () -> new BlockItem(ModBlocks.ECHO_ALTAR.get(), p()));
    public static final RegistryObject<Item> STATIC_BLOCK_ITEM = ITEMS.register("static_block", () -> new BlockItem(ModBlocks.STATIC_BLOCK.get(), p()));
}
