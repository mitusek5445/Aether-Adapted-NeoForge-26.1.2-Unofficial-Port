package io.wispforest.accessories.api.events.extra;

import io.wispforest.accessories.api.slot.SlotReference;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface AllowWalkingOnSnow {
    Event<AllowWalkingOnSnow> EVENT = EventFactory.createArrayBacked(AllowWalkingOnSnow.class, callbacks -> (stack, reference) -> {
        for (AllowWalkingOnSnow callback : callbacks) {
            TriState res = callback.allowWalkingOnSnow(stack, reference);
            if (res != TriState.DEFAULT) return res;
        }
        return TriState.DEFAULT;
    });

    TriState allowWalkingOnSnow(ItemStack stack, SlotReference reference);
}