package B2;

import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: g, reason: collision with root package name */
    public static final s f410g = new s();

    /* renamed from: h, reason: collision with root package name */
    public static u f411h;

    /* renamed from: a, reason: collision with root package name */
    public final Class f412a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f413b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f414c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f415d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f416e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f417f;

    public u(Class cls, Class cls2, Method method, Method method2, Method method3, Method method4) {
        this.f412a = cls;
        this.f413b = cls2;
        this.f414c = method;
        this.f415d = method2;
        this.f416e = method3;
        this.f417f = method4;
    }

    public final Object a(w wVar, ArrayList arrayList) {
        Object p9;
        Object p10;
        Class cls = this.f413b;
        if (!O2.a.b(this)) {
            try {
                Object p11 = x.p(this.f412a, this.f414c, null, new Object[0]);
                if (p11 != null && (p9 = x.p(cls, this.f415d, p11, wVar.f421a)) != null && (p10 = x.p(cls, this.f416e, p9, arrayList)) != null) {
                    return x.p(cls, this.f417f, p10, new Object[0]);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
