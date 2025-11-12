package net.snackbag.shit.config.rework.types;

import java.util.Arrays;
import java.util.stream.Collectors;

public class CEnum<T extends Enum<T>> extends CValue<T> {
    private final Class<T> enumClass;
    private final T defaultValue;
    private T value;

    public CEnum(String key, String comment, Class<T> enumClass, T defaultValue) {
        super(key, buildComment(comment, enumClass));
        this.enumClass = enumClass;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
    }

    private static <E extends Enum<E>> String buildComment(String comment, Class<E> enumClass) {
        String values = Arrays.stream(enumClass.getEnumConstants())
                .map(Enum::name)
                .collect(Collectors.joining(", "));
        return comment + " (Possible values: " + values + ")";
    }

    @Override
    public T get() {
        return value;
    }

    @Override
    public void set(T value) {
        this.value = value;
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue;
    }

    public Class<T> getEnumClass() {
        return enumClass;
    }
}
