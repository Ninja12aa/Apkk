package androidx.fragment.app;

import B.AbstractC0020i;
import h0.C1439j;

/* renamed from: androidx.fragment.app.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0646b0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1439j f5927b = new C1439j(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f5928a;

    public C0646b0(j0 j0Var) {
        this.f5928a = j0Var;
    }

    public static Class a(ClassLoader classLoader, String str) {
        C1439j c1439j = f5927b;
        C1439j c1439j2 = (C1439j) c1439j.get(classLoader);
        if (c1439j2 == null) {
            c1439j2 = new C1439j(0);
            c1439j.put(classLoader, c1439j2);
        }
        Class cls = (Class) c1439j2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1439j2.put(str, cls2);
        return cls2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        try {
            return a(classLoader, str);
        } catch (ClassCastException e6) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e6);
        } catch (ClassNotFoundException e7) {
            throw new F4.f(3, AbstractC0020i.j("Unable to instantiate fragment ", str, ": make sure class name exists"), e7);
        }
    }
}
