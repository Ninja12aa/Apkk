package com.google.android.gms.internal.measurement;

import android.os.Build;
import dalvik.system.VMStack;

/* renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0852i extends AbstractC0812e {

    /* renamed from: b, reason: collision with root package name */
    public static final C0833g0 f7365b;

    static {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", new Class[0]);
            AbstractC0842h.class.getName().equals(a());
        } catch (Throwable unused) {
        }
        String str = Build.FINGERPRINT;
        if (str != null) {
            "robolectric".equals(str);
        }
        f7365b = new C0833g0(4);
    }

    public static String a() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }
}
