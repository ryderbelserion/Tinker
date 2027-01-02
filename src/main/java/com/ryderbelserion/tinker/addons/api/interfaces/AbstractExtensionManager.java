/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons.api.interfaces;

import com.ryderbelserion.scribe.Scribe;
import com.ryderbelserion.tinker.addons.api.Extension;
import com.ryderbelserion.tinker.addons.exceptions.InvalidExtensionException;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.NullUnmarked;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;

@NullMarked
public interface AbstractExtensionManager {

    void init(final int depth);

    void loadExtension(final Path path) throws IOException, InvalidExtensionException;

    void disableExtension(final Extension extension);

    void reloadExtension(final Extension extension);

    boolean isExtensionEnabled(final String name);

    Optional<Extension> getExtension(final String name);

    void reload();

    void purge();

    @NullUnmarked
    void info(@NonNull final String message, final Object @Nullable ... params);

    void info(final String message);

    @NullUnmarked
    void warn(@NonNull final String message, final Object @Nullable ... params);

    void warn(final String message);

    @NullUnmarked
    void error(@NonNull final String message, final Object @Nullable ... params);

    void error(final String message);

    int getLoadedExtensionCount();

    Map<String, Extension> getExtensions();

    Scribe getScribe();
}