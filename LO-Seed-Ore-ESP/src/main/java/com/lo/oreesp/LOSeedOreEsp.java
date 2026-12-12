package com.lo.oreesp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class LOSeedOreEsp implements ClientModInitializer {
    public static final long DEFAULT_SEED = 6608149111735331168L;

    @Override
    public void onInitializeClient() {
        // Project bootstrap. The seed is stored as a signed Java long.
        // Important: this starter does NOT yet predict ore coordinates or render ESP/tracers.
        // Those require a verified 1.21.11 world-generation predictor and renderer.
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || client.level == null) return;
        });
    }

    public static Minecraft client() {
        return Minecraft.getInstance();
    }
}
