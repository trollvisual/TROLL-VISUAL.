package com.trollvisual;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

/**
 * TROLL VISUAL client entry point.
 * This is a safe starter shell: the Right Shift menu opens, while cosmetic
 * rendering modules are intentionally kept as planned extension points.
 */
public final class TrollVisualClient implements ClientModInitializer {
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.troll_visual.open_menu",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new TrollVisualScreen());
                }
            }
        });
    }

    private static final class TrollVisualScreen extends Screen {
        protected TrollVisualScreen() {
            super(Text.literal("TROLL VISUAL"));
        }

        @Override
        public void render(DrawContext context, int mouseX, int mouseY, float delta) {
            this.renderBackground(context, mouseX, mouseY, delta);
            int centerX = this.width / 2;
            int centerY = this.height / 2;
            context.fill(centerX - 115, centerY - 92, centerX + 115, centerY + 92, 0xE8171026);
            context.drawCenteredTextWithShadow(this.textRenderer,
                    Text.literal("TROLL VISUAL"), centerX, centerY - 76, 0xFFB66CFF);
            context.drawCenteredTextWithShadow(this.textRenderer,
                    Text.literal("Fabric 1.21.11  •  Visual Client"), centerX, centerY - 56, 0xFF69E7FF);

            String[] modules = {
                    "Cosmetics  —  planned",
                    "CS-style knife skins  —  planned",
                    "Kill effects  —  planned",
                    "3D totem  —  planned",
                    "Wings  —  planned",
                    "Light shader  —  planned"
            };
            for (int i = 0; i < modules.length; i++) {
                context.drawCenteredTextWithShadow(this.textRenderer,
                        Text.literal(modules[i]), centerX, centerY - 28 + i * 18, 0xFFEDE7F6);
            }
            context.drawCenteredTextWithShadow(this.textRenderer,
                    Text.literal("ESC — close"), centerX, centerY + 75, 0xFFAAAAAA);
            super.render(context, mouseX, mouseY, delta);
        }

        @Override
        public boolean shouldPause() {
            return false;
        }
    }
}
