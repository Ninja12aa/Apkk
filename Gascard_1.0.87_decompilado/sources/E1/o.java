package E1;

import B0.RunnableC0042e;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import q2.C1567k;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements h {

    /* renamed from: I */
    public static o f835I;

    /* renamed from: A */
    public final Method f839A;

    /* renamed from: B */
    public final Method f840B;

    /* renamed from: C */
    public final Method f841C;

    /* renamed from: D */
    public final Method f842D;

    /* renamed from: E */
    public final Method f843E;

    /* renamed from: F */
    public final Method f844F;

    /* renamed from: a */
    public final Object f845a;

    /* renamed from: b */
    public final Class f846b;

    /* renamed from: c */
    public final Class f847c;

    /* renamed from: d */
    public final Class f848d;

    /* renamed from: e */
    public final Class f849e;

    /* renamed from: f */
    public final Class f850f;

    /* renamed from: g */
    public final Class f851g;

    /* renamed from: h */
    public final Class f852h;

    /* renamed from: i */
    public final Class f853i;
    public final Class j;

    /* renamed from: k */
    public final Class f854k;

    /* renamed from: l */
    public final Class f855l;

    /* renamed from: m */
    public final Class f856m;

    /* renamed from: n */
    public final Class f857n;

    /* renamed from: o */
    public final Class f858o;

    /* renamed from: p */
    public final Method f859p;

    /* renamed from: q */
    public final Method f860q;

    /* renamed from: r */
    public final Method f861r;

    /* renamed from: s */
    public final Method f862s;

    /* renamed from: t */
    public final Method f863t;

    /* renamed from: u */
    public final Method f864u;

    /* renamed from: v */
    public final Method f865v;

    /* renamed from: w */
    public final Method f866w;

    /* renamed from: x */
    public final Method f867x;

    /* renamed from: y */
    public final Method f868y;

    /* renamed from: z */
    public final Method f869z;

    /* renamed from: G */
    public static final l f833G = new l(1);

    /* renamed from: H */
    public static final AtomicBoolean f834H = new AtomicBoolean(false);

    /* renamed from: J */
    public static final ConcurrentHashMap f836J = new ConcurrentHashMap();

    /* renamed from: K */
    public static final ConcurrentHashMap f837K = new ConcurrentHashMap();

    /* renamed from: L */
    public static final ConcurrentHashMap f838L = new ConcurrentHashMap();

    public o(Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Class cls8, Class cls9, Class cls10, Class cls11, Class cls12, Class cls13, Class cls14, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17) {
        this.f845a = obj;
        this.f846b = cls;
        this.f847c = cls2;
        this.f848d = cls3;
        this.f849e = cls4;
        this.f850f = cls5;
        this.f851g = cls6;
        this.f852h = cls7;
        this.f853i = cls8;
        this.j = cls9;
        this.f854k = cls10;
        this.f855l = cls11;
        this.f856m = cls12;
        this.f857n = cls13;
        this.f858o = cls14;
        this.f859p = method;
        this.f860q = method2;
        this.f861r = method3;
        this.f862s = method4;
        this.f863t = method5;
        this.f864u = method6;
        this.f865v = method7;
        this.f866w = method8;
        this.f867x = method9;
        this.f868y = method10;
        this.f869z = method11;
        this.f839A = method12;
        this.f840B = method13;
        this.f841C = method14;
        this.f842D = method15;
        this.f843E = method16;
        this.f844F = method17;
    }

    public static final /* synthetic */ String b() {
        if (R1.a.b(o.class)) {
            return null;
        }
        return "E1.o";
    }

    @Override // E1.h
    public final void a(w wVar, Runnable runnable) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            G5.i.f("productType", wVar);
            c(new RunnableC0042e(this, wVar, runnable, 3));
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final void c(Runnable runnable) {
        if (!R1.a.b(this)) {
            try {
                if (f834H.get()) {
                    runnable.run();
                    return;
                }
                Class cls = this.f856m;
                if (!R1.a.b(this)) {
                    try {
                        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new m(this, new Object[]{runnable}, 1));
                        Class cls2 = this.f846b;
                        Method method = this.f843E;
                        Object obj = null;
                        if (!R1.a.b(this)) {
                            try {
                                obj = this.f845a;
                            } catch (Throwable th) {
                                R1.a.a(th, this);
                            }
                        }
                        x.i(cls2, method, obj, newProxyInstance);
                    } catch (Throwable th2) {
                        R1.a.a(th2, this);
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, this);
            }
        }
    }

    public final String d(String str) {
        C1567k c1567k;
        Object obj;
        if (!R1.a.b(this)) {
            try {
                Pattern compile = Pattern.compile("jsonString='(.*?)'");
                G5.i.e("compile(...)", compile);
                Matcher matcher = compile.matcher(str);
                G5.i.e("matcher(...)", matcher);
                if (!matcher.find(0)) {
                    c1567k = null;
                } else {
                    c1567k = new C1567k(matcher, str);
                }
                if (c1567k != null) {
                    if (((O5.e) c1567k.f12440Q) == null) {
                        c1567k.f12440Q = new O5.e(c1567k);
                    }
                    O5.e eVar = (O5.e) c1567k.f12440Q;
                    G5.i.c(eVar);
                    if (1 < eVar.d()) {
                        obj = eVar.get(1);
                    } else {
                        obj = null;
                    }
                    return (String) obj;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final Object e(w wVar, ArrayList arrayList) {
        Class cls = this.j;
        Class cls2 = this.f855l;
        if (!R1.a.b(this)) {
            try {
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        Object i6 = x.i(cls2, this.f839A, x.i(cls2, this.f841C, x.i(cls2, this.f840B, x.i(this.f850f, this.f869z, null, new Object[0]), str), wVar.a()), new Object[0]);
                        if (i6 != null) {
                            arrayList2.add(i6);
                        }
                    }
                    return x.i(cls, this.f867x, x.i(cls, this.f868y, x.i(this.f852h, this.f866w, null, new Object[0]), arrayList2), new Object[0]);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void f(Object[] objArr, Object[] objArr2) {
        if (!R1.a.b(this) && objArr2 != null) {
            try {
                if (objArr2.length != 0) {
                    if (G5.i.a(x.i(this.f851g, this.f844F, objArr2[0], new Object[0]), 0)) {
                        f834H.set(true);
                        if (objArr.length != 0) {
                            Object obj = objArr[0];
                            if (obj instanceof Runnable) {
                                ((Runnable) obj).run();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void g(Object[] objArr, Object[] objArr2) {
        Object obj;
        String str;
        String d6;
        if (!R1.a.b(this)) {
            try {
                Object h6 = AbstractC1728g.h(0, objArr);
                if (objArr2 != null) {
                    obj = AbstractC1728g.h(1, objArr2);
                } else {
                    obj = null;
                }
                if (obj != null && (obj instanceof List)) {
                    Iterator it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        try {
                            Object i6 = x.i(this.f848d, this.f842D, it.next(), new Object[0]);
                            if (i6 instanceof String) {
                                str = (String) i6;
                            } else {
                                str = null;
                            }
                            if (str != null && (d6 = d(str)) != null) {
                                JSONObject jSONObject = new JSONObject(d6);
                                if (jSONObject.has("productId")) {
                                    String string = jSONObject.getString("productId");
                                    ConcurrentHashMap concurrentHashMap = f838L;
                                    G5.i.e("productId", string);
                                    concurrentHashMap.put(string, jSONObject);
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (h6 != null && (h6 instanceof Runnable)) {
                        ((Runnable) h6).run();
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void h(Object[] objArr, Object[] objArr2) {
        Throwable th;
        Object h6;
        String str;
        if (!R1.a.b(this)) {
            try {
                Object h7 = AbstractC1728g.h(0, objArr);
                if (h7 != null && (h7 instanceof w)) {
                    Object h8 = AbstractC1728g.h(1, objArr);
                    if (h8 instanceof Runnable) {
                        if (objArr2 != null) {
                            try {
                                h6 = AbstractC1728g.h(1, objArr2);
                            } catch (Throwable th2) {
                                th = th2;
                                R1.a.a(th, this);
                            }
                        } else {
                            h6 = null;
                        }
                        if (h6 != null && (h6 instanceof List)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((List) h6).iterator();
                            while (it.hasNext()) {
                                try {
                                    Object i6 = x.i(this.f849e, this.f864u, it.next(), new Object[0]);
                                    if (i6 instanceof String) {
                                        str = (String) i6;
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String string = jSONObject.getString("productId");
                                            if (!f838L.containsKey(string)) {
                                                G5.i.e("productId", string);
                                                arrayList.add(string);
                                            }
                                            if (h7 == w.INAPP) {
                                                ConcurrentHashMap concurrentHashMap = f836J;
                                                G5.i.e("productId", string);
                                                concurrentHashMap.put(string, jSONObject);
                                            } else {
                                                ConcurrentHashMap concurrentHashMap2 = f837K;
                                                G5.i.e("productId", string);
                                                concurrentHashMap2.put(string, jSONObject);
                                            }
                                        }
                                    }
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                if (!arrayList.isEmpty()) {
                                    w wVar = (w) h7;
                                    Runnable runnable = (Runnable) h8;
                                    if (!R1.a.b(this)) {
                                        try {
                                            try {
                                                c(new i(this, runnable, wVar, arrayList, 1));
                                            } catch (Throwable th3) {
                                                th = th3;
                                                R1.a.a(th, this);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                } else {
                                    ((Runnable) h8).run();
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                R1.a.a(th, this);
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
        Object h6;
        String str;
        if (!R1.a.b(this)) {
            try {
                Object h7 = AbstractC1728g.h(0, objArr);
                if (h7 != null && (h7 instanceof w)) {
                    Object h8 = AbstractC1728g.h(1, objArr);
                    if (h8 instanceof Runnable) {
                        if (objArr2 != null) {
                            try {
                                h6 = AbstractC1728g.h(1, objArr2);
                            } catch (Throwable th2) {
                                th = th2;
                                R1.a.a(th, this);
                            }
                        } else {
                            h6 = null;
                        }
                        if (h6 != null && (h6 instanceof List)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((List) h6).iterator();
                            while (it.hasNext()) {
                                Object i6 = x.i(this.f847c, this.f859p, it.next(), new Object[0]);
                                if (i6 instanceof String) {
                                    str = (String) i6;
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String string = jSONObject.getString("productId");
                                        if (!f838L.containsKey(string)) {
                                            G5.i.e("productId", string);
                                            arrayList.add(string);
                                        }
                                        if (h7 == w.INAPP) {
                                            ConcurrentHashMap concurrentHashMap = f836J;
                                            G5.i.e("productId", string);
                                            concurrentHashMap.put(string, jSONObject);
                                        } else {
                                            ConcurrentHashMap concurrentHashMap2 = f837K;
                                            G5.i.e("productId", string);
                                            concurrentHashMap2.put(string, jSONObject);
                                        }
                                    }
                                }
                            }
                            try {
                                if (!arrayList.isEmpty()) {
                                    w wVar = (w) h7;
                                    Runnable runnable = (Runnable) h8;
                                    if (!R1.a.b(this)) {
                                        try {
                                            try {
                                                c(new i(this, runnable, wVar, arrayList, 1));
                                            } catch (Throwable th3) {
                                                th = th3;
                                                R1.a.a(th, this);
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                } else {
                                    ((Runnable) h8).run();
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                th = th;
                                R1.a.a(th, this);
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
