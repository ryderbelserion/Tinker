/*
* Copyright (c) 2026 Ryder Belserion
* SPDX-License-Identifier: MIT
*/
package com.ryderbelserion.tinker.addons;

import com.ryderbelserion.scribe.Scribe;
import com.ryderbelserion.scribe.objects.ScribeLogger;
import com.ryderbelserion.scribe.objects.other.Pen;
import com.ryderbelserion.tinker.addons.api.meta.ExtensionMeta;
import com.ryderbelserion.tinker.addons.entrypoint.classloaders.SimpleExtensionClassLoader;
import com.ryderbelserion.tinker.addons.exceptions.InvalidExtensionException;
import com.ryderbelserion.tinker.addons.utils.FileUtils;
import com.ryderbelserion.tinker.addons.api.Extension;
import com.ryderbelserion.tinker.addons.api.interfaces.AbstractExtensionManager;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.NullUnmarked;
import org.jspecify.annotations.Nullable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@NullMarked
public class ExtensionManager implements AbstractExtensionManager {

    private final Map<String, Extension> extensions = new ConcurrentHashMap<>();

    private final Scribe scribe;
    private final ScribeLogger logger;
    private final Path parent; // parent path i.e. the extensions folder

    public ExtensionManager(final Path parent, final String name, final String prefix, final Pen pen) {
        this.scribe = new Scribe(
                name,
                prefix,
                pen,
                parent.resolve("logs").resolve("latest.log")
        );
        this.logger = this.scribe.get();

        this.parent = parent.resolve("extensions");
    }

    @Override
    public void init(final int depth) {
        try {
            Files.createDirectories(this.parent);
        } catch (final IOException exception) {
            throw new IllegalStateException("Could not create folder %s!".formatted(this.parent), exception);
        }

        final List<Path> paths = FileUtils.getFiles(this.parent, List.of(".jar"), depth);

        for (final Path path : paths) {
            try {
                loadExtension(path);
            } catch (IOException | InvalidExtensionException exception) {
                throw new IllegalStateException("Could not load extension %s!".formatted(path), exception);
            }
        }
    }

    @Override
    public void loadExtension(final Path path) throws IOException, InvalidExtensionException {
        try (final SimpleExtensionClassLoader loader = new SimpleExtensionClassLoader(
                path,
                this.parent,
                this.scribe.get(),
                new ExtensionMeta(),
                getClass().getClassLoader()
        )) {
            final Extension extension = loader.getExtension();

            final String name = extension.getName();

            if (this.extensions.containsKey(name)) {
                throw new IllegalStateException("Cannot have 2 extensions with the same name! Extension Name: %s".formatted(name));
            }

            extension.post();

            this.extensions.put(name, extension);
        }
    }

    @Override
    public void disableExtension(final Extension extension) {
        if (!extension.isEnabled()) return;

        extension.onDisable();

        extension.setEnabled(false);

        final String name = extension.getName();

        this.scribe.get(name).close();
        this.scribe.remove(name);

        this.extensions.remove(name);
    }

    @Override
    public void reloadExtension(final Extension extension) {
        if (!extension.isEnabled()) return;

        extension.onReload();
    }

    @Override
    public final boolean isExtensionEnabled(final String name) {
        final Optional<Extension> extension = getExtension(name);

        return extension.map(Extension::isEnabled).orElse(false);
    }

    @Override
    public Optional<Extension> getExtension(final String name) {
        return Optional.ofNullable(this.extensions.get(name));
    }

    @Override
    public void reload() {
        this.extensions.forEach((_, extension) -> extension.onReload());
    }

    @Override
    public void purge() {
        this.extensions.values().forEach(this::disableExtension);
        this.extensions.clear();
    }

    @Override
    @NullUnmarked
    public void info(@NonNull final String message, final Object @Nullable ... params) {
        this.logger.info(message, params);
    }

    @Override
    public void info(final String message) {
        info(message, (Object[]) null);
    }

    @Override
    @NullUnmarked
    public void warn(@NonNull final String message, final Object @Nullable ... params) {
        this.logger.warn(message, params);
    }

    @Override
    public void warn(final String message) {
        warn(message, (Object[]) null);
    }

    @Override
    @NullUnmarked
    public void error(@NonNull final String message, final Object @Nullable ... params) {
        this.logger.error(message, params);
    }

    @Override
    public void error(final String message) {
        error(message, (Object[]) null);
    }

    @Override
    public int getLoadedExtensionCount() {
        return this.extensions.values().stream().filter(Extension::isEnabled).toList().size();
    }

    @Override
    public Map<String, Extension> getExtensions() {
        return Collections.unmodifiableMap(this.extensions);
    }

    @Override
    public Scribe getScribe() {
        return this.scribe;
    }
}