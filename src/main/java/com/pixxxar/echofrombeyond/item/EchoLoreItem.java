package com.pixxxar.echofrombeyond.item;

import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import java.util.List;

public class EchoLoreItem extends Item {
    private final String lore;
    public EchoLoreItem(Properties properties, String lore) { super(properties); this.lore = lore; }
    @Override
    public void addInformation(ItemStack stack, World world, List<ITextComponent> tooltip, ITooltipFlag flag) {
        tooltip.add(new StringTextComponent(lore).mergeStyle(TextFormatting.DARK_PURPLE, TextFormatting.ITALIC));
    }
}
