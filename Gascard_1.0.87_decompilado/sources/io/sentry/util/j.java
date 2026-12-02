package io.sentry.util;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f10405a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f10406b;

    static {
        boolean z3;
        try {
            f10405a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f10405a = false;
        }
        if (f10405a) {
            f10406b = false;
            return;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                if (Double.parseDouble(property) >= 9.0d) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f10406b = z3;
            } else {
                f10406b = false;
            }
        } catch (Throwable unused2) {
            f10406b = false;
        }
    }
}
