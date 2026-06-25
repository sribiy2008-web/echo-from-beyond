package com.pixxxar.echofrombeyond.registry;

import com.pixxxar.echofrombeyond.EchoFromBeyond;
import com.pixxxar.echofrombeyond.system.PlayerProgressManager;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, EchoFromBeyond.MODID);
    public static final RegistryObject<Block> CORRUPTED_STONE = BLOCKS.register("corrupted_stone", () -> new Block(AbstractBlock.Properties.from(Blocks.STONE).hardnessAndResistance(2.5f).harvestTool(ToolType.PICKAXE)));
    public static final RegistryObject<Block> STATIC_BLOCK = BLOCKS.register("static_block", () -> new Block(AbstractBlock.Properties.from(Blocks.BLACK_CONCRETE).hardnessAndResistance(1.8f).lightValue(s -> 3)));
    public static final RegistryObject<Block> ECHO_ALTAR = BLOCKS.register("echo_altar", () -> new Block(AbstractBlock.Properties.from(Blocks.OBSIDIAN).hardnessAndResistance(8f).lightValue(s -> 7)) {
        @Override
        public ActionResultType onBlockActivated(BlockState state, World world, net.minecraft.util.math.BlockPos pos, PlayerEntity player, Hand hand, BlockRayTraceResult hit) {
            if (!world.isRemote) {
                int stage = PlayerProgressManager.getStage(player);
                if (stage >= 5 && player.getHeldItem(hand).getItem() == ModItems.OLD_KEY.get()) {
                    PlayerProgressManager.setEnding(player, "good");
                    player.sendMessage(new StringTextComponent("The Echo releases one final memory. GOOD ENDING.").mergeStyle(TextFormatting.GREEN), player.getUniqueID());
                } else {
                    player.sendMessage(new StringTextComponent("The altar rejects the sequence. The bad ending grows closer.").mergeStyle(TextFormatting.RED), player.getUniqueID());
                    PlayerProgressManager.setEnding(player, "bad_pending");
                }
            }
            return ActionResultType.SUCCESS;
        }
    });
}
