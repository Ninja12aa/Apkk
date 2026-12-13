package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.protobuf.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0618c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C0618c0 f11338c = new C0618c0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f11340b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final O f11339a = new O();

    public final InterfaceC0622e0 a(Class cls) {
        InterfaceC0622e0 u6;
        Class cls2;
        Charset charset = D.f11274a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f11340b;
        InterfaceC0622e0 interfaceC0622e0 = (InterfaceC0622e0) concurrentHashMap.get(cls);
        if (interfaceC0622e0 != null) {
            return interfaceC0622e0;
        }
        O o8 = this.f11339a;
        o8.getClass();
        Class cls3 = f0.f11348a;
        if (!AbstractC0639w.class.isAssignableFrom(cls) && (cls2 = f0.f11348a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
        }
        C0620d0 a2 = ((N) o8.f11311a).a(cls);
        if ((a2.f11344d & 2) == 2) {
            boolean isAssignableFrom = AbstractC0639w.class.isAssignableFrom(cls);
            AbstractC0639w abstractC0639w = a2.f11341a;
            if (isAssignableFrom) {
                u6 = new X(f0.f11350c, AbstractC0633p.f11383a, abstractC0639w);
            } else {
                n0 n0Var = f0.f11349b;
                C0632o c0632o = AbstractC0633p.f11384b;
                if (c0632o == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                u6 = new X(n0Var, c0632o, abstractC0639w);
            }
        } else if (AbstractC0639w.class.isAssignableFrom(cls)) {
            u6 = B.j.d(a2.a()) != 1 ? W.u(a2, Z.f11334b, L.f11308b, f0.f11350c, AbstractC0633p.f11383a, T.f11316b) : W.u(a2, Z.f11334b, L.f11308b, f0.f11350c, null, T.f11316b);
        } else if (B.j.d(a2.a()) != 1) {
            Y y8 = Z.f11333a;
            J j9 = L.f11307a;
            n0 n0Var2 = f0.f11349b;
            C0632o c0632o2 = AbstractC0633p.f11384b;
            if (c0632o2 == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            u6 = W.u(a2, y8, j9, n0Var2, c0632o2, T.f11315a);
        } else {
            u6 = W.u(a2, Z.f11333a, L.f11307a, f0.f11349b, null, T.f11315a);
        }
        InterfaceC0622e0 interfaceC0622e02 = (InterfaceC0622e0) concurrentHashMap.putIfAbsent(cls, u6);
        return interfaceC0622e02 != null ? interfaceC0622e02 : u6;
    }
}
