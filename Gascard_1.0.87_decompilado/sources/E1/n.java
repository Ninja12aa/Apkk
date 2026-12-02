package E1;

import B0.RunnableC0042e;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements h {

    /* renamed from: m, reason: collision with root package name */
    public static n f818m;

    /* renamed from: a, reason: collision with root package name */
    public final Object f823a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f824b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f825c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f826d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f827e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f828f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f829g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f830h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f831i;
    public final Method j;

    /* renamed from: k, reason: collision with root package name */
    public final u f832k;

    /* renamed from: l, reason: collision with root package name */
    public static final r f817l = new Object();

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicBoolean f819n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public static final ConcurrentHashMap f820o = new ConcurrentHashMap();

    /* renamed from: p, reason: collision with root package name */
    public static final ConcurrentHashMap f821p = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public static final ConcurrentHashMap f822q = new ConcurrentHashMap();

    public n(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Method method, Method method2, Method method3, Method method4, u uVar) {
        this.f823a = obj;
        this.f824b = cls;
        this.f825c = cls2;
        this.f826d = cls3;
        this.f827e = cls4;
        this.f828f = cls5;
        this.f829g = method;
        this.f830h = method2;
        this.f831i = method3;
        this.j = method4;
        this.f832k = uVar;
    }

    public static final /* synthetic */ String b() {
        if (R1.a.b(n.class)) {
            return null;
        }
        return "E1.n";
    }

    @Override // E1.h
    public final void a(w wVar, Runnable runnable) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            G5.i.f("productType", wVar);
            c(new RunnableC0042e(this, wVar, runnable, 2));
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            if (f819n.get()) {
                runnable.run();
            } else {
                d(runnable);
            }
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final void d(Runnable runnable) {
        Method g6;
        Class cls = this.f824b;
        if (!R1.a.b(this)) {
            try {
                Class e5 = x.e("com.android.billingclient.api.BillingClientStateListener");
                if (e5 == null || (g6 = x.g(cls, "startConnection", e5)) == null) {
                    return;
                }
                Object newProxyInstance = Proxy.newProxyInstance(e5.getClassLoader(), new Class[]{e5}, new j(runnable));
                Object obj = null;
                if (!R1.a.b(this)) {
                    try {
                        obj = this.f823a;
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
                x.i(cls, g6, obj, newProxyInstance);
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }
}
