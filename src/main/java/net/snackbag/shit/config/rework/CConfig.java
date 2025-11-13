package net.snackbag.shit.config.rework;

import net.snackbag.shit.config.rework.types.CValue;
import net.snackbag.shit.config.rework.utils.CCategory;
import net.snackbag.shit.config.rework.utils.CMap;
import org.jetbrains.annotations.NotNull;

import java.util.LinkedHashMap;
import java.util.Map;

public abstract class CConfig {
    private final CMap categories = new CMap(new LinkedHashMap<>());

    protected <T extends CValue<?>> T register(CCategory category, T value) {
        categories.map()
                .computeIfAbsent(category, k -> new LinkedHashMap<>())
                .put(value.key, value);
        return value;
    }

    public Map<CCategory, LinkedHashMap<String, CValue<?>>> getCategories() {
        return categories.map();
    }

    public LinkedHashMap<String, CValue<?>> getValues(CCategory category) {
        return categories.map().get(category);
    }

    public abstract @NotNull String getFileName();

    protected abstract @NotNull CExporter.Format getFormat();

    public boolean reload() {
        return CExporter.save(categories, getFileName(), getFormat());
    }
}