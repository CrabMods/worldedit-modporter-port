// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.entity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.TagValueOutput;

/** NeoForge 1.21.1 Entity.saveWithoutId(CompoundTag): write the entity's data into the given compound. */
public final class LegacyEntityData {
    private static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(LegacyEntityData.class);

    private LegacyEntityData() {
    }

    public static CompoundTag saveWithoutId(Entity entity, CompoundTag tag) {
        try (ProblemReporter.ScopedCollector reporter = new ProblemReporter.ScopedCollector(entity.problemPath(), LOGGER)) {
            TagValueOutput output = TagValueOutput.createWithContext(reporter, entity.registryAccess());
            entity.saveWithoutId(output);
            CompoundTag saved = output.buildResult();
            for (String key : saved.keySet()) {
                tag.put(key, saved.get(key));
            }
            return tag;
        }
    }
}
