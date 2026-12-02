package io.sentry.android.core;

/* loaded from: classes2.dex */
final class LoadClass implements ILoadClass {
    @Override // io.sentry.android.core.ILoadClass
    public Class<?> loadClass(String clazz) throws ClassNotFoundException {
        return Class.forName(clazz);
    }
}
