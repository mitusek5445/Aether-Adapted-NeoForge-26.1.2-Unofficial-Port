package io.wispforest.accessories.networking;

import io.wispforest.accessories.networking.server.NukeAccessories;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class AccessoriesNetworking {
    public static <R> void sendToServer(R packet) {
        if (packet instanceof NukeAccessories nuke) {
            if (Minecraft.getInstance().player != null) {
                NukeAccessories.handlePacket(nuke, Minecraft.getInstance().player);
            }
        }
    }

    public static <R> void sendToPlayer(ServerPlayer player, R packet) {}

    public static <R> void sendToTrackingAndSelf(Entity entity, R packet) {}
}