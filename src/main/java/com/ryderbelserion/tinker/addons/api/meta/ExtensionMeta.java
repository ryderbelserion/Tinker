package com.ryderbelserion.tinker.addons.api.meta;

import com.ryderbelserion.scribe.objects.ScribeLogger;
import com.ryderbelserion.tinker.addons.api.interfaces.AbstractExtensionMeta;
import com.ryderbelserion.tinker.addons.utils.FileUtils;
import org.jspecify.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.logging.Logger;

public class ExtensionMeta implements AbstractExtensionMeta {

    protected String version;
    protected String main;
    protected String name;

    protected String level;
    protected String format;

    protected Logger parentLogger;
    protected Logger logger;

    protected Path parent;
    protected Path path;

    public void init(@NonNull final Path parent, @NonNull final Path path) {
        this.parent = parent;
        this.path = path;

        final Properties properties = FileUtils.getProperties(this.path);

        this.version = properties.getProperty("version", "N/A");
        this.main = properties.getProperty("main", "N/A");
        this.name = properties.getProperty("name", "");
        this.level = properties.getProperty("level", "info");
        this.format = properties.getProperty("format", "[{date: HH:mm:ss} {level}] [%s thread/{file}]: {message}").formatted(this.name);

        final String fileName = this.path.getFileName().toString();

        if (this.main.isEmpty() || this.main.equals("N/A")) {
            throw new IllegalStateException("Extension group cannot be empty for %s.".formatted(fileName));
        }

        if (this.name.isEmpty()) {
            throw new IllegalStateException("Extension name cannot be empty for %s.".formatted(fileName));
        }
    }

    public void copy(@NonNull final ScribeLogger parentLogger, @NonNull final ExtensionMeta meta) {
        this.parent = meta.getParentDirectory();
        this.version = meta.getVersion();
        this.main = meta.getMainClass();
        this.name = meta.getName();

        this.logger = new ExtensionLogger(parentLogger, "[%s]:".formatted(this.name));
        this.parentLogger = parentLogger;
    }

    public void post() {
        this.parentLogger.info("Loading the extension %s.".formatted(this.name));

        this.path = this.parent.resolve(this.name);

        if (!Files.exists(this.path)) {
            try {
                Files.createDirectory(this.path);
            } catch (final IOException ignored) {
                this.parentLogger.warning("Failed to create directory %s.".formatted(this.path));
            }
        }
    }

    @Override
    public void info(final String message, final Object... params) {
        this.logger.info(message.formatted(params));
    }

    @Override
    public void warn(final String message, final Object... params) {
        this.logger.warning(message.formatted(params));
    }

    @Override
    public void error(final String message, final Object... params) {
        this.logger.severe(message.formatted(params));
    }

    @Override
    public Path getParentDirectory() {
        return this.parent;
    }

    @Override
    public Path getDataDirectory() {
        return this.path;
    }

    @Override
    public Logger getLogger() {
        return this.logger;
    }

    @Override
    public String getMainClass() {
        return this.main;
    }

    @Override
    public String getVersion() {
        return this.version;
    }

    @Override
    public String getName() {
        return this.name;
    }
}