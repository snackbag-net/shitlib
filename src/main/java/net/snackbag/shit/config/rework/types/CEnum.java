package net.snackbag.shit.config.rework.types;

public class CEnum<T extends Enum<T>> extends CValue<T> {
    private final Class<T> enumClass;
    private final T defaultValue;
    private T value;

    public CEnum(String key, String comment, Class<T> enumClass, T defaultValue) {
        super(key, comment);
        this.enumClass = enumClass;
        this.defaultValue = defaultValue;
        this.value = defaultValue;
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
