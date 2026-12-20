package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17644a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0 f17645b;

    static {
        U0 v10;
        for (int i10 = 0; i10 < 2; i10++) {
            v10 = null;
            try {
                v10 = (U0) Class.forName(f17644a[i10]).asSubclass(U0.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (v10 != null) {
                f17645b = v10;
            }
        }
        v10 = new V0();
        f17645b = v10;
    }
}
