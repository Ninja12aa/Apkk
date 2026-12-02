package androidx.datastore.preferences.protobuf;

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: c, reason: collision with root package name */
    public static final Z f5873c = new Z();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f5875b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final K f5874a = new K();

    public final c0 a(Class cls) {
        c0 w6;
        Class cls2;
        D.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.f5875b;
        c0 c0Var = (c0) concurrentHashMap.get(cls);
        if (c0Var == null) {
            K k6 = this.f5874a;
            k6.getClass();
            Class cls3 = d0.f5890a;
            if (!B.class.isAssignableFrom(cls) && (cls2 = d0.f5890a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            }
            b0 a6 = ((J) k6.f5844a).a(cls);
            int i6 = a6.f5883d;
            AbstractC0678a abstractC0678a = a6.f5880a;
            if ((i6 & 2) == 2) {
                if (B.class.isAssignableFrom(cls)) {
                    w6 = new U(d0.f5892c, r.f5961a, abstractC0678a);
                } else {
                    i0 i0Var = d0.f5891b;
                    C0694q c0694q = r.f5962b;
                    if (c0694q != null) {
                        w6 = new U(i0Var, c0694q, abstractC0678a);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
            } else if (B.class.isAssignableFrom(cls)) {
                C0694q c0694q2 = null;
                V v6 = W.f5872b;
                G g6 = H.f5840b;
                k0 k0Var = d0.f5892c;
                if (I.f5841a[a6.a().ordinal()] != 1) {
                    c0694q2 = r.f5961a;
                }
                C0694q c0694q3 = c0694q2;
                O o6 = P.f5852b;
                if (a6 instanceof b0) {
                    w6 = T.w(a6, v6, g6, k0Var, c0694q3, o6);
                } else {
                    int[] iArr = T.f5854n;
                    a6.getClass();
                    throw new ClassCastException();
                }
            } else {
                C0694q c0694q4 = null;
                V v7 = W.f5871a;
                G g7 = H.f5839a;
                i0 i0Var2 = d0.f5891b;
                if (I.f5841a[a6.a().ordinal()] == 1 || (c0694q4 = r.f5962b) != null) {
                    C0694q c0694q5 = c0694q4;
                    O o7 = P.f5851a;
                    if (a6 instanceof b0) {
                        w6 = T.w(a6, v7, g7, i0Var2, c0694q5, o7);
                    } else {
                        int[] iArr2 = T.f5854n;
                        a6.getClass();
                        throw new ClassCastException();
                    }
                } else {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            }
            c0 c0Var2 = (c0) concurrentHashMap.putIfAbsent(cls, w6);
            if (c0Var2 != null) {
                return c0Var2;
            }
            return w6;
        }
        return c0Var;
    }
}
