package io.sentry;

import io.sentry.util.Objects;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes4.dex */
public class OptionsContainer<T> {
    private final Class<T> clazz;

    public static <T> OptionsContainer<T> create(Class<T> cls) {
        return new OptionsContainer<>(cls);
    }

    private OptionsContainer(Class<T> cls) {
        this.clazz = cls;
    }

    protected OptionsContainer() {
        this.clazz = null;
    }

    public T createInstance() throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        return ((Class) Objects.requireNonNull(this.clazz, "OptionsContainer clazz is required")).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
    }
}
