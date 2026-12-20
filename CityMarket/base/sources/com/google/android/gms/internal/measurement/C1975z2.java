package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1975z2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1975z2 f18520b = new C1975z2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f18521a = new ConcurrentHashMap();

    private C1975z2() {
        int i10 = I1.f17480a;
    }

    public static C1975z2 a() {
        return f18520b;
    }

    public final C2 b(Class cls) {
        C2 c2Y;
        ConcurrentHashMap concurrentHashMap = this.f18521a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (C2) obj;
        }
        int i10 = C1585c1.f17929a;
        if (!O1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            InterfaceC1772n2 interfaceC1772n2 = (InterfaceC1772n2) O1.s(cls.asSubclass(O1.class)).x(3);
            if (interfaceC1772n2.zza()) {
                c2Y = C1890u2.j(D2.f17340a, D1.f17339a, interfaceC1772n2.zzb());
            } else {
                c2Y = C1873t2.y(interfaceC1772n2, C1924w2.f18439a, C1654g2.f18019a, D2.f17340a, interfaceC1772n2.zzc() + (-1) != 1 ? D1.f17339a : null, C1755m2.f18154a);
            }
            C2 c10 = (C2) concurrentHashMap.putIfAbsent(cls, c2Y);
            return c10 != null ? c10 : c2Y;
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
