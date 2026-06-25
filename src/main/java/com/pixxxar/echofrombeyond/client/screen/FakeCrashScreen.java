package com.pixxxar.echofrombeyond.client.screen;

import com.mojang.blaze3d.matrix.MatrixStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;

public class FakeCrashScreen extends Screen {
    private final String reportName;
    public FakeCrashScreen(String reportName) { super(new StringTextComponent("Echo Crash")); this.reportName = reportName; }
    @Override protected void init() {
        this.addButton(new Button(this.width / 2 - 102, this.height - 52, 98, 20, new StringTextComponent("Return"), b -> Minecraft.getInstance().displayGuiScreen(null)));
        this.addButton(new Button(this.width / 2 + 4, this.height - 52, 98, 20, new StringTextComponent("Main Menu"), b -> Minecraft.getInstance().displayGuiScreen(new MainMenuScreen())));
    }
    @Override public void render(MatrixStack ms, int mouseX, int mouseY, float partialTicks) {
        fill(ms, 0, 0, this.width, this.height, 0xFF050505);
        drawCenteredString(ms, this.font, "Minecraft has encountered an unknown echo.", this.width / 2, 42, 0xFF5555);
        drawString(ms, this.font, "The world is not responding.", 35, 82, 0xCCCCCC);
        drawString(ms, this.font, "Player memory mismatch.", 35, 100, 0xCCCCCC);
        drawString(ms, this.font, "Do not reload this world.", 35, 118, 0xAA0000);
        drawString(ms, this.font, "Fake report written: .minecraft/echo_reports/" + reportName, 35, 154, 0x777777);
        drawString(ms, this.font, "This is an in-game ARG effect. No files were damaged.", 35, this.height - 82, 0x555555);
        super.render(ms, mouseX, mouseY, partialTicks);
    }
    @Override public boolean shouldCloseOnEsc() { return true; }
}
