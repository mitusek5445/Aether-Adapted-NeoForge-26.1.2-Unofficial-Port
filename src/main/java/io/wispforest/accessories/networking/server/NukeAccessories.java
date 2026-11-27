package io.wispforest.accessories.networking.server;

import io.wispforest.accessories.api.AccessoriesCapability;
import io.wispforest.accessories.api.AccessoriesContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public record NukeAccessories() {
    public static void handlePacket(NukeAccessories packet, Player player) {
        if (player.isCreative()) {
            AccessoriesCapability cap = AccessoriesCapability.get(player);
            if (cap != null) {
                for (AccessoriesContainer container : cap.getContainers().values()) {
                    for (int i = 0; i < container.getSize(); i++) {
                        container.getAccessories().setItem(i, ItemStack.EMPTY);
                    }
                }
            }
        }
    }
}