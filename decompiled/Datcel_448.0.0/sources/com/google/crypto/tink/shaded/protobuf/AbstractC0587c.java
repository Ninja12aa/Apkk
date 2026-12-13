package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0587c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f10845a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f10846b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f10845a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f10846b = cls2 != null;
    }

    public static boolean a() {
        return (f10845a == null || f10846b) ? false : true;
    }
}
