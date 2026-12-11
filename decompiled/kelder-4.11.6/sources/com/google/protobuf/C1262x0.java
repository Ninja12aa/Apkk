package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1262x0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1262x0 f8423c = new C1262x0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f8425b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final C1229g0 f8424a = new C1229g0();

    public final A0 a(Class cls) {
        A0 C4;
        Class cls2;
        V.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f8425b;
        A0 a02 = (A0) concurrentHashMap.get(cls);
        if (a02 != null) {
            return a02;
        }
        C1229g0 c1229g0 = this.f8424a;
        c1229g0.getClass();
        Class cls3 = B0.f8247a;
        if (!I.class.isAssignableFrom(cls) && (cls2 = B0.f8247a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C1266z0 a3 = ((C1227f0) c1229g0.f8348a).a(cls);
        if ((a3.f8436d & 2) == 2) {
            boolean isAssignableFrom = I.class.isAssignableFrom(cls);
            InterfaceC1245o0 interfaceC1245o0 = a3.f8433a;
            if (isAssignableFrom) {
                C4 = new C1252s0(B0.f8249c, AbstractC1263y.f8426a, interfaceC1245o0);
            } else {
                J0 j02 = B0.f8248b;
                C1261x c1261x = AbstractC1263y.f8427b;
                if (c1261x == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                C4 = new C1252s0(j02, c1261x, interfaceC1245o0);
            }
        } else if (I.class.isAssignableFrom(cls)) {
            C4 = AbstractC1781v.j(a3.a()) != 1 ? C1250r0.C(a3, AbstractC1256u0.f8419b, AbstractC1223d0.f8336b, B0.f8249c, AbstractC1263y.f8426a, AbstractC1239l0.f8370b) : C1250r0.C(a3, AbstractC1256u0.f8419b, AbstractC1223d0.f8336b, B0.f8249c, null, AbstractC1239l0.f8370b);
        } else if (AbstractC1781v.j(a3.a()) != 1) {
            C1254t0 c1254t0 = AbstractC1256u0.f8418a;
            C1219b0 c1219b0 = AbstractC1223d0.f8335a;
            J0 j03 = B0.f8248b;
            C1261x c1261x2 = AbstractC1263y.f8427b;
            if (c1261x2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            C4 = C1250r0.C(a3, c1254t0, c1219b0, j03, c1261x2, AbstractC1239l0.f8369a);
        } else {
            C4 = C1250r0.C(a3, AbstractC1256u0.f8418a, AbstractC1223d0.f8335a, B0.f8248b, null, AbstractC1239l0.f8369a);
        }
        A0 a03 = (A0) concurrentHashMap.putIfAbsent(cls, C4);
        return a03 != null ? a03 : C4;
    }

    public final A0 b(Object obj) {
        return a(obj.getClass());
    }
}
