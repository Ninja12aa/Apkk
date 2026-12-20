package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V1 f19195c = new V1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f19197b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F1 f19196a = new F1();

    private V1() {
    }

    public final InterfaceC2263g2 a(Class cls) {
        Charset charset = C2312q1.f19299a;
        if (cls == null) {
            throw new NullPointerException("messageType");
        }
        ConcurrentHashMap concurrentHashMap = this.f19197b;
        InterfaceC2263g2 interfaceC2263g2I = (InterfaceC2263g2) concurrentHashMap.get(cls);
        if (interfaceC2263g2I == null) {
            F1 f10 = this.f19196a;
            f10.getClass();
            C2332u2 c2332u2 = C2268h2.f19250a;
            AbstractC2272i1.class.isAssignableFrom(cls);
            K1 k1A = f10.f19143a.a(cls);
            if (k1A.zzb()) {
                interfaceC2263g2I = R1.i(C2268h2.f19250a, X0.f19205a, k1A.zza());
            } else {
                interfaceC2263g2I = Q1.u(k1A, U1.f19194a, B1.f19129a, C2268h2.f19250a, k1A.zzc() + (-1) != 1 ? X0.f19205a : null, J1.f19152a);
            }
            InterfaceC2263g2 interfaceC2263g2 = (InterfaceC2263g2) concurrentHashMap.putIfAbsent(cls, interfaceC2263g2I);
            if (interfaceC2263g2 != null) {
                return interfaceC2263g2;
            }
        }
        return interfaceC2263g2I;
    }
}
