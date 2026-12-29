package com.ryderbelserion.tinker.paper;

import com.ryderbelserion.tinker.addons.ExtensionManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TinkerPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        final ExtensionManager extensionManager = new ExtensionManager(getDataPath().resolve("extensions"), "tinker", "Client thread");

        extensionManager.init(1);
    }
}