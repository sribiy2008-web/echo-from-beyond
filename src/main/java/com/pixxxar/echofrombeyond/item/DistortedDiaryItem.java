package com.pixxxar.echofrombeyond.item;

import com.pixxxar.echofrombeyond.network.EchoNetwork;
import com.pixxxar.echofrombeyond.network.ClientEffectPacket;
import com.pixxxar.echofrombeyond.system.PlayerProgressManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraft.entity.player.ServerPlayerEntity;

public class DistortedDiaryItem extends EchoLoreItem {
    public DistortedDiaryItem(Item.Properties props) { super(props, "Pages rewrite themselves when you blink."); }
    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, PlayerEntity player, Hand hand) {
        if (!world.isRemote && player instanceof ServerPlayerEntity) {
            int next = Math.max(1, PlayerProgressManager.getStage(player)) + 1;
            PlayerProgressManager.setStage(player, Math.min(next, 5));
            player.sendMessage(new StringTextComponent("Diary: 7-12-5 / The altar remembers coordinates.").mergeStyle(TextFormatting.DARK_GRAY), player.getUniqueID());
            EchoNetwork.sendEffect((ServerPlayerEntity) player, ClientEffectPacket.Type.GLITCH, 80);
            EchoNetwork.requestScreenshot((ServerPlayerEntity) player, "I captured what you refused to see.");
        }
        return ActionResult.resultSuccess(player.getHeldItem(hand));
    }
}
