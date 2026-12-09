package com.trollvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public final class TrollVisualClient implements ClientModInitializer {

    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {

        openMenuKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.trollvisual.open_menu",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new TrollVisualScreen());
                } else if (client.currentScreen instanceof TrollVisualScreen) {
                    client.setScreen(null);
                }
            }
        });
    }

    private static class TrollVisualScreen extends Screen {

        protected TrollVisualScreen() {
            super(Text.literal("TROLL VISUAL"));
        }

        @Override
        public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
        ) {
            renderBackground(context, mouseX, mouseY, delta);

            int x = width / 2;
            int y = height / 2;

            context.fill(
                x - 140, y - 110,
                x + 140, y + 110,
                0xEE101525
            );

            context.fill(
                x - 140, y - 110,
                x + 140, y - 80,
                0xFF7137B8
            );

            context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("TROLL VISUAL"),
                x, y - 101,
                0xFFFFFFFF
            );

            String[] items = {
                "COSMETICS",
                "CS KNIVES — planned",
                "KILL EFFECTS — planned",
                "3D TOTEM — planned",
                "WINGS — planned",
                "LIGHT SHADER — planned"
            };

            for (int i = 0; i < items.length; i++) {
                int top = y - 60 + i * 23;
                context.fill(
                    x - 120, top - 3,
                    x + 120, top + 17,
                    0xFF252D43
                );

                context.drawCenteredTextWithShadow(
                    textRenderer,
                    Text.literal(items[i]),
                    x, top,
                    0xFFFFFFFF
                );
            }

            context.drawCenteredTextWithShadow(
                textRenderer,
                Text.literal("RIGHT SHIFT / ESC — CLOSE"),
                x, y + 88,
                0xFFAAAAAA
            );

            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}