package com.vcore.dataCore.Config;

import com.google.gson.Gson;
import com.vcore.dataCore.DataCore;
import com.vcore.dataCore.Options.Pair;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.logging.Logger;

@Getter
@NoArgsConstructor
public class ConfigBuilder {
    private String fileName;
    private Properties properties;
    private Plugin plugin;
    private String comment;
    private boolean isBuilt = false;
    @Getter
    private final ArrayList<Pair<?, ?>> fields = new ArrayList<>(0);

    public ConfigBuilder setFileName(@NotNull String fileName) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.fileName = fileName;
        return this;
    }

    public ConfigBuilder setProperties(@NotNull Properties properties) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.properties = properties;
        return this;
    }

    public ConfigBuilder setPlugin(@NotNull Plugin plugin) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.plugin = plugin;
        return this;
    }

    public ConfigBuilder setComment(@NotNull String comment) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.comment = comment;
        return this;
    }

    public ConfigBuilder setFields(@NotNull List<Pair<?, ?>> fields) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.fields.addAll(fields);
        return this;
    }

    public ConfigBuilder addField(@NotNull Pair<?, ?> field) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.fields.add(field);
        return this;
    }

    public ConfigBuilder removeField(@NotNull Pair<?, ?> field) {
        if (isBuilt) throw new IllegalStateException("ConfigBuilder has already been built");
        this.fields.remove(field);
        return this;
    }

    public ConfigFile build() {
        if (fileName == null) throw new NullPointerException("fileName is null");
        if (properties == null) throw new NullPointerException("properties is null");
        if (plugin == null) plugin = DataCore.getInstance();
        if (fields.isEmpty()) throw new NullPointerException("fileName is empty");

        isBuilt = true;
        return new ConfigFile(plugin, fileName, comment, fields);
    }
}
