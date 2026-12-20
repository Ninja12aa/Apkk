package com.google.android.gms.internal.measurement;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1719k0 extends AbstractC1618e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f18109b;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k0$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
    public class a extends AbstractC1601d0 {
    }

    static {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            C1736l0.class.getName().equals(d());
        } catch (Throwable unused) {
        }
        String str = Build.FINGERPRINT;
        if (str != null) {
            "robolectric".equals(str);
        }
        f18109b = new a();
    }

    public static String d() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1618e0
    public final a a() {
        return f18109b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1618e0
    public final F b() {
        return C1821q0.e();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1618e0
    public final C1905v0 c() {
        return C1837r0.f18292b;
    }
}
