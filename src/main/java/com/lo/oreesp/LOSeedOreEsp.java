package com.lo.oreesp;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class LOSeedOreEsp implements ClientModInitializer {
    public static final long DEFAULT_SEED = 6608149111735331168L;
    private static boolean oreEspEnabled = true;
    private static boolean tracersEnabled = true;
    private static int selectedOre = 0;
    private static final String[] ORES = {
        "Diamond", "Emerald", "Ancient Debris", "Gold", "Iron", "Copper", "Redstone", "Lapis", "Coal"
    };

    private static KeyMapping toggleEsp;
    private static KeyMapping toggleTracers;
    private static KeyMapping previousOre;
    private static KeyMapping nextOre;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("lo_seed_ore_esp", "controls"));
        toggleEsp = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.lo_seed_ore_esp.toggle_esp", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_MINUS, category));
        toggleTracers = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.lo_seed_ore_esp.toggle_tracers", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_EQUAL, category));
        previousOre = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.lo_seed_ore_esp.previous_ore", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_BRACKET, category));
        nextOre = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.lo_seed_ore_esp.next_ore", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_BRACKET, category));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleEsp.consumeClick()) {
                oreEspEnabled = !oreEspEnabled;
                notify(client, "Ore ESP: " + state(oreEspEnabled));
            }
            while (toggleTracers.consumeClick()) {
                tracersEnabled = !tracersEnabled;
                notify(client, "Tracers: " + state(tracersEnabled));
            }
            while (previousOre.consumeClick()) {
                selectedOre = (selectedOre + ORES.length - 1) % ORES.length;
                notify(client, "Selected ore: " + ORES[selectedOre]);
            }
            while (nextOre.consumeClick()) {
                selectedOre = (selectedOre + 1) % ORES.length;
                notify(client, "Selected ore: " + ORES[selectedOre]);
            }
        });

        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR,
            Identifier.fromNamespaceAndPath("lo_seed_ore_esp", "status_hud"), (graphics, tickCounter) -> {
                Minecraft client = Minecraft.getInstance();
                if (client.player == null || client.options.hideGui) return;
                int x = 8;
                int y = 8;
                graphics.fill(x - 4, y - 4, x + 224, y + 91, 0xA9000000);
                graphics.drawString(client.font, "LO SEED ORE ESP", x, y, 0xFF55DDEE, false);
                graphics.drawString(client.font, "Minecraft Java 1.21.11 | Fabric", x, y + 13, 0xFFFFFFFF, false);
                graphics.drawString(client.font, "Seed: " + DEFAULT_SEED, x, y + 26, 0xFFCCCCCC, false);
                graphics.drawString(client.font, "Ore ESP: " + state(oreEspEnabled), x, y + 39,
                    oreEspEnabled ? 0xFF55FF77 : 0xFFFF6666, false);
                graphics.drawString(client.font, "Tracers: " + state(tracersEnabled), x, y + 52,
                    tracersEnabled ? 0xFF55FF77 : 0xFFFF6666, false);
                graphics.drawString(client.font, "Selected: " + ORES[selectedOre], x, y + 65, 0xFFFFD966, false);
                graphics.drawString(client.font, "PREDICTION / ORE RENDERER NOT IMPLEMENTED", x, y + 78, 0xFFFF7777, false);
            });
    }

    private static String state(boolean enabled) { return enabled ? "ON" : "OFF"; }

    private static void notify(Minecraft client, String message) {
        if (client.player != null) client.player.displayClientMessage(Component.literal("[LO Ore ESP] " + message), true);
    }
}
