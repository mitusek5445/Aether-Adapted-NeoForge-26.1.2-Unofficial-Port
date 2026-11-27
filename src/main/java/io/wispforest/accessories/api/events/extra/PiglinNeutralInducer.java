package io.wispforest.accessories.api.events.extra;

import io.wispforest.accessories.api.slot.SlotReference;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface PiglinNeutralInducer {
    Event<PiglinNeutralInducer> EVENT = EventFactory.createArrayBacked(PiglinNeutralInducer.class, callbacks -> (stack, reference) -> {
        for (PiglinNeutralInducer callback : callbacks) {
            TriState res = callback.makePiglinsNeutral(stack, reference);
            if (res != TriState.DEFAULT) return res;
        }
        return TriState.DEFAULT;
    });

    TriState makePiglinsNeutral(ItemStack stack, SlotReference reference);
}