/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons.api.interfaces;

import com.ryderbelserion.tinker.addons.api.meta.ExtensionMeta;

public abstract class AbstractExtension extends ExtensionMeta {

    public AbstractExtension() {}

    public void onEnable() {}

    public void onDisable() {}

    public void onReload() {}

    public abstract void setEnabled(final boolean isEnabled);

    public abstract boolean isEnabled();

}