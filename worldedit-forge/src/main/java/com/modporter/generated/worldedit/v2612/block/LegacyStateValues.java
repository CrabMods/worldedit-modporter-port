// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.block;

import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import java.util.Collections;
import java.util.Map;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;

/** NeoForge 1.21.1 StateHolder.getValues(): the property map in declaration order, keyed by property identity. */
public final class LegacyStateValues {
    private LegacyStateValues() {
    }

    public static Map<Property<?>, Comparable<?>> values(StateHolder<?, ?> state) {
        Reference2ObjectArrayMap<Property<?>, Comparable<?>> values = new Reference2ObjectArrayMap<>();
        state.getValues().forEach(value -> values.put(value.property(), value.value()));
        return Collections.unmodifiableMap(values);
    }
}
