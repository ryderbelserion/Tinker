package com.ryderbelserion.tebex;

import com.ryderbelserion.tinker.addons.api.Extension;

public class TebexAddon extends Extension {

    @Override
    public void onEnable() {
        info("Value: {0}", "This is a test.");
        warn("This is a test");
    }

    @Override
    public void onDisable() {

    }

    @Override
    public void onReload() {

    }
}