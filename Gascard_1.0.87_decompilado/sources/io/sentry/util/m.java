package io.sentry.util;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f10410a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final l f10411b = new Object();

    public static l a() {
        ThreadLocal threadLocal = f10410a;
        Integer num = (Integer) threadLocal.get();
        int i6 = 1;
        if (num != null) {
            i6 = 1 + num.intValue();
        }
        threadLocal.set(Integer.valueOf(i6));
        return f10411b;
    }

    public static boolean b() {
        Integer num = (Integer) f10410a.get();
        if (num != null && num.intValue() > 0) {
            return true;
        }
        return false;
    }
}
