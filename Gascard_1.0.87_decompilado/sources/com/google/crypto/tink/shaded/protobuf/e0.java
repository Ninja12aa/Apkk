package com.google.crypto.tink.shaded.protobuf;

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f7004c = new e0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7006b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final P f7005a = new P();

    public final h0 a(Class cls) {
        d0 d0Var;
        h0 B6;
        d0 d0Var2;
        Class cls2;
        F.a("messageType", cls);
        ConcurrentHashMap concurrentHashMap = this.f7006b;
        h0 h0Var = (h0) concurrentHashMap.get(cls);
        if (h0Var == null) {
            P p6 = this.f7005a;
            p6.getClass();
            Class cls3 = i0.f7027a;
            if (!A.class.isAssignableFrom(cls) && (cls2 = i0.f7027a) != null && !cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            }
            g0 a6 = ((O) p6.f6974a).a(cls);
            int i6 = a6.f7016d;
            AbstractC0873a abstractC0873a = a6.f7013a;
            if ((i6 & 2) == 2) {
                if (A.class.isAssignableFrom(cls)) {
                    B6 = new Y(i0.f7030d, r.f7060a, abstractC0873a);
                } else {
                    k0 k0Var = i0.f7028b;
                    C0889q c0889q = r.f7061b;
                    if (c0889q != null) {
                        B6 = new Y(k0Var, c0889q, abstractC0873a);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                }
            } else if (A.class.isAssignableFrom(cls)) {
                if ((a6.f7016d & 1) == 1) {
                    d0Var2 = d0.PROTO2;
                } else {
                    d0Var2 = d0.PROTO3;
                }
                if (d0Var2 == d0.PROTO2) {
                    B6 = X.B(a6, a0.f6999b, M.f6971b, i0.f7030d, r.f7060a, T.f6978b);
                } else {
                    B6 = X.B(a6, a0.f6999b, M.f6971b, i0.f7030d, null, T.f6978b);
                }
            } else {
                if ((a6.f7016d & 1) == 1) {
                    d0Var = d0.PROTO2;
                } else {
                    d0Var = d0.PROTO3;
                }
                if (d0Var == d0.PROTO2) {
                    Z z3 = a0.f6998a;
                    K k6 = M.f6970a;
                    k0 k0Var2 = i0.f7028b;
                    C0889q c0889q2 = r.f7061b;
                    if (c0889q2 != null) {
                        B6 = X.B(a6, z3, k6, k0Var2, c0889q2, T.f6977a);
                    } else {
                        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                    }
                } else {
                    B6 = X.B(a6, a0.f6998a, M.f6970a, i0.f7029c, null, T.f6977a);
                }
            }
            h0 h0Var2 = (h0) concurrentHashMap.putIfAbsent(cls, B6);
            if (h0Var2 != null) {
                return h0Var2;
            }
            return B6;
        }
        return h0Var;
    }
}
