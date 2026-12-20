package com.genexus.android.core.controls;

/* loaded from: classes.dex */
public abstract class l1 {

    /* renamed from: a, reason: collision with root package name */
    private static k1 f6852a;

    public static k1 a() {
        if (f6852a == null) {
            o6.a.a("Using the default launch screen provider as there was none registered");
            f6852a = new f();
        }
        return f6852a;
    }

    public static void b(k1 k1Var) {
        f6852a = k1Var;
    }
}
