package net.snackbag.shit.config.rework.utils;

import net.snackbag.shit.config.rework.types.CValue;

import java.util.LinkedHashMap;
import java.util.Map;

public record CMap(Map<CCategory, LinkedHashMap<String, CValue<?>>> map) {
    public CMap(LinkedHashMap<CCategory, LinkedHashMap<String, CValue<?>>> map) {
        this((Map<CCategory, LinkedHashMap<String, CValue<?>>>) map);
    }

    public void put(CCategory category, LinkedHashMap<String, CValue<?>> values) {
        map.put(category, values);
    }
}