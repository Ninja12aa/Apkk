package H1;

import B.AbstractC0025m0;
import java.util.HashMap;
import s5.C1678f;
import t5.s;
import t5.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap f1387m = s.b(new C1678f("embedding.weight", "embed.weight"), new C1678f("dense1.weight", "fc1.weight"), new C1678f("dense2.weight", "fc2.weight"), new C1678f("dense3.weight", "fc3.weight"), new C1678f("dense1.bias", "fc1.bias"), new C1678f("dense2.bias", "fc2.bias"), new C1678f("dense3.bias", "fc3.bias"));

    /* renamed from: a, reason: collision with root package name */
    public final a f1388a;

    /* renamed from: b, reason: collision with root package name */
    public final a f1389b;

    /* renamed from: c, reason: collision with root package name */
    public final a f1390c;

    /* renamed from: d, reason: collision with root package name */
    public final a f1391d;

    /* renamed from: e, reason: collision with root package name */
    public final a f1392e;

    /* renamed from: f, reason: collision with root package name */
    public final a f1393f;

    /* renamed from: g, reason: collision with root package name */
    public final a f1394g;

    /* renamed from: h, reason: collision with root package name */
    public final a f1395h;

    /* renamed from: i, reason: collision with root package name */
    public final a f1396i;
    public final a j;

    /* renamed from: k, reason: collision with root package name */
    public final a f1397k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f1398l;

    public b(HashMap hashMap) {
        Object obj = hashMap.get("embed.weight");
        if (obj != null) {
            this.f1388a = (a) obj;
            Object obj2 = hashMap.get("convs.0.weight");
            if (obj2 != null) {
                this.f1389b = h.m((a) obj2);
                Object obj3 = hashMap.get("convs.1.weight");
                if (obj3 != null) {
                    this.f1390c = h.m((a) obj3);
                    Object obj4 = hashMap.get("convs.2.weight");
                    if (obj4 != null) {
                        this.f1391d = h.m((a) obj4);
                        Object obj5 = hashMap.get("convs.0.bias");
                        if (obj5 != null) {
                            this.f1392e = (a) obj5;
                            Object obj6 = hashMap.get("convs.1.bias");
                            if (obj6 != null) {
                                this.f1393f = (a) obj6;
                                Object obj7 = hashMap.get("convs.2.bias");
                                if (obj7 != null) {
                                    this.f1394g = (a) obj7;
                                    Object obj8 = hashMap.get("fc1.weight");
                                    if (obj8 != null) {
                                        this.f1395h = h.l((a) obj8);
                                        Object obj9 = hashMap.get("fc2.weight");
                                        if (obj9 != null) {
                                            this.f1396i = h.l((a) obj9);
                                            Object obj10 = hashMap.get("fc1.bias");
                                            if (obj10 != null) {
                                                this.j = (a) obj10;
                                                Object obj11 = hashMap.get("fc2.bias");
                                                if (obj11 != null) {
                                                    this.f1397k = (a) obj11;
                                                    this.f1398l = new HashMap();
                                                    for (String str : v.c(d.MTML_INTEGRITY_DETECT.a(), d.MTML_APP_EVENT_PREDICTION.a())) {
                                                        String l4 = AbstractC0025m0.l(str, ".weight");
                                                        String l6 = AbstractC0025m0.l(str, ".bias");
                                                        a aVar = (a) hashMap.get(l4);
                                                        a aVar2 = (a) hashMap.get(l6);
                                                        if (aVar != null) {
                                                            this.f1398l.put(l4, h.l(aVar));
                                                        }
                                                        if (aVar2 != null) {
                                                            this.f1398l.put(l6, aVar2);
                                                        }
                                                    }
                                                    return;
                                                }
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    throw new IllegalStateException("Required value was null.");
                                }
                                throw new IllegalStateException("Required value was null.");
                            }
                            throw new IllegalStateException("Required value was null.");
                        }
                        throw new IllegalStateException("Required value was null.");
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final a a(a aVar, String[] strArr, String str) {
        HashMap hashMap = this.f1398l;
        if (!R1.a.b(this)) {
            try {
                a d6 = h.d(h.f(strArr, this.f1388a), this.f1389b);
                h.a(d6, this.f1392e);
                h.j(d6);
                a d7 = h.d(d6, this.f1390c);
                h.a(d7, this.f1393f);
                h.j(d7);
                a h6 = h.h(d7, 2);
                a d8 = h.d(h6, this.f1391d);
                h.a(d8, this.f1394g);
                h.j(d8);
                a h7 = h.h(d6, d6.f1384a[1]);
                a h8 = h.h(h6, h6.f1384a[1]);
                a h9 = h.h(d8, d8.f1384a[1]);
                h.g(h7);
                h.g(h8);
                h.g(h9);
                a e5 = h.e(h.c(new a[]{h7, h8, h9, aVar}), this.f1395h, this.j);
                h.j(e5);
                a e6 = h.e(e5, this.f1396i, this.f1397k);
                h.j(e6);
                a aVar2 = (a) hashMap.get(str.concat(".weight"));
                a aVar3 = (a) hashMap.get(str.concat(".bias"));
                if (aVar2 != null && aVar3 != null) {
                    a e7 = h.e(e6, aVar2, aVar3);
                    h.k(e7);
                    return e7;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
