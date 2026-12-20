package p107gc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: gc.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2726e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, C2726e1> f28213b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28214a;

    static {
        HashMap map = new HashMap();
        map.put(a(32, 67, "SHA-256"), new C2726e1(16777217, "WOTSP_SHA2-256_W16"));
        map.put(a(64, 131, "SHA-512"), new C2726e1(33554434, "WOTSP_SHA2-512_W16"));
        map.put(a(32, 67, "SHAKE128"), new C2726e1(50331651, "WOTSP_SHAKE128_W16"));
        map.put(a(64, 131, "SHAKE256"), new C2726e1(67108868, "WOTSP_SHAKE256_W16"));
        f28213b = Collections.unmodifiableMap(map);
    }

    private C2726e1(int i10, String str) {
        this.f28214a = str;
    }

    public static String a(int i10, int i11, String str) {
        return str + "-" + i10 + "-16-" + i11;
    }

    public final String toString() {
        return this.f28214a;
    }
}
