package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: c, reason: collision with root package name */
    public static final U f8909c = new U();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f8911b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final G f8910a = new G();

    public final X a(Class cls) {
        X w9;
        Class cls2;
        AbstractC0389z.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f8911b;
        X x8 = (X) concurrentHashMap.get(cls);
        if (x8 != null) {
            return x8;
        }
        G g2 = this.f8910a;
        g2.getClass();
        Class cls3 = Y.f8919a;
        if (!AbstractC0387x.class.isAssignableFrom(cls) && (cls2 = Y.f8919a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        W a2 = ((F) g2.f8881a).a(cls);
        if ((a2.f8918d & 2) == 2) {
            boolean isAssignableFrom = AbstractC0387x.class.isAssignableFrom(cls);
            AbstractC0387x abstractC0387x = a2.f8915a;
            if (isAssignableFrom) {
                w9 = new P(Y.f8921c, r.f8999a, abstractC0387x);
            } else {
                f0 f0Var = Y.f8920b;
                C0381q c0381q = r.f9000b;
                if (c0381q == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                w9 = new P(f0Var, c0381q, abstractC0387x);
            }
        } else if (AbstractC0387x.class.isAssignableFrom(cls)) {
            C0381q c0381q2 = null;
            Q q4 = S.f8908b;
            D d4 = E.f8878b;
            f0 f0Var2 = Y.f8921c;
            if (B.j.d(a2.a()) != 1) {
                c0381q2 = r.f8999a;
            }
            C0381q c0381q3 = c0381q2;
            K k2 = L.f8889b;
            int[] iArr = O.f8891n;
            if (!(a2 instanceof W)) {
                a2.getClass();
                throw new ClassCastException();
            }
            w9 = O.w(a2, q4, d4, f0Var2, c0381q3, k2);
        } else {
            C0381q c0381q4 = null;
            Q q5 = S.f8907a;
            D d7 = E.f8877a;
            f0 f0Var3 = Y.f8920b;
            if (B.j.d(a2.a()) != 1 && (c0381q4 = r.f9000b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C0381q c0381q5 = c0381q4;
            K k8 = L.f8888a;
            int[] iArr2 = O.f8891n;
            if (!(a2 instanceof W)) {
                a2.getClass();
                throw new ClassCastException();
            }
            w9 = O.w(a2, q5, d7, f0Var3, c0381q5, k8);
        }
        X x9 = (X) concurrentHashMap.putIfAbsent(cls, w9);
        return x9 != null ? x9 : w9;
    }
}
