package E1;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import s5.C1686n;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final w f810a;

    /* renamed from: b, reason: collision with root package name */
    public final Runnable f811b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f812c;

    public k(n nVar, w wVar, Runnable runnable) {
        G5.i.f("skuType", wVar);
        this.f812c = nVar;
        this.f810a = wVar;
        this.f811b = runnable;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[Catch: all -> 0x002b, Exception -> 0x0043, TryCatch #1 {all -> 0x002b, blocks: (B:4:0x000a, B:11:0x0025, B:13:0x0032, B:17:0x0038, B:18:0x0043, B:21:0x004f, B:23:0x0053, B:28:0x0064, B:31:0x0074, B:33:0x007f, B:36:0x0086, B:39:0x0092, B:46:0x00a2, B:42:0x00ac, B:59:0x0070, B:65:0x0060, B:68:0x00b6, B:71:0x00be, B:88:0x00de, B:91:0x00e2, B:74:0x00c5, B:82:0x00d8), top: B:3:0x000a, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Method method, Object[] objArr) {
        Object obj2;
        w wVar;
        n nVar;
        Class cls;
        Method method2;
        Object i6;
        String str;
        if (!R1.a.b(this)) {
            try {
                G5.i.f("proxy", obj);
                G5.i.f("method", method);
                if (G5.i.a(method.getName(), "onPurchaseHistoryResponse")) {
                    if (objArr != null) {
                        obj2 = AbstractC1728g.h(1, objArr);
                    } else {
                        obj2 = null;
                    }
                    if (obj2 != null && (obj2 instanceof List)) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = ((List) obj2).iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            wVar = this.f810a;
                            nVar = this.f812c;
                            if (!hasNext) {
                                break;
                            }
                            Object next = it.next();
                            if (!R1.a.b(n.class)) {
                                try {
                                    cls = nVar.f826d;
                                } catch (Throwable th) {
                                    R1.a.a(th, n.class);
                                }
                                if (!R1.a.b(n.class)) {
                                    try {
                                        method2 = nVar.f830h;
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, n.class);
                                    }
                                    i6 = x.i(cls, method2, next, new Object[0]);
                                    if (i6 instanceof String) {
                                        str = (String) i6;
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        JSONObject jSONObject = new JSONObject(str);
                                        if (jSONObject.has("productId")) {
                                            String string = jSONObject.getString("productId");
                                            G5.i.e("skuID", string);
                                            arrayList.add(string);
                                            if (wVar == w.INAPP) {
                                                r rVar = n.f817l;
                                                r.g().put(string, jSONObject);
                                            } else {
                                                r rVar2 = n.f817l;
                                                r.i().put(string, jSONObject);
                                            }
                                        }
                                    }
                                }
                                method2 = null;
                                i6 = x.i(cls, method2, next, new Object[0]);
                                if (i6 instanceof String) {
                                }
                                if (str != null) {
                                }
                            }
                            cls = null;
                            if (!R1.a.b(n.class)) {
                            }
                            method2 = null;
                            i6 = x.i(cls, method2, next, new Object[0]);
                            if (i6 instanceof String) {
                            }
                            if (str != null) {
                            }
                        }
                        boolean isEmpty = arrayList.isEmpty();
                        Runnable runnable = this.f811b;
                        if (!isEmpty) {
                            if (!R1.a.b(n.class)) {
                                try {
                                    if (!R1.a.b(nVar)) {
                                        try {
                                            nVar.c(new i(nVar, runnable, wVar, arrayList, 0));
                                            return;
                                        } catch (Throwable th3) {
                                            R1.a.a(th3, nVar);
                                            return;
                                        }
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    R1.a.a(th4, n.class);
                                    return;
                                }
                            }
                            return;
                        }
                        runnable.run();
                    }
                }
            } catch (Throwable th5) {
                R1.a.a(th5, this);
            }
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Method method, Object[] objArr) {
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
    }
}
