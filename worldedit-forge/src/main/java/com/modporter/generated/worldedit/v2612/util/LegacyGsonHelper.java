// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.util;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.Strictness;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/** NeoForge 1.21.1 GsonHelper reads with an explicit leniency flag (setLenient(false) is LEGACY_STRICT). */
public final class LegacyGsonHelper {
    private LegacyGsonHelper() {
    }

    private static JsonReader reader(Reader reader, boolean lenient) {
        JsonReader json = new JsonReader(reader);
        json.setStrictness(lenient ? Strictness.LENIENT : Strictness.LEGACY_STRICT);
        return json;
    }

    public static <T> T fromNullableJson(Gson gson, Reader reader, Class<T> type, boolean lenient) {
        try {
            return gson.getAdapter(type).read(reader(reader, lenient));
        } catch (IOException failure) {
            throw new JsonParseException(failure);
        }
    }

    public static <T> T fromJson(Gson gson, Reader reader, Class<T> type, boolean lenient) {
        T result = fromNullableJson(gson, reader, type, lenient);
        if (result == null) {
            throw new JsonParseException("JSON data was null or empty");
        }
        return result;
    }

    public static <T> T fromNullableJson(Gson gson, Reader reader, TypeToken<T> type, boolean lenient) {
        try {
            return gson.getAdapter(type).read(reader(reader, lenient));
        } catch (IOException failure) {
            throw new JsonParseException(failure);
        }
    }

    public static <T> T fromJson(Gson gson, Reader reader, TypeToken<T> type, boolean lenient) {
        T result = fromNullableJson(gson, reader, type, lenient);
        if (result == null) {
            throw new JsonParseException("JSON data was null or empty");
        }
        return result;
    }

    public static <T> T fromNullableJson(Gson gson, String string, TypeToken<T> type, boolean lenient) {
        return fromNullableJson(gson, new StringReader(string), type, lenient);
    }

    public static <T> T fromJson(Gson gson, String string, Class<T> type, boolean lenient) {
        return fromJson(gson, new StringReader(string), type, lenient);
    }

    public static <T> T fromNullableJson(Gson gson, String string, Class<T> type, boolean lenient) {
        return fromNullableJson(gson, new StringReader(string), type, lenient);
    }

    public static <T> T fromJson(Gson gson, String string, TypeToken<T> type, boolean lenient) {
        return fromJson(gson, new StringReader(string), type, lenient);
    }
}
