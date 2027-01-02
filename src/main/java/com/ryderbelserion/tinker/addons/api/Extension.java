/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons.api;

import com.ryderbelserion.tinker.addons.api.interfaces.AbstractExtension;

public class Extension extends AbstractExtension {

    public Extension() {}

    @Override
    public void post() {
        super.post();

        setEnabled(true);
    }

    private boolean isEnabled = false;

    @Override
    public final void setEnabled(final boolean isEnabled) {
        if (this.isEnabled != isEnabled) {
            this.isEnabled = isEnabled;

            if (this.isEnabled) {
                onEnable();
            } else {
                onDisable();
            }
        }
    }

    @Override
    public final boolean isEnabled() {
        return this.isEnabled;
    }
}