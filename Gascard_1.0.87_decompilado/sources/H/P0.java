package H;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import s5.C1678f;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class P0 {

    /* renamed from: e, reason: collision with root package name */
    public static final J0 f1203e = J0.DEFAULT;

    /* renamed from: f, reason: collision with root package name */
    public static final L0[] f1204f = {L0.S720P_16_9, L0.S1080P_4_3, L0.S1080P_16_9, L0.S1440P_16_9, L0.UHD, L0.X_VGA};

    /* renamed from: g, reason: collision with root package name */
    public static final Object f1205g;

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedHashMap f1206h;

    /* renamed from: a, reason: collision with root package name */
    public final N0 f1207a;

    /* renamed from: b, reason: collision with root package name */
    public final L0 f1208b;

    /* renamed from: c, reason: collision with root package name */
    public final J0 f1209c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1210d;

    static {
        Map e5 = t5.s.e(new C1678f(N0.YUV, 35), new C1678f(N0.JPEG, Integer.valueOf(RecognitionOptions.QR_CODE)), new C1678f(N0.JPEG_R, 4101), new C1678f(N0.RAW, 32), new C1678f(N0.PRIV, 34));
        f1205g = e5;
        Set<Map.Entry> entrySet = e5.entrySet();
        int c6 = t5.s.c(AbstractC1731j.f(entrySet));
        if (c6 < 16) {
            c6 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(c6);
        for (Map.Entry entry : entrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (N0) entry.getKey());
        }
        f1206h = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public P0(N0 n02, L0 l02, J0 j02) {
        int i6;
        G5.i.f("configType", n02);
        G5.i.f("configSize", l02);
        G5.i.f("streamUseCase", j02);
        this.f1207a = n02;
        this.f1208b = l02;
        this.f1209c = j02;
        Integer num = (Integer) f1205g.get(n02);
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = 0;
        }
        this.f1210d = i6;
    }

    public static final P0 a(N0 n02, L0 l02) {
        G5.i.f("type", n02);
        G5.i.f("size", l02);
        return O2.G0.a(n02, l02, f1203e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P0)) {
            return false;
        }
        P0 p02 = (P0) obj;
        if (this.f1207a == p02.f1207a && this.f1208b == p02.f1208b && this.f1209c == p02.f1209c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1209c.hashCode() + ((this.f1208b.hashCode() + (this.f1207a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.f1207a + ", configSize=" + this.f1208b + ", streamUseCase=" + this.f1209c + ')';
    }
}
