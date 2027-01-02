/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons.api.meta;

import com.ryderbelserion.scribe.objects.ScribeLogger;
import com.ryderbelserion.scribe.objects.other.Pen;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class ExtensionLogger extends ScribeLogger {

    private final Logger logger;

    public ExtensionLogger(final Logger logger, final String name) {
        super(logger.getName() + name, name, Pen.of());

        setLevel(logger.getLevel());

        this.logger = logger;
    }

    @Override
    public void log(final LogRecord record) {
        if (!this.logger.isLoggable(record.getLevel())) {
            return;
        }

        record.setMessage("%s %s".formatted(this.getPrefix(), record.getMessage()));

        this.logger.log(record);
    }
}