package com.ryderbelserion.tinker.paper;

import com.ryderbelserion.scribe.objects.other.Pen;
import com.ryderbelserion.tinker.addons.ExtensionManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TinkerPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        final ExtensionManager extensionManager = new ExtensionManager(getDataPath(), getName(), "Client thread",
                Pen.of().withConsole("[{name}] {color}{message}{reset}{separator}").withFile("[{date}] [{prefix}/{color}{level}{reset}]: {color}{message}{reset}{separator}")
        );

        extensionManager.init(1);
    }
}