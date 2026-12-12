package com.custom.hotbarkeys;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public class HotbarKeysClient implements ClientModInitializer {

    private static final KeyMapping.Category HOTBAR_CATEGORY = KeyMapping.Category.register(
            ResourceLocation.fromNamespaceAndPath("hotbarkeys", "controls")
    );

    private static KeyMapping scrollLeftKey;
    private static KeyMapping scrollRightKey;

    @Override
    public void onInitializeClient() {
        scrollLeftKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hotbarkeys.scroll_left",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_BRACKET,
                HOTBAR_CATEGORY
        ));

        scrollRightKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hotbarkeys.scroll_right",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_BRACKET,
                HOTBAR_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) {
                return;
            }

            while (scrollLeftKey.consumeClick()) {
                int current = client.player.getInventory().getSelectedSlot();
                client.player.getInventory().setSelectedSlot((current + 8) % 9);
            }

            while (scrollRightKey.consumeClick()) {
                int current = client.player.getInventory().getSelectedSlot();
                client.player.getInventory().setSelectedSlot((current + 1) % 9);
            }
        });
    }
}
