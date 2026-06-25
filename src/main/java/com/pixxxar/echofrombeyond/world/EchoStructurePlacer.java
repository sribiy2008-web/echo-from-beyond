package com.pixxxar.echofrombeyond.world;

import com.pixxxar.echofrombeyond.registry.ModBlocks;
import com.pixxxar.echofrombeyond.registry.ModItems;
import net.minecraft.block.Blocks;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.SignTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.server.ServerWorld;

public class EchoStructurePlacer {
    public static void placeWorldError(ServerWorld w, BlockPos center) {
        for (int x=-2;x<=2;x++) for (int z=-2;z<=2;z++) for (int y=0;y<=1;y++) if (w.rand.nextBoolean()) w.setBlockState(center.add(x,y,z), ModBlocks.CORRUPTED_STONE.get().getDefaultState(), 3);
        w.setBlockState(center.up(2), ModBlocks.STATIC_BLOCK.get().getDefaultState(), 3);
    }
    public static void placeAltar(ServerWorld w, BlockPos p) {
        for (int x=-2;x<=2;x++) for (int z=-2;z<=2;z++) w.setBlockState(p.add(x,0,z), ModBlocks.CORRUPTED_STONE.get().getDefaultState(), 3);
        w.setBlockState(p.up(), ModBlocks.ECHO_ALTAR.get().getDefaultState(), 3);
        w.addEntity(new ItemEntity(w, p.getX()+0.5, p.getY()+2, p.getZ()+0.5, new ItemStack(ModItems.OLD_KEY.get())));
    }
    public static void placeCabin(ServerWorld w, BlockPos p) {
        for (int x=-3;x<=3;x++) for (int z=-3;z<=3;z++) w.setBlockState(p.add(x,0,z), Blocks.SPRUCE_PLANKS.getDefaultState(), 3);
        for (int y=1;y<=3;y++) { for (int x=-3;x<=3;x++){ w.setBlockState(p.add(x,y,-3), Blocks.STRIPPED_DARK_OAK_LOG.getDefaultState(),3); w.setBlockState(p.add(x,y,3), Blocks.STRIPPED_DARK_OAK_LOG.getDefaultState(),3);} for (int z=-3;z<=3;z++){ w.setBlockState(p.add(-3,y,z), Blocks.STRIPPED_DARK_OAK_LOG.getDefaultState(),3); w.setBlockState(p.add(3,y,z), Blocks.STRIPPED_DARK_OAK_LOG.getDefaultState(),3);} }
        for (int x=-4;x<=4;x++) for (int z=-4;z<=4;z++) w.setBlockState(p.add(x,4,z), Blocks.DARK_OAK_SLAB.getDefaultState(), 3);
        w.addEntity(new ItemEntity(w, p.getX()+0.5, p.getY()+1, p.getZ()+0.5, new ItemStack(ModItems.DISTORTED_DIARY.get())));
    }
    public static void placeUndergroundRoom(ServerWorld w, BlockPos p) {
        for (int x=-3;x<=3;x++) for (int y=-1;y<=3;y++) for (int z=-3;z<=3;z++) {
            boolean wall = x==-3||x==3||z==-3||z==3||y==-1||y==3;
            w.setBlockState(p.add(x,y,z), wall ? ModBlocks.CORRUPTED_STONE.get().getDefaultState() : Blocks.AIR.getDefaultState(), 3);
        }
        w.addEntity(new ItemEntity(w, p.getX()+0.5, p.getY(), p.getZ()+0.5, new ItemStack(ModItems.BROKEN_TAPE.get())));
    }
}
