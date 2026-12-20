package p174kotlin.jvm.internal;

import p174kotlin.reflect.c;
import p174kotlin.reflect.jvm.internal.Z0;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes3.dex */
public class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f31221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c[] f31222b;

    static {
        K k10 = null;
        try {
            k10 = (K) Z0.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (k10 == null) {
            k10 = new K();
        }
        f31221a = k10;
        f31222b = new c[0];
    }

    public static c a(Class cls) {
        return f31221a.b(cls);
    }
}
