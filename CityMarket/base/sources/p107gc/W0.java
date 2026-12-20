package p107gc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p183l7.h;

/* JADX INFO: loaded from: classes3.dex */
public final class W0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, W0> f28059b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28060a;

    static {
        HashMap map = new HashMap();
        map.put(a(32, "SHA-256", 16, 67, 20, 2), new W0(16777217, "XMSSMT_SHA2-256_W16_H20_D2"));
        map.put(a(32, "SHA-256", 16, 67, 20, 4), new W0(16777217, "XMSSMT_SHA2-256_W16_H20_D4"));
        map.put(a(32, "SHA-256", 16, 67, 40, 2), new W0(16777217, "XMSSMT_SHA2-256_W16_H40_D2"));
        map.put(a(32, "SHA-256", 16, 67, 40, 2), new W0(16777217, "XMSSMT_SHA2-256_W16_H40_D4"));
        map.put(a(32, "SHA-256", 16, 67, 40, 4), new W0(16777217, "XMSSMT_SHA2-256_W16_H40_D8"));
        map.put(a(32, "SHA-256", 16, 67, 60, 8), new W0(16777217, "XMSSMT_SHA2-256_W16_H60_D3"));
        map.put(a(32, "SHA-256", 16, 67, 60, 6), new W0(16777217, "XMSSMT_SHA2-256_W16_H60_D6"));
        map.put(a(32, "SHA-256", 16, 67, 60, 12), new W0(16777217, "XMSSMT_SHA2-256_W16_H60_D12"));
        map.put(a(64, "SHA2-512", 16, 131, 20, 2), new W0(16777217, "XMSSMT_SHA2-512_W16_H20_D2"));
        map.put(a(64, "SHA2-512", 16, 131, 20, 4), new W0(16777217, "XMSSMT_SHA2-512_W16_H20_D4"));
        map.put(a(64, "SHA2-512", 16, 131, 40, 2), new W0(16777217, "XMSSMT_SHA2-512_W16_H40_D2"));
        map.put(a(64, "SHA2-512", 16, 131, 40, 4), new W0(16777217, "XMSSMT_SHA2-512_W16_H40_D4"));
        map.put(a(64, "SHA2-512", 16, 131, 40, 8), new W0(16777217, "XMSSMT_SHA2-512_W16_H40_D8"));
        map.put(a(64, "SHA2-512", 16, 131, 60, 3), new W0(16777217, "XMSSMT_SHA2-512_W16_H60_D3"));
        map.put(a(64, "SHA2-512", 16, 131, 60, 6), new W0(16777217, "XMSSMT_SHA2-512_W16_H60_D6"));
        map.put(a(64, "SHA2-512", 16, 131, 60, 12), new W0(16777217, "XMSSMT_SHA2-512_W16_H60_D12"));
        map.put(a(32, "SHAKE128", 16, 67, 20, 2), new W0(16777217, "XMSSMT_SHAKE128_W16_H20_D2"));
        map.put(a(32, "SHAKE128", 16, 67, 20, 4), new W0(16777217, "XMSSMT_SHAKE128_W16_H20_D4"));
        map.put(a(32, "SHAKE128", 16, 67, 40, 2), new W0(16777217, "XMSSMT_SHAKE128_W16_H40_D2"));
        map.put(a(32, "SHAKE128", 16, 67, 40, 4), new W0(16777217, "XMSSMT_SHAKE128_W16_H40_D4"));
        map.put(a(32, "SHAKE128", 16, 67, 40, 8), new W0(16777217, "XMSSMT_SHAKE128_W16_H40_D8"));
        map.put(a(32, "SHAKE128", 16, 67, 60, 3), new W0(16777217, "XMSSMT_SHAKE128_W16_H60_D3"));
        map.put(a(32, "SHAKE128", 16, 67, 60, 6), new W0(16777217, "XMSSMT_SHAKE128_W16_H60_D6"));
        map.put(a(32, "SHAKE128", 16, 67, 60, 12), new W0(16777217, "XMSSMT_SHAKE128_W16_H60_D12"));
        map.put(a(64, "SHAKE256", 16, 131, 20, 2), new W0(16777217, "XMSSMT_SHAKE256_W16_H20_D2"));
        map.put(a(64, "SHAKE256", 16, 131, 20, 4), new W0(16777217, "XMSSMT_SHAKE256_W16_H20_D4"));
        map.put(a(64, "SHAKE256", 16, 131, 40, 2), new W0(16777217, "XMSSMT_SHAKE256_W16_H40_D2"));
        map.put(a(64, "SHAKE256", 16, 131, 40, 4), new W0(16777217, "XMSSMT_SHAKE256_W16_H40_D4"));
        map.put(a(64, "SHAKE256", 16, 131, 40, 8), new W0(16777217, "XMSSMT_SHAKE256_W16_H40_D8"));
        map.put(a(64, "SHAKE256", 16, 131, 60, 3), new W0(16777217, "XMSSMT_SHAKE256_W16_H60_D3"));
        map.put(a(64, "SHAKE256", 16, 131, 60, 6), new W0(16777217, "XMSSMT_SHAKE256_W16_H60_D6"));
        map.put(a(64, "SHAKE256", 16, 131, 60, 12), new W0(16777217, "XMSSMT_SHAKE256_W16_H60_D12"));
        f28059b = Collections.unmodifiableMap(map);
    }

    private W0(int i10, String str) {
        this.f28060a = str;
    }

    public static String a(int i10, String str, int i11, int i12, int i13, int i14) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-");
        sb2.append(i10);
        sb2.append("-");
        sb2.append(i11);
        sb2.append("-");
        sb2.append(i12);
        sb2.append("-");
        sb2.append(i13);
        return h.i(sb2, "-", i14);
    }

    public final String toString() {
        return this.f28060a;
    }
}
