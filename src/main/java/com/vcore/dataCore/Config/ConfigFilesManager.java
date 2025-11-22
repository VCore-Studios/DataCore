package com.vcore.dataCore.Config;

import lombok.Getter;

import java.util.HashSet;

public class ConfigFilesManager {
    @Getter
    private static final HashSet<BaseConfig> configFiles = new HashSet<>(0);

    public static void reloadConfigFiles() {
        configFiles.forEach(BaseConfig::reload);
    }
}
