package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Android.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2411d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f21265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f21266b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f21265a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f21266b = cls2 != null;
    }

    private C2411d() {
    }

    public static boolean a() {
        return (f21265a == null || f21266b) ? false : true;
    }
}
