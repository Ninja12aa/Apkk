package e1;

import h0.C1434e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final C1288a f8606a;

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f8607b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f8608c;

    static {
        C1288a c1288a = new C1288a();
        c1288a.f8610o0 = false;
        c1288a.K(new C1296i(2));
        c1288a.K(new C1294g());
        c1288a.K(new C1296i(1));
        f8606a = c1288a;
        f8607b = new ThreadLocal();
        f8608c = new ArrayList();
    }

    public static C1434e a() {
        C1434e c1434e;
        ThreadLocal threadLocal = f8607b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c1434e = (C1434e) weakReference.get()) != null) {
            return c1434e;
        }
        C1434e c1434e2 = new C1434e(0);
        threadLocal.set(new WeakReference(c1434e2));
        return c1434e2;
    }
}
