package com.google.protobuf;

/* renamed from: com.google.protobuf.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1224e {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f8337a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f8338b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f8337a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f8338b = cls2 != null;
    }

    public static boolean a() {
        return (f8337a == null || f8338b) ? false : true;
    }
}
