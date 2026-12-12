package com.custom.hotbarkeys;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class HotbarKeysClient implements ClientModInitializer {
    private static KeyMapping prevKey;
    private static KeyMapping rightKey;

    private static final KeyMapping.Category HOTBAR_CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("hotbarkeys", "controls")
    );

    @Override
    public void onInitializeClient() {
        prevKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hotbarkeys.previous",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_LBRACKET,
                HOTBAR_CATEGORY
        ));

        rightKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.hotbarkeys.right",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_RBRACKET,
                HOTBAR_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            while (prevKey.consumeClick()) {
                int current = client.player.getInventory().getSelectedSlot();
                client.player.getInventory().setSelectedSlot((current + 8) % 9);
            }

            while (rightKey.consumeClick()) {
                int current = client.player.getInventory().getSelectedSlot();
                client.player.getInventory().setSelectedSlot((current + 1) % 9);
            }
        });
    }
}
