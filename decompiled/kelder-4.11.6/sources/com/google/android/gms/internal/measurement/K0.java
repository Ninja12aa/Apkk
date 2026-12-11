package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class K0 {

    /* renamed from: c, reason: collision with root package name */
    public static final K0 f7001c = new K0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7003b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final P2 f7002a = new P2(1);

    public final N0 a(Class cls) {
        N0 y6;
        ConcurrentHashMap concurrentHashMap = this.f7003b;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (N0) obj;
        }
        P2 p22 = this.f7002a;
        p22.getClass();
        C0833g0 c0833g0 = O0.f7055a;
        if (!AbstractC0863j0.class.isAssignableFrom(cls)) {
            int i5 = O.f7054a;
        }
        M0 c6 = ((P2) p22.f7075T).c(cls);
        if ((c6.f7036d & 2) == 2) {
            int i6 = O.f7054a;
            C0833g0 c0833g02 = O0.f7055a;
            C0833g0 c0833g03 = AbstractC0793c0.f7264a;
            y6 = new G0(c0833g02, c6.f7033a);
        } else {
            int i7 = O.f7054a;
            int i8 = H0.f6869a;
            int i9 = AbstractC0992x0.f7658a;
            C0833g0 c0833g04 = O0.f7055a;
            C0833g0 c0833g05 = c6.a() + (-1) != 1 ? AbstractC0793c0.f7264a : null;
            int i10 = B0.f6746a;
            y6 = F0.y(c6, c0833g04, c0833g05);
        }
        N0 n02 = (N0) concurrentHashMap.putIfAbsent(cls, y6);
        return n02 != null ? n02 : y6;
    }
}
