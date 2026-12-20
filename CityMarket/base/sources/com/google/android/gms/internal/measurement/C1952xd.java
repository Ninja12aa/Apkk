package com.google.android.gms.internal.measurement;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.xd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1952xd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f18475a;

    static {
        Method method = null;
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                method = cls.getMethod("get", String.class, String.class);
                cls.getMethod("getInt", String.class, Integer.TYPE);
                cls.getMethod("getLong", String.class, Long.TYPE);
                cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } finally {
            f18475a = method;
        }
    }
}
