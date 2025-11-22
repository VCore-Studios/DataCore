package com.vcore.dataCore.Config;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.vcore.dataCore.DataCore;
import com.vcore.dataCore.Options.Pair;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Properties;
import java.util.concurrent.TimeUnit;


public abstract class BaseConfig {
    protected final String fileName;
    private Properties properties;
    private final Plugin plugin;
    @Getter
    @Setter
    private String comment = null;
    @Getter
    private final ArrayList<Pair<?, ?>> fields = new ArrayList<>(0);
    @Getter
    @Setter
    private boolean isEdited = false;
    private static final Gson gson = new Gson();

    private static final LoadingCache<Object, String> cache = CacheBuilder.newBuilder()
            .maximumSize(300)
            .expireAfterAccess(10, TimeUnit.MINUTES)
            .build(
                    new CacheLoader<>() {
                        @Override
                        public @NotNull String load(@NotNull Object key) {
                            return gson.toJson(key, key.getClass());
                        }
                    }
            );


    public BaseConfig(String fileName, ArrayList<Pair<?, ?>> fields, @Nullable Plugin plugin) {
        this.fileName = fileName;
        this.properties = new Properties();
        this.fields.addAll(fields);
        if (plugin == null) {
            this.plugin = DataCore.getInstance();
            return;
        }
        this.plugin = plugin;
        initialize();
    }

    private void initialize() {
        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdirs();
        }

        File f = new File(this.fileName);
        if (!f.exists()) {
            try {
                f.createNewFile();
            } catch (IOException e) {}
        }
        ConfigFilesManager.getConfigFiles().add(this);
        load();
    }


    public void save() {
        try (OutputStream output = new FileOutputStream(this.fileName)) {
            if (!isEdited()) return;
            if (comment == null) {
                properties.store(output, "Application Configuration");
                setEdited(false);
                return;
            }
            properties.store(output, comment);
            setEdited(false);
        } catch (IOException e) {
            DataCore.getInstance().getLogger().severe("Could not save config file " + this.fileName + '\n' + e.getMessage());
        }
    }



    public void load() {
        try (InputStream input = new FileInputStream(this.fileName)) {
            properties.load(input);
            for (Pair<?, ?> field : getFields()) {
                if (!properties.containsKey(new Gson().toJson(field.firstValue()))) {
                    set(field.firstValue(), field.secondValue());
                }
            }
            if (isEdited()) {
                save();
            }
        } catch (IOException e) {
            DataCore.getInstance().getLogger().warning("ConfigFile file not found, using defaults");
        }
    }

    public boolean isEmpty() {
        return this.properties.isEmpty();
    }

    public boolean doesFieldExist(String key) {
        return this.properties.containsKey(key);
    }

    public void reload() {
        properties.clear();
        load();
        DataCore.getInstance().getLogger().info("Loaded config files for: " + this.fileName);
    }

    /**
     * Function works by converting the firstValue to a JSON string and then checking if a secondValue for that firstValue exists.
     *
     * @param key Key of type K
     * @param type Type of the secondValue of T
     * @return Value of type T
     */
    public <K, T> T get(K key, Class<T> type) {
        return gson.fromJson(this.properties.getProperty(cache.getUnchecked(key)), type);
    }

    public <K, T> T get(K key, TypeToken<T> type) {
        return gson.fromJson(this.properties.getProperty(cache.getUnchecked(key)), type.getType());
    }

    public <K, T extends Type> T get(K key, T type) {
        return gson.fromJson(this.properties.getProperty(cache.getUnchecked(key)), type);
    }

    public <K, T> void set(K key, T value) {
        properties.setProperty(gson.toJson(key), gson.toJson(value));
        setEdited(true);
    }

}
