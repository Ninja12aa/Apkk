package E2;

import B2.v;
import java.util.HashMap;
import u7.AbstractC1330t;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public final class b {
    public static final HashMap m = s.C(new C1496e("embedding.weight", "embed.weight"), new C1496e("dense1.weight", "fc1.weight"), new C1496e("dense2.weight", "fc2.weight"), new C1496e("dense3.weight", "fc3.weight"), new C1496e("dense1.bias", "fc1.bias"), new C1496e("dense2.bias", "fc2.bias"), new C1496e("dense3.bias", "fc3.bias"));

    /* renamed from: a, reason: collision with root package name */
    public final a f2026a;

    /* renamed from: b, reason: collision with root package name */
    public final a f2027b;

    /* renamed from: c, reason: collision with root package name */
    public final a f2028c;

    /* renamed from: d, reason: collision with root package name */
    public final a f2029d;

    /* renamed from: e, reason: collision with root package name */
    public final a f2030e;

    /* renamed from: f, reason: collision with root package name */
    public final a f2031f;

    /* renamed from: g, reason: collision with root package name */
    public final a f2032g;

    /* renamed from: h, reason: collision with root package name */
    public final a f2033h;

    /* renamed from: i, reason: collision with root package name */
    public final a f2034i;

    /* renamed from: j, reason: collision with root package name */
    public final a f2035j;

    /* renamed from: k, reason: collision with root package name */
    public final a f2036k;
    public final HashMap l;

    public b(HashMap hashMap) {
        Object obj = hashMap.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2026a = (a) obj;
        Object obj2 = hashMap.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2027b = e.N((a) obj2);
        Object obj3 = hashMap.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2028c = e.N((a) obj3);
        Object obj4 = hashMap.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2029d = e.N((a) obj4);
        Object obj5 = hashMap.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2030e = (a) obj5;
        Object obj6 = hashMap.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2031f = (a) obj6;
        Object obj7 = hashMap.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2032g = (a) obj7;
        Object obj8 = hashMap.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2033h = e.M((a) obj8);
        Object obj9 = hashMap.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2034i = e.M((a) obj9);
        Object obj10 = hashMap.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2035j = (a) obj10;
        Object obj11 = hashMap.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f2036k = (a) obj11;
        this.l = new HashMap();
        for (String str : t2.c.A(v.c(1), v.c(2))) {
            String c3 = AbstractC1330t.c(str, ".weight");
            String c9 = AbstractC1330t.c(str, ".bias");
            a aVar = (a) hashMap.get(c3);
            a aVar2 = (a) hashMap.get(c9);
            if (aVar != null) {
                this.l.put(c3, e.M(aVar));
            }
            if (aVar2 != null) {
                this.l.put(c9, aVar2);
            }
        }
    }

    public final a a(a aVar, String[] strArr, String str) {
        HashMap hashMap = this.l;
        if (!O2.a.b(this)) {
            try {
                a g2 = e.g(e.l(strArr, this.f2026a), this.f2027b);
                e.d(g2, this.f2030e);
                e.F(g2);
                a g9 = e.g(g2, this.f2028c);
                e.d(g9, this.f2031f);
                e.F(g9);
                a v9 = e.v(g9, 2);
                a g10 = e.g(v9, this.f2029d);
                e.d(g10, this.f2032g);
                e.F(g10);
                a v10 = e.v(g2, g2.f2023a[1]);
                a v11 = e.v(v9, v9.f2023a[1]);
                a v12 = e.v(g10, g10.f2023a[1]);
                e.m(v10);
                e.m(v11);
                e.m(v12);
                a k2 = e.k(e.f(new a[]{v10, v11, v12, aVar}), this.f2033h, this.f2035j);
                e.F(k2);
                a k8 = e.k(k2, this.f2034i, this.f2036k);
                e.F(k8);
                a aVar2 = (a) hashMap.get(str.concat(".weight"));
                a aVar3 = (a) hashMap.get(str.concat(".bias"));
                if (aVar2 != null && aVar3 != null) {
                    a k9 = e.k(k8, aVar2, aVar3);
                    e.J(k9);
                    return k9;
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
