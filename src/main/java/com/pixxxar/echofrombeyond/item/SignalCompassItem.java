package com.pixxxar.echofrombeyond.item;

import com.pixxxar.echofrombeyond.system.PlayerProgressManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;

public class SignalCompassItem extends EchoLoreItem {
    public SignalCompassItem(Item.Properties props) { super(props, "The needle points to something that should not exist."); }
    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        if (!world.isRemote) {
            int stage = PlayerProgressManager.getStage(player);
            BlockPos p = player.getPosition().add((stage + 1) * 37, 0, (stage + 1) * -29);
            player.sendMessage(new StringTextComponent("Signal: X=" + p.getX() + " Z=" + p.getZ() + " / stage " + stage).mergeStyle(TextFormatting.LIGHT_PURPLE), player.getUniqueID());
        }
        return ActionResult.resultSuccess(player.getHeldItem(hand));
    }
}
