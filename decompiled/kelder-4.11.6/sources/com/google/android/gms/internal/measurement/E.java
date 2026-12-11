package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f6796a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};

    /* renamed from: b, reason: collision with root package name */
    public static final G f6797b;

    static {
        G g2;
        int i5 = 0;
        while (true) {
            if (i5 >= 2) {
                g2 = new G();
                break;
            }
            try {
                g2 = (G) Class.forName(f6796a[i5]).asSubclass(G.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused) {
                g2 = null;
            }
            if (g2 != null) {
                break;
            } else {
                i5++;
            }
        }
        f6797b = g2;
    }
}
