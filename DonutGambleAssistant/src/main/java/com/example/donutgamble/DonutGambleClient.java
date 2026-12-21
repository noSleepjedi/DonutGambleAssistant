package com.example.donutgamble;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class DonutGambleClient implements ClientModInitializer {
    private static KeyMapping openMenu;
    private static KeyMapping recordWin;
    private static KeyMapping recordLoss;
    private static boolean wasInGambleScreen = false;

    @Override
    public void onInitializeClient() {
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.donut_gamble.open", GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));
        recordWin = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.donut_gamble.record_win", GLFW.GLFW_KEY_F8, KeyMapping.Category.MISC));
        recordLoss = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.donut_gamble.record_loss", GLFW.GLFW_KEY_F9, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.consumeClick()) client.setScreen(new GambleAssistantScreen());
            while (recordWin.consumeClick()) {
                GambleState.record(true);
                notify(client, "Recorded WIN");
            }
            while (recordLoss.consumeClick()) {
                GambleState.record(false);
                notify(client, "Recorded LOSS");
            }

            boolean inGamble = isLikelyGambleScreen(client);
            if (inGamble && client.player != null) {
                var slots = client.player.containerMenu.slots;
                if (slots.size() >= 18) {
                    for (int i = 0; i < 18; i++) {
                        Slot slot = slots.get(i);
                        String itemName = slot.hasItem() ? slot.getItem().getHoverName().getString() : "Empty";
                        GambleState.captureSlot(i, itemName);
                    }
                }
            }
            if (inGamble && !wasInGambleScreen) notify(client, "Gamble-like inventory detected. Open assistant with Right Shift.");
            wasInGambleScreen = inGamble;
        });
    }

    private static boolean isLikelyGambleScreen(Minecraft client) {
        if (client.screen == null || !(client.screen instanceof AbstractContainerScreen<?>)) return false;
        String title = client.screen.getTitle().getString().toLowerCase();
        return title.contains("gamble") || title.contains("coinflip") || title.contains("coin flip") || title.contains("bet");
    }

    private static void notify(Minecraft client, String message) {
        if (client.player != null) client.player.displayClientMessage(Component.literal("[Gamble Assistant] " + message), true);
    }
}
