package B2;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p implements i {

    /* renamed from: I, reason: collision with root package name */
    public static p f360I;

    /* renamed from: A, reason: collision with root package name */
    public final Method f364A;

    /* renamed from: B, reason: collision with root package name */
    public final Method f365B;

    /* renamed from: C, reason: collision with root package name */
    public final Method f366C;

    /* renamed from: D, reason: collision with root package name */
    public final Method f367D;

    /* renamed from: E, reason: collision with root package name */
    public final Method f368E;

    /* renamed from: F, reason: collision with root package name */
    public final Method f369F;

    /* renamed from: a, reason: collision with root package name */
    public final Object f370a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f371b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f372c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f373d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f374e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f375f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f376g;

    /* renamed from: h, reason: collision with root package name */
    public final Class f377h;

    /* renamed from: i, reason: collision with root package name */
    public final Class f378i;

    /* renamed from: j, reason: collision with root package name */
    public final Class f379j;

    /* renamed from: k, reason: collision with root package name */
    public final Class f380k;
    public final Class l;
    public final Class m;

    /* renamed from: n, reason: collision with root package name */
    public final Class f381n;

    /* renamed from: o, reason: collision with root package name */
    public final Class f382o;

    /* renamed from: p, reason: collision with root package name */
    public final Method f383p;

    /* renamed from: q, reason: collision with root package name */
    public final Method f384q;

    /* renamed from: r, reason: collision with root package name */
    public final Method f385r;

    /* renamed from: s, reason: collision with root package name */
    public final Method f386s;

    /* renamed from: t, reason: collision with root package name */
    public final Method f387t;

    /* renamed from: u, reason: collision with root package name */
    public final Method f388u;

    /* renamed from: v, reason: collision with root package name */
    public final Method f389v;

    /* renamed from: w, reason: collision with root package name */
    public final Method f390w;

    /* renamed from: x, reason: collision with root package name */
    public final Method f391x;

    /* renamed from: y, reason: collision with root package name */
    public final Method f392y;

    /* renamed from: z, reason: collision with root package name */
    public final Method f393z;

    /* renamed from: G, reason: collision with root package name */
    public static final m f358G = new m(1);

    /* renamed from: H, reason: collision with root package name */
    public static final AtomicBoolean f359H = new AtomicBoolean(false);

    /* renamed from: J, reason: collision with root package name */
    public static final ConcurrentHashMap f361J = new ConcurrentHashMap();

    /* renamed from: K, reason: collision with root package name */
    public static final ConcurrentHashMap f362K = new ConcurrentHashMap();

    /* renamed from: L, reason: collision with root package name */
    public static final ConcurrentHashMap f363L = new ConcurrentHashMap();

    public p(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17) {
        this.f370a = obj;
        this.f371b = cls;
        this.f372c = cls2;
        this.f373d = cls3;
        this.f374e = cls4;
        this.f375f = cls5;
        this.f376g = cls6;
        this.f377h = cls7;
        this.f378i = cls8;
        this.f379j = cls9;
        this.f380k = cls10;
        this.l = cls11;
        this.m = cls12;
        this.f381n = cls13;
        this.f382o = cls14;
        this.f383p = method;
        this.f384q = method2;
        this.f385r = method3;
        this.f386s = method4;
        this.f387t = method5;
        this.f388u = method6;
        this.f389v = method7;
        this.f390w = method8;
        this.f391x = method9;
        this.f392y = method10;
        this.f393z = method11;
        this.f364A = method12;
        this.f365B = method13;
        this.f366C = method14;
        this.f367D = method15;
        this.f368E = method16;
        this.f369F = method17;
    }

    public static final /* synthetic */ String b() {
        if (O2.a.b(p.class)) {
            return null;
        }
        return "B2.p";
    }

    @Override // B2.i
    public final void a(w wVar, Runnable runnable) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            c(new j(this, wVar, runnable, 1));
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (f359H.get()) {
                runnable.run();
                return;
            }
            Class cls = this.m;
            if (O2.a.b(this)) {
                return;
            }
            try {
                Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new n(this, new Object[]{runnable}, 1));
                Class cls2 = this.f371b;
                Method method = this.f368E;
                Object obj = null;
                if (!O2.a.b(this)) {
                    try {
                        obj = this.f370a;
                    } catch (Throwable th) {
                        O2.a.a(th, this);
                    }
                }
                x.p(cls2, method, obj, newProxyInstance);
            } catch (Throwable th2) {
                O2.a.a(th2, this);
            }
        } catch (Throwable th3) {
            O2.a.a(th3, this);
        }
    }

    public final String d(String str) {
        if (!O2.a.b(this)) {
            try {
                Pattern compile = Pattern.compile("jsonString='(.*?)'");
                kotlin.jvm.internal.k.e(compile, "compile(...)");
                Matcher matcher = compile.matcher(str);
                kotlin.jvm.internal.k.e(matcher, "matcher(...)");
                A0.l lVar = !matcher.find(0) ? null : new A0.l(matcher, str);
                if (lVar != null) {
                    if (((P7.e) lVar.f51c) == null) {
                        lVar.f51c = new P7.e(lVar);
                    }
                    P7.e eVar = (P7.e) lVar.f51c;
                    kotlin.jvm.internal.k.c(eVar);
                    return (String) (1 < eVar.v() ? eVar.get(1) : null);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final Object e(w wVar, ArrayList arrayList) {
        Class cls = this.f379j;
        Class cls2 = this.l;
        if (!O2.a.b(this)) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        Object p9 = x.p(cls2, this.f364A, x.p(cls2, this.f366C, x.p(cls2, this.f365B, x.p(this.f375f, this.f393z, null, new Object[0]), str), wVar.f421a), new Object[0]);
                        if (p9 != null) {
                            arrayList2.add(p9);
                        }
                    }
                    return x.p(cls, this.f391x, x.p(cls, this.f392y, x.p(this.f377h, this.f390w, null, new Object[0]), arrayList2), new Object[0]);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void f(Object[] objArr, Object[] objArr2) {
        Runnable runnable;
        if (O2.a.b(this) || objArr2 == null) {
            return;
        }
        try {
            if (objArr2.length == 0) {
                return;
            }
            if (kotlin.jvm.internal.k.a(x.p(this.f376g, this.f369F, objArr2[0], new Object[0]), 0)) {
                f359H.set(true);
                if (objArr.length == 0) {
                    return;
                }
                Object obj = objArr[0];
                if (!(obj instanceof Runnable) || (runnable = (Runnable) obj) == null) {
                    return;
                }
                runnable.run();
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void g(Object[] objArr, Object[] objArr2) {
        String d4;
        if (O2.a.b(this)) {
            return;
        }
        try {
            Object F5 = y7.f.F(0, objArr);
            Object F8 = objArr2 != null ? y7.f.F(1, objArr2) : null;
            if (F8 != null && (F8 instanceof List)) {
                Iterator it = ((List) F8).iterator();
                while (it.hasNext()) {
                    try {
                        Object p9 = x.p(this.f373d, this.f367D, it.next(), new Object[0]);
                        String str = p9 instanceof String ? (String) p9 : null;
                        if (str != null && (d4 = d(str)) != null) {
                            JSONObject jSONObject = new JSONObject(d4);
                            if (jSONObject.has("productId")) {
                                String productId = jSONObject.getString("productId");
                                ConcurrentHashMap concurrentHashMap = f363L;
                                kotlin.jvm.internal.k.e(productId, "productId");
                                concurrentHashMap.put(productId, jSONObject);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (F5 == null || !(F5 instanceof Runnable)) {
                    return;
                }
                ((Runnable) F5).run();
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void h(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object F5;
        if (!O2.a.b(this)) {
            try {
                Object F8 = y7.f.F(0, objArr);
                if (F8 != null && (F8 instanceof w)) {
                    Object F9 = y7.f.F(1, objArr);
                    if (F9 instanceof Runnable) {
                        if (objArr2 != null) {
                            try {
                                F5 = y7.f.F(1, objArr2);
                            } catch (Throwable th2) {
                                th = th2;
                                O2.a.a(th, this);
                            }
                        } else {
                            F5 = null;
                        }
                        if (F5 != null && (F5 instanceof List)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((List) F5).iterator();
                            while (it.hasNext()) {
                                try {
                                    Object p9 = x.p(this.f374e, this.f388u, it.next(), new Object[0]);
                                    String str = p9 instanceof String ? (String) p9 : null;
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String productId = jSONObject.getString("productId");
                                            if (!f363L.containsKey(productId)) {
                                                kotlin.jvm.internal.k.e(productId, "productId");
                                                arrayList.add(productId);
                                            }
                                            if (F8 == w.INAPP) {
                                                ConcurrentHashMap concurrentHashMap = f361J;
                                                kotlin.jvm.internal.k.e(productId, "productId");
                                                concurrentHashMap.put(productId, jSONObject);
                                            } else {
                                                ConcurrentHashMap concurrentHashMap2 = f362K;
                                                kotlin.jvm.internal.k.e(productId, "productId");
                                                concurrentHashMap2.put(productId, jSONObject);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                if (arrayList.isEmpty()) {
                                    ((Runnable) F9).run();
                                } else {
                                    w wVar = (w) F8;
                                    Runnable runnable = (Runnable) F9;
                                    if (!O2.a.b(this)) {
                                        try {
                                            try {
                                                c(new A6.k(this, runnable, wVar, arrayList, 2));
                                            } catch (Throwable th3) {
                                                th = th3;
                                                O2.a.a(th, this);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                O2.a.a(th, this);
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public final void i(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object F5;
        if (!O2.a.b(this)) {
            try {
                Object F8 = y7.f.F(0, objArr);
                if (F8 != null && (F8 instanceof w)) {
                    Object F9 = y7.f.F(1, objArr);
                    if (F9 instanceof Runnable) {
                        if (objArr2 != null) {
                            try {
                                F5 = y7.f.F(1, objArr2);
                            } catch (Throwable th2) {
                                th = th2;
                                O2.a.a(th, this);
                            }
                        } else {
                            F5 = null;
                        }
                        if (F5 != null && (F5 instanceof List)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((List) F5).iterator();
                            while (it.hasNext()) {
                                Object p9 = x.p(this.f372c, this.f383p, it.next(), new Object[0]);
                                String str = p9 instanceof String ? (String) p9 : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String productId = jSONObject.getString("productId");
                                        if (!f363L.containsKey(productId)) {
                                            kotlin.jvm.internal.k.e(productId, "productId");
                                            arrayList.add(productId);
                                        }
                                        if (F8 == w.INAPP) {
                                            ConcurrentHashMap concurrentHashMap = f361J;
                                            kotlin.jvm.internal.k.e(productId, "productId");
                                            concurrentHashMap.put(productId, jSONObject);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap2 = f362K;
                                            kotlin.jvm.internal.k.e(productId, "productId");
                                            concurrentHashMap2.put(productId, jSONObject);
                                        }
                                    }
                                }
                            }
                            try {
                                if (arrayList.isEmpty()) {
                                    ((Runnable) F9).run();
                                    return;
                                }
                                w wVar = (w) F8;
                                Runnable runnable = (Runnable) F9;
                                if (!O2.a.b(this)) {
                                    try {
                                        try {
                                            c(new A6.k(this, runnable, wVar, arrayList, 2));
                                        } catch (Throwable th3) {
                                            th = th3;
                                            O2.a.a(th, this);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                O2.a.a(th, this);
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }
}
