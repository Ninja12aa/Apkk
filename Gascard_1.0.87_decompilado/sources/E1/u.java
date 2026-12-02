package E1;

import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: g, reason: collision with root package name */
    public static final r f887g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public static u f888h;

    /* renamed from: a, reason: collision with root package name */
    public final Class f889a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f890b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f891c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f892d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f893e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f894f;

    public u(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        this.f889a = cls;
        this.f890b = cls2;
        this.f891c = method;
        this.f892d = method2;
        this.f893e = method3;
        this.f894f = method4;
    }

    public final Object a(w wVar, ArrayList arrayList) {
        Object i6;
        Object i7;
        Class cls = this.f890b;
        if (!R1.a.b(this)) {
            try {
                G5.i.f("productType", wVar);
                Object i8 = x.i(this.f889a, this.f891c, null, new Object[0]);
                if (i8 != null && (i6 = x.i(cls, this.f892d, i8, wVar.a())) != null && (i7 = x.i(cls, this.f893e, i6, arrayList)) != null) {
                    return x.i(cls, this.f894f, i7, new Object[0]);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
