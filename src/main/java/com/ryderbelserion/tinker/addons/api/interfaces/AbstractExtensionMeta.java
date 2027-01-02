/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons.api.interfaces;

import com.ryderbelserion.scribe.objects.ScribeLogger;
import java.nio.file.Path;

public interface AbstractExtensionMeta {

    Path getParentDirectory();

    Path getDataDirectory();

    String getMainClass();

    String getVersion();

    void info(final String message, final Object... params);

    void warn(final String message, final Object... params);

    void error(final String message, final Object... params);

    ScribeLogger getLogger();

    String getName();

}