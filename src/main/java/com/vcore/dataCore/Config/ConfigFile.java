package com.vcore.dataCore.Config;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.vcore.dataCore.Options.Pair;
import lombok.Getter;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.logging.Logger;

public class ConfigFile extends BaseConfig {

    public ConfigFile(@NotNull Plugin plugin, @NotNull String fileName, @Nullable String comment, @NotNull ArrayList<Pair<?, ?>> fields) {
        super(plugin.getDataFolder() + "/" + fileName + ".properties", fields, plugin);
        if (comment != null) this.setComment(comment);
    }
}
