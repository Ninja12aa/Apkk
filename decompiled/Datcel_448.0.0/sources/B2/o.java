package B2;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class o implements i {
    public static o m;

    /* renamed from: a, reason: collision with root package name */
    public final Object f347a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f348b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f349c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f350d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f351e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f352f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f353g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f354h;

    /* renamed from: i, reason: collision with root package name */
    public final Method f355i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f356j;

    /* renamed from: k, reason: collision with root package name */
    public final u f357k;
    public static final s l = new s();

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicBoolean f343n = new AtomicBoolean(false);

    /* renamed from: o, reason: collision with root package name */
    public static final ConcurrentHashMap f344o = new ConcurrentHashMap();

    /* renamed from: p, reason: collision with root package name */
    public static final ConcurrentHashMap f345p = new ConcurrentHashMap();

    /* renamed from: q, reason: collision with root package name */
    public static final ConcurrentHashMap f346q = new ConcurrentHashMap();

    public o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Method method, Method method2, Method method3, Method method4, u uVar) {
        this.f347a = obj;
        this.f348b = cls;
        this.f349c = cls2;
        this.f350d = cls3;
        this.f351e = cls4;
        this.f352f = cls5;
        this.f353g = method;
        this.f354h = method2;
        this.f355i = method3;
        this.f356j = method4;
        this.f357k = uVar;
    }

    public static final /* synthetic */ String b() {
        if (O2.a.b(o.class)) {
            return null;
        }
        return "B2.o";
    }

    @Override // B2.i
    public final void a(w wVar, Runnable runnable) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            c(new j(this, wVar, runnable, 0));
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (f343n.get()) {
                runnable.run();
            } else {
                d(runnable);
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void d(Runnable runnable) {
        Method n2;
        Class cls = this.f348b;
        if (O2.a.b(this)) {
            return;
        }
        try {
            Class j9 = x.j("com.android.billingclient.api.BillingClientStateListener");
            if (j9 == null || (n2 = x.n(cls, "startConnection", j9)) == null) {
                return;
            }
            Object newProxyInstance = Proxy.newProxyInstance(j9.getClassLoader(), new Class[]{j9}, new k(runnable));
            Object obj = null;
            if (!O2.a.b(this)) {
                try {
                    obj = this.f347a;
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
            }
            x.p(cls, n2, obj, newProxyInstance);
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }
}
