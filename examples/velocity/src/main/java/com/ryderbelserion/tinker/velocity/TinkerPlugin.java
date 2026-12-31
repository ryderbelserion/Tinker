package com.ryderbelserion.tinker.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.scribe.objects.other.Pen;
import com.ryderbelserion.tinker.addons.ExtensionManager;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import java.nio.file.Path;

@Plugin(id = "tinker", description = "Tests the tinker system.", authors = "ryderbelserion", version = "1.0.0")
public class TinkerPlugin {

    private final Path path;

    @Inject
    public TinkerPlugin(@DataDirectory final Path path) {
        this.path = path;
    }

    @Subscribe
    public void onProxyInitializeEvent(ProxyInitializeEvent event) {
        final ExtensionManager extensionManager = new ExtensionManager(this.path, "Tinker", "Client thread",
                Pen.of().withConsole("[{name}] {color}{message}{reset}{separator}").withFile("[{date}] [{prefix}/{color}{level}{reset}]: {color}{message}{reset}{separator}")
        );

        extensionManager.init(1);
    }
}