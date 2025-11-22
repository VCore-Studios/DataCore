package com.vcore.dataCore.Config;

import com.google.gson.Gson;
import com.vcore.dataCore.DataCore;
import com.vcore.dataCore.Options.Pair;

import java.io.*;
import java.util.ArrayList;

public class FeatureConfig extends BaseConfig {
    public FeatureConfig(String featureName, boolean isEnabled) {
        super(DataCore.getInstance().getDataFolder() + "/" + featureName + ".properties", new ArrayList<>() {
            {
                add(new Pair<>("isEnabled", isEnabled));
            }
        }, null);
    }
}
