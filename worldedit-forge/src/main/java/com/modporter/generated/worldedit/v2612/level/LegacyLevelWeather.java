// SPDX-License-Identifier: Apache-2.0
package com.modporter.generated.worldedit.v2612.level;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.WeatherData;
import net.minecraft.world.level.storage.DerivedLevelData;
import net.minecraft.world.level.storage.LevelData;

/**
 * NeoForge 1.21.1 level-data weather: the server's overworld PrimaryLevelData held the server weather, and every
 * other server level's DerivedLevelData read it and ignored writes. Other level data has no 26.1.2 weather owner.
 */
public final class LegacyLevelWeather {
    private LegacyLevelWeather() {
    }

    private static WeatherData weather(ServerLevel level, LevelData data) {
        if (data == level.getServer().getWorldData().overworldData() || data instanceof DerivedLevelData) {
            return level.getWeatherData();
        }
        throw new UnsupportedOperationException("Weather of " + data.getClass().getName() + " has no 26.1.2 owner");
    }

    public static boolean isRaining(ServerLevel level) {
        return isRaining(level, level.getLevelData());
    }

    public static boolean isRaining(ServerLevel level, LevelData data) {
        return weather(level, data).isRaining();
    }

    public static boolean isThundering(ServerLevel level) {
        return isThundering(level, level.getLevelData());
    }

    public static boolean isThundering(ServerLevel level, LevelData data) {
        return weather(level, data).isThundering();
    }

    public static int getRainTime(ServerLevel level) {
        return getRainTime(level, level.getLevelData());
    }

    public static int getRainTime(ServerLevel level, LevelData data) {
        return weather(level, data).getRainTime();
    }

    public static int getThunderTime(ServerLevel level) {
        return getThunderTime(level, level.getLevelData());
    }

    public static int getThunderTime(ServerLevel level, LevelData data) {
        return weather(level, data).getThunderTime();
    }

    public static int getClearWeatherTime(ServerLevel level) {
        return getClearWeatherTime(level, level.getLevelData());
    }

    public static int getClearWeatherTime(ServerLevel level, LevelData data) {
        return weather(level, data).getClearWeatherTime();
    }

    public static void setRaining(ServerLevel level, boolean value) {
        setRaining(level, level.getLevelData(), value);
    }

    public static void setRaining(ServerLevel level, LevelData data, boolean value) {
        WeatherData weather = weather(level, data);
        if (!(data instanceof DerivedLevelData)) {
            weather.setRaining(value);
        }
    }

    public static void setThundering(ServerLevel level, boolean value) {
        setThundering(level, level.getLevelData(), value);
    }

    public static void setThundering(ServerLevel level, LevelData data, boolean value) {
        WeatherData weather = weather(level, data);
        if (!(data instanceof DerivedLevelData)) {
            weather.setThundering(value);
        }
    }

    public static void setRainTime(ServerLevel level, int value) {
        setRainTime(level, level.getLevelData(), value);
    }

    public static void setRainTime(ServerLevel level, LevelData data, int value) {
        WeatherData weather = weather(level, data);
        if (!(data instanceof DerivedLevelData)) {
            weather.setRainTime(value);
        }
    }

    public static void setThunderTime(ServerLevel level, int value) {
        setThunderTime(level, level.getLevelData(), value);
    }

    public static void setThunderTime(ServerLevel level, LevelData data, int value) {
        WeatherData weather = weather(level, data);
        if (!(data instanceof DerivedLevelData)) {
            weather.setThunderTime(value);
        }
    }

    public static void setClearWeatherTime(ServerLevel level, int value) {
        setClearWeatherTime(level, level.getLevelData(), value);
    }

    public static void setClearWeatherTime(ServerLevel level, LevelData data, int value) {
        WeatherData weather = weather(level, data);
        if (!(data instanceof DerivedLevelData)) {
            weather.setClearWeatherTime(value);
        }
    }
}
