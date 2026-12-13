package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a0 f10838c = new a0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10840b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final M f10839a = new M();

    public final d0 a(Class cls) {
        d0 B8;
        Class cls2;
        B.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f10840b;
        d0 d0Var = (d0) concurrentHashMap.get(cls);
        if (d0Var != null) {
            return d0Var;
        }
        M m = this.f10839a;
        m.getClass();
        Class cls3 = e0.f10854a;
        if (!AbstractC0607x.class.isAssignableFrom(cls) && (cls2 = e0.f10854a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        c0 a2 = ((L) m.f10813a).a(cls);
        if ((a2.f10850d & 2) == 2) {
            boolean isAssignableFrom = AbstractC0607x.class.isAssignableFrom(cls);
            AbstractC0585a abstractC0585a = a2.f10847a;
            if (isAssignableFrom) {
                B8 = new V(e0.f10857d, r.f10908a, abstractC0585a);
            } else {
                h0 h0Var = e0.f10855b;
                C0601q c0601q = r.f10909b;
                if (c0601q == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                B8 = new V(h0Var, c0601q, abstractC0585a);
            }
        } else if (AbstractC0607x.class.isAssignableFrom(cls)) {
            B8 = (a2.f10850d & 1) == 1 ? U.B(a2, X.f10837b, J.f10810b, e0.f10857d, r.f10908a, P.f10817b) : U.B(a2, X.f10837b, J.f10810b, e0.f10857d, null, P.f10817b);
        } else if ((a2.f10850d & 1) == 1) {
            W w9 = X.f10836a;
            H h9 = J.f10809a;
            h0 h0Var2 = e0.f10855b;
            C0601q c0601q2 = r.f10909b;
            if (c0601q2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            B8 = U.B(a2, w9, h9, h0Var2, c0601q2, P.f10816a);
        } else {
            B8 = U.B(a2, X.f10836a, J.f10809a, e0.f10856c, null, P.f10816a);
        }
        d0 d0Var2 = (d0) concurrentHashMap.putIfAbsent(cls, B8);
        return d0Var2 != null ? d0Var2 : B8;
    }
}
