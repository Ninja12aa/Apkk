package B2;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import x7.C1502k;

/* loaded from: classes.dex */
public final class l implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final w f336a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f337b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f338c;

    public l(o oVar, w wVar, Runnable runnable) {
        this.f338c = oVar;
        this.f336a = wVar;
        this.f337b = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[Catch: all -> 0x002b, Exception -> 0x0043, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x000a, B:11:0x0025, B:13:0x0032, B:17:0x0038, B:18:0x0043, B:21:0x004f, B:23:0x0053, B:28:0x0064, B:31:0x0074, B:33:0x007f, B:36:0x0086, B:39:0x0092, B:46:0x00a2, B:42:0x00ac, B:59:0x0070, B:65:0x0060, B:68:0x00b6, B:71:0x00be, B:88:0x00e1, B:91:0x00e5, B:74:0x00c5, B:82:0x00db), top: B:3:0x000a, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object proxy, Method method, Object[] objArr) {
        w wVar;
        o oVar;
        Class cls;
        Method method2;
        String str;
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(proxy, "proxy");
            kotlin.jvm.internal.k.f(method, "method");
            if (kotlin.jvm.internal.k.a(method.getName(), "onPurchaseHistoryResponse")) {
                Object F5 = objArr != null ? y7.f.F(1, objArr) : null;
                if (F5 != null && (F5 instanceof List)) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((List) F5).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        wVar = this.f336a;
                        oVar = this.f338c;
                        if (!hasNext) {
                            break;
                        }
                        Object next = it.next();
                        if (!O2.a.b(o.class)) {
                            try {
                                cls = oVar.f350d;
                            } catch (Throwable th) {
                                O2.a.a(th, o.class);
                            }
                            if (!O2.a.b(o.class)) {
                                try {
                                    method2 = oVar.f354h;
                                } catch (Throwable th2) {
                                    O2.a.a(th2, o.class);
                                }
                                Object p9 = x.p(cls, method2, next, new Object[0]);
                                str = p9 instanceof String ? (String) p9 : null;
                                if (str != null) {
                                    JSONObject jSONObject = new JSONObject(str);
                                    if (jSONObject.has("productId")) {
                                        String skuID = jSONObject.getString("productId");
                                        kotlin.jvm.internal.k.e(skuID, "skuID");
                                        arrayList.add(skuID);
                                        if (wVar == w.INAPP) {
                                            s sVar = o.l;
                                            s.g().put(skuID, jSONObject);
                                        } else {
                                            s sVar2 = o.l;
                                            s.i().put(skuID, jSONObject);
                                        }
                                    }
                                }
                            }
                            method2 = null;
                            Object p92 = x.p(cls, method2, next, new Object[0]);
                            if (p92 instanceof String) {
                            }
                            if (str != null) {
                            }
                        }
                        cls = null;
                        if (!O2.a.b(o.class)) {
                        }
                        method2 = null;
                        Object p922 = x.p(cls, method2, next, new Object[0]);
                        if (p922 instanceof String) {
                        }
                        if (str != null) {
                        }
                    }
                    boolean isEmpty = arrayList.isEmpty();
                    Runnable runnable = this.f337b;
                    if (isEmpty) {
                        runnable.run();
                        return;
                    }
                    if (O2.a.b(o.class)) {
                        return;
                    }
                    try {
                        oVar.getClass();
                        if (O2.a.b(oVar)) {
                            return;
                        }
                        try {
                            oVar.c(new A6.k(oVar, runnable, wVar, arrayList, 1));
                        } catch (Throwable th3) {
                            O2.a.a(th3, oVar);
                        }
                    } catch (Throwable th4) {
                        O2.a.a(th4, o.class);
                    }
                }
            }
        } catch (Throwable th5) {
            O2.a.a(th5, this);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            a(obj, method, objArr);
            return C1502k.f17666a;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
