package com.google.protobuf;

/* renamed from: com.google.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0617c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f11336a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f11337b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f11336a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f11337b = cls2 != null;
    }

    public static boolean a() {
        return (f11336a == null || f11337b) ? false : true;
    }
}
