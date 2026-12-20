package p107gc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: gc.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2708b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, C2708b1> f28143b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28144a;

    static {
        HashMap map = new HashMap();
        map.put(a("SHA-256", 32, 16, 67, 10), new C2708b1(16777217, "XMSS_SHA2-256_W16_H10"));
        map.put(a("SHA-256", 32, 16, 67, 16), new C2708b1(33554434, "XMSS_SHA2-256_W16_H16"));
        map.put(a("SHA-256", 32, 16, 67, 20), new C2708b1(50331651, "XMSS_SHA2-256_W16_H20"));
        map.put(a("SHA-512", 64, 16, 131, 10), new C2708b1(67108868, "XMSS_SHA2-512_W16_H10"));
        map.put(a("SHA-512", 64, 16, 131, 16), new C2708b1(83886085, "XMSS_SHA2-512_W16_H16"));
        map.put(a("SHA-512", 64, 16, 131, 20), new C2708b1(100663302, "XMSS_SHA2-512_W16_H20"));
        map.put(a("SHAKE128", 32, 16, 67, 10), new C2708b1(117440519, "XMSS_SHAKE128_W16_H10"));
        map.put(a("SHAKE128", 32, 16, 67, 16), new C2708b1(134217736, "XMSS_SHAKE128_W16_H16"));
        map.put(a("SHAKE128", 32, 16, 67, 20), new C2708b1(150994953, "XMSS_SHAKE128_W16_H20"));
        map.put(a("SHAKE256", 64, 16, 131, 10), new C2708b1(167772170, "XMSS_SHAKE256_W16_H10"));
        map.put(a("SHAKE256", 64, 16, 131, 16), new C2708b1(184549387, "XMSS_SHAKE256_W16_H16"));
        map.put(a("SHAKE256", 64, 16, 131, 20), new C2708b1(201326604, "XMSS_SHAKE256_W16_H20"));
        f28143b = Collections.unmodifiableMap(map);
    }

    private C2708b1(int i10, String str) {
        this.f28144a = str;
    }

    public static String a(String str, int i10, int i11, int i12, int i13) {
        return str + "-" + i10 + "-" + i11 + "-" + i12 + "-" + i13;
    }

    public final String toString() {
        return this.f28144a;
    }
}
