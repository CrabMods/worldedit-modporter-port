// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.nbt;

import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.nbt.Tag;

/** NeoForge 1.21.1 CompoundTag UUID accessors (CompoundTag.putUUID/getUUID/hasUUID, NbtUtils.createUUID/loadUUID). */
public final class LegacyNbtUuids {
    private LegacyNbtUuids() {
    }

    public static void putUUID(CompoundTag tag, String key, UUID value) {
        tag.put(key, createUUID(value));
    }

    public static UUID getUUID(CompoundTag tag, String key) {
        return loadUUID(tag.get(key));
    }

    public static IntArrayTag createUUID(UUID value) {
        return new IntArrayTag(UUIDUtil.uuidToIntArray(value));
    }

    public static UUID loadUUID(Tag value) {
        if (value.getType() != IntArrayTag.TYPE) {
            throw new IllegalArgumentException(
                "Expected UUID-Tag to be of type " + IntArrayTag.TYPE.getName() + ", but found " + value.getType().getName() + "."
            );
        }
        int[] data = ((IntArrayTag) value).getAsIntArray();
        if (data.length != 4) {
            throw new IllegalArgumentException("Expected UUID-Array to be of length 4, but found " + data.length + ".");
        }
        return UUIDUtil.uuidFromIntArray(data);
    }

    public static boolean hasUUID(CompoundTag tag, String key) {
        Tag value = tag.get(key);
        return value != null && value.getType() == IntArrayTag.TYPE && ((IntArrayTag) value).getAsIntArray().length == 4;
    }
}
