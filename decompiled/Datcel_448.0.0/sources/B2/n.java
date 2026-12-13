package B2;

import d2.C0647b;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import x7.C1502k;

/* loaded from: classes.dex */
public final class n implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f340a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f341b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f342c;

    public /* synthetic */ n(i iVar, Object obj, int i9) {
        this.f340a = i9;
        this.f342c = iVar;
        this.f341b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078 A[Catch: all -> 0x002d, Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:22:0x0049, B:28:0x005d, B:31:0x006d, B:33:0x0078, B:36:0x007f, B:39:0x008b, B:53:0x0069, B:58:0x0059), top: B:21:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Object proxy, Method m, Object[] objArr) {
        boolean b9;
        o oVar;
        Class cls;
        Method method;
        String str;
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(proxy, "proxy");
            kotlin.jvm.internal.k.f(m, "m");
            if (kotlin.jvm.internal.k.a(m.getName(), "onSkuDetailsResponse")) {
                Object F5 = objArr != null ? y7.f.F(1, objArr) : null;
                if (F5 != null && (F5 instanceof List)) {
                    for (Object obj : (List) F5) {
                        try {
                            b9 = O2.a.b(o.class);
                            oVar = (o) this.f342c;
                        } catch (Exception unused) {
                        }
                        if (!b9) {
                            try {
                                cls = oVar.f349c;
                            } catch (Throwable th) {
                                O2.a.a(th, o.class);
                            }
                            if (!O2.a.b(o.class)) {
                                try {
                                    method = oVar.f353g;
                                } catch (Throwable th2) {
                                    O2.a.a(th2, o.class);
                                }
                                Object p9 = x.p(cls, method, obj, new Object[0]);
                                str = p9 instanceof String ? (String) p9 : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        s sVar = o.l;
                                        ConcurrentHashMap h9 = s.h();
                                        kotlin.jvm.internal.k.e(skuID, "skuID");
                                        h9.put(skuID, jSONObject);
                                    }
                                }
                            }
                            method = null;
                            Object p92 = x.p(cls, method, obj, new Object[0]);
                            if (p92 instanceof String) {
                            }
                            if (str != null) {
                            }
                        }
                        cls = null;
                        if (!O2.a.b(o.class)) {
                        }
                        method = null;
                        Object p922 = x.p(cls, method, obj, new Object[0]);
                        if (p922 instanceof String) {
                        }
                        if (str != null) {
                        }
                    }
                    ((Runnable) this.f341b).run();
                }
            }
        } catch (Throwable th3) {
            O2.a.a(th3, this);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method m, Object[] objArr) {
        switch (this.f340a) {
            case 0:
                if (O2.a.b(this)) {
                    return null;
                }
                try {
                    a(proxy, m, objArr);
                    return C1502k.f17666a;
                } catch (Throwable th) {
                    O2.a.a(th, this);
                    return null;
                }
            case 1:
                kotlin.jvm.internal.k.f(proxy, "proxy");
                kotlin.jvm.internal.k.f(m, "m");
                String name = m.getName();
                if (name == null) {
                    return null;
                }
                int hashCode = name.hashCode();
                Object[] objArr2 = (Object[]) this.f341b;
                p pVar = (p) this.f342c;
                switch (hashCode) {
                    case -1642587947:
                        if (!name.equals("onPurchaseHistoryResponse") || O2.a.b(p.class)) {
                            return null;
                        }
                        try {
                            pVar.h(objArr2, objArr);
                            return null;
                        } catch (Throwable th2) {
                            O2.a.a(th2, p.class);
                            return null;
                        }
                    case -1599362358:
                        if (!name.equals("onQueryPurchasesResponse") || O2.a.b(p.class)) {
                            return null;
                        }
                        try {
                            pVar.i(objArr2, objArr);
                            return null;
                        } catch (Throwable th3) {
                            O2.a.a(th3, p.class);
                            return null;
                        }
                    case -79406125:
                        if (!name.equals("onBillingSetupFinished") || O2.a.b(p.class)) {
                            return null;
                        }
                        try {
                            pVar.f(objArr2, objArr);
                            return null;
                        } catch (Throwable th4) {
                            O2.a.a(th4, p.class);
                            return null;
                        }
                    case 1227540564:
                        if (!name.equals("onBillingServiceDisconnected") || O2.a.b(p.class)) {
                            return null;
                        }
                        try {
                            pVar.getClass();
                            if (O2.a.b(pVar)) {
                                return null;
                            }
                            try {
                                p.f359H.set(false);
                                return null;
                            } catch (Throwable th5) {
                                O2.a.a(th5, pVar);
                                return null;
                            }
                        } catch (Throwable th6) {
                            O2.a.a(th6, p.class);
                            return null;
                        }
                    case 1940131955:
                        if (!name.equals("onProductDetailsResponse") || O2.a.b(p.class)) {
                            return null;
                        }
                        try {
                            pVar.g(objArr2, objArr);
                            return null;
                        } catch (Throwable th7) {
                            O2.a.a(th7, p.class);
                            return null;
                        }
                    default:
                        return null;
                }
            default:
                kotlin.jvm.internal.k.f(proxy, "obj");
                kotlin.jvm.internal.k.f(m, "method");
                boolean a2 = kotlin.jvm.internal.k.a(m.getName(), "accept");
                C0647b c0647b = (C0647b) this.f342c;
                if (a2 && objArr != null && objArr.length == 1) {
                    Object obj = objArr[0];
                    kotlin.jvm.internal.e eVar = (kotlin.jvm.internal.e) this.f341b;
                    if (eVar.d(obj)) {
                        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
                        c0647b.invoke(obj);
                        return C1502k.f17666a;
                    }
                    throw new ClassCastException("Value cannot be cast to " + eVar.b());
                }
                if (kotlin.jvm.internal.k.a(m.getName(), "equals") && m.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                    return Boolean.valueOf(proxy == objArr[0]);
                }
                if (kotlin.jvm.internal.k.a(m.getName(), "hashCode") && m.getReturnType().equals(Integer.TYPE) && objArr == null) {
                    return Integer.valueOf(c0647b.hashCode());
                }
                if (kotlin.jvm.internal.k.a(m.getName(), "toString") && m.getReturnType().equals(String.class) && objArr == null) {
                    return c0647b.toString();
                }
                throw new UnsupportedOperationException("Unexpected method call object:" + proxy + ", method: " + m + ", args: " + objArr);
        }
    }

    public n(kotlin.jvm.internal.e eVar, C0647b c0647b) {
        this.f340a = 2;
        this.f341b = eVar;
        this.f342c = c0647b;
    }
}
