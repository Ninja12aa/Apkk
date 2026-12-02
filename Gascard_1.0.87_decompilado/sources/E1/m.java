package E1;

import O2.AbstractC0394y0;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import s5.C1686n;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f814a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f815b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f816c;

    public /* synthetic */ m(h hVar, Object obj, int i6) {
        this.f814a = i6;
        this.f816c = hVar;
        this.f815b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0078 A[Catch: all -> 0x0031, Exception -> 0x0043, TryCatch #0 {all -> 0x0031, blocks: (B:4:0x0010, B:11:0x002b, B:13:0x0037, B:17:0x003d, B:18:0x0043, B:20:0x0049, B:22:0x004d, B:27:0x005d, B:30:0x006d, B:32:0x0078, B:35:0x007f, B:38:0x008b, B:52:0x0069, B:57:0x0059, B:60:0x009e), top: B:3:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Object obj, Method method, Object[] objArr) {
        Object obj2;
        Class cls;
        Method method2;
        Object i6;
        String str;
        n nVar = (n) this.f816c;
        if (!R1.a.b(this)) {
            try {
                G5.i.f("proxy", obj);
                G5.i.f("m", method);
                if (G5.i.a(method.getName(), "onSkuDetailsResponse")) {
                    if (objArr != null) {
                        obj2 = AbstractC1728g.h(1, objArr);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null && (obj2 instanceof List)) {
                        for (Object obj3 : (List) obj2) {
                            if (!R1.a.b(n.class)) {
                                try {
                                    cls = nVar.f825c;
                                } catch (Throwable th) {
                                    R1.a.a(th, n.class);
                                }
                                if (!R1.a.b(n.class)) {
                                    try {
                                        method2 = nVar.f829g;
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, n.class);
                                    }
                                    i6 = x.i(cls, method2, obj3, new Object[0]);
                                    if (i6 instanceof String) {
                                        str = (String) i6;
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String string = jSONObject.getString("productId");
                                            r rVar = n.f817l;
                                            ConcurrentHashMap h6 = r.h();
                                            G5.i.e("skuID", string);
                                            h6.put(string, jSONObject);
                                        }
                                    }
                                }
                                method2 = null;
                                i6 = x.i(cls, method2, obj3, new Object[0]);
                                if (i6 instanceof String) {
                                }
                                if (str != null) {
                                }
                            }
                            cls = null;
                            if (!R1.a.b(n.class)) {
                            }
                            method2 = null;
                            i6 = x.i(cls, method2, obj3, new Object[0]);
                            if (i6 instanceof String) {
                            }
                            if (str != null) {
                            }
                        }
                        ((Runnable) this.f815b).run();
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object[] objArr2;
        Object[] objArr3;
        Class cls;
        boolean isInstance;
        String str;
        switch (this.f814a) {
            case 0:
                if (R1.a.b(this)) {
                    return null;
                }
                try {
                    a(obj, method, objArr);
                    return C1686n.f12852a;
                } catch (Throwable th) {
                    R1.a.a(th, this);
                    return null;
                }
            case 1:
                Object[] objArr4 = (Object[]) this.f815b;
                o oVar = (o) this.f816c;
                G5.i.f("proxy", obj);
                G5.i.f("m", method);
                String name = method.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1642587947:
                            if (name.equals("onPurchaseHistoryResponse") && !R1.a.b(o.class)) {
                                try {
                                    oVar.h(objArr4, objArr);
                                    return null;
                                } catch (Throwable th2) {
                                    R1.a.a(th2, o.class);
                                    return null;
                                }
                            }
                            return null;
                        case -1599362358:
                            if (name.equals("onQueryPurchasesResponse") && !R1.a.b(o.class)) {
                                try {
                                    oVar.i(objArr4, objArr);
                                    return null;
                                } catch (Throwable th3) {
                                    R1.a.a(th3, o.class);
                                    return null;
                                }
                            }
                            return null;
                        case -79406125:
                            if (name.equals("onBillingSetupFinished") && !R1.a.b(o.class)) {
                                try {
                                    oVar.f(objArr4, objArr);
                                    return null;
                                } catch (Throwable th4) {
                                    R1.a.a(th4, o.class);
                                    return null;
                                }
                            }
                            return null;
                        case 1227540564:
                            if (name.equals("onBillingServiceDisconnected") && !R1.a.b(o.class)) {
                                try {
                                    if (!R1.a.b(oVar)) {
                                        try {
                                            o.f834H.set(false);
                                            return null;
                                        } catch (Throwable th5) {
                                            R1.a.a(th5, oVar);
                                            return null;
                                        }
                                    }
                                    return null;
                                } catch (Throwable th6) {
                                    R1.a.a(th6, o.class);
                                    return null;
                                }
                            }
                            return null;
                        case 1940131955:
                            if (name.equals("onProductDetailsResponse") && !R1.a.b(o.class)) {
                                try {
                                    oVar.g(objArr4, objArr);
                                    return null;
                                } catch (Throwable th7) {
                                    R1.a.a(th7, o.class);
                                    return null;
                                }
                            }
                            return null;
                        default:
                            return null;
                    }
                }
                return null;
            default:
                Y0.b bVar = (Y0.b) this.f816c;
                G5.i.f("obj", obj);
                G5.i.f("method", method);
                Object obj2 = null;
                r2 = null;
                r2 = null;
                r2 = null;
                String str2 = null;
                boolean z3 = false;
                if (G5.i.a(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                    G5.e eVar = (G5.e) this.f815b;
                    Object obj3 = objArr[0];
                    Class cls2 = eVar.f1124a;
                    G5.i.f("jClass", cls2);
                    Map map = G5.e.f1121b;
                    G5.i.d("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>", map);
                    Integer num = (Integer) map.get(cls2);
                    if (num != null) {
                        isInstance = G5.t.c(num.intValue(), obj3);
                    } else {
                        if (cls2.isPrimitive()) {
                            cls = AbstractC0394y0.a(G5.q.a(cls2));
                        } else {
                            cls = cls2;
                        }
                        isInstance = cls.isInstance(obj3);
                    }
                    if (!isInstance) {
                        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
                        HashMap hashMap = G5.e.f1122c;
                        if (!cls2.isAnonymousClass() && !cls2.isLocalClass()) {
                            if (cls2.isArray()) {
                                Class<?> componentType = cls2.getComponentType();
                                if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                                    str2 = str.concat("Array");
                                }
                                if (str2 == null) {
                                    str2 = "kotlin.Array";
                                }
                            } else {
                                str2 = (String) hashMap.get(cls2.getName());
                                if (str2 == null) {
                                    str2 = cls2.getCanonicalName();
                                }
                            }
                        }
                        sb.append(str2);
                        throw new ClassCastException(sb.toString());
                    }
                    G5.i.d("null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast", obj3);
                    bVar.invoke(obj3);
                    return C1686n.f12852a;
                }
                if (G5.i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                    objArr2 = true;
                } else {
                    objArr2 = false;
                }
                if (objArr2 != false) {
                    if (objArr != null) {
                        obj2 = objArr[0];
                    }
                    if (obj == obj2) {
                        z3 = true;
                    }
                    return Boolean.valueOf(z3);
                }
                if (G5.i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                    objArr3 = true;
                } else {
                    objArr3 = false;
                }
                if (objArr3 != false) {
                    return Integer.valueOf(bVar.hashCode());
                }
                if (G5.i.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                    z3 = true;
                }
                if (z3) {
                    return bVar.toString();
                }
                throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    public m(G5.e eVar, Y0.b bVar) {
        this.f814a = 2;
        this.f815b = eVar;
        this.f816c = bVar;
    }
}
