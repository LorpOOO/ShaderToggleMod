package net.lorp.shadertoggle;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.event.ScreenEvent;

public class ClientEvents {

    public static void onScreenInit(ScreenEvent.Init.Post event) {

        if (!(event.getScreen() instanceof SelectWorldScreen screen)) return;

        int centerX = screen.width / 2 - 100;
        int baseY = screen.height - 60;

        event.addListener(Button.builder(
                Component.literal("Play with Shaders"),
                btn -> ShaderController.setShaders(true)
        ).pos(centerX, baseY - 24).size(200, 20).build());

        event.addListener(Button.builder(
                Component.literal("Play without Shaders"),
                btn -> ShaderController.setShaders(false)
        ).pos(centerX, baseY).size(200, 20).build());
    }
}