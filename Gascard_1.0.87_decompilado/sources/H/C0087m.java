package H;

import android.util.Size;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0087m {

    /* renamed from: a, reason: collision with root package name */
    public final Size f1347a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1348b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f1349c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f1350d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f1351e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f1352f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f1353g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1354h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f1355i;

    public C0087m(Size size, HashMap hashMap, Size size2, HashMap hashMap2, Size size3, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6) {
        if (size != null) {
            this.f1347a = size;
            this.f1348b = hashMap;
            if (size2 != null) {
                this.f1349c = size2;
                this.f1350d = hashMap2;
                if (size3 != null) {
                    this.f1351e = size3;
                    this.f1352f = hashMap3;
                    this.f1353g = hashMap4;
                    this.f1354h = hashMap5;
                    this.f1355i = hashMap6;
                    return;
                }
                throw new NullPointerException("Null recordSize");
            }
            throw new NullPointerException("Null previewSize");
        }
        throw new NullPointerException("Null analysisSize");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0087m) {
                C0087m c0087m = (C0087m) obj;
                if (this.f1347a.equals(c0087m.f1347a) && this.f1348b.equals(c0087m.f1348b) && this.f1349c.equals(c0087m.f1349c) && this.f1350d.equals(c0087m.f1350d) && this.f1351e.equals(c0087m.f1351e) && this.f1352f.equals(c0087m.f1352f) && this.f1353g.equals(c0087m.f1353g) && this.f1354h.equals(c0087m.f1354h) && this.f1355i.equals(c0087m.f1355i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f1347a.hashCode() ^ 1000003) * 1000003) ^ this.f1348b.hashCode()) * 1000003) ^ this.f1349c.hashCode()) * 1000003) ^ this.f1350d.hashCode()) * 1000003) ^ this.f1351e.hashCode()) * 1000003) ^ this.f1352f.hashCode()) * 1000003) ^ this.f1353g.hashCode()) * 1000003) ^ this.f1354h.hashCode()) * 1000003) ^ this.f1355i.hashCode();
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f1347a + ", s720pSizeMap=" + this.f1348b + ", previewSize=" + this.f1349c + ", s1440pSizeMap=" + this.f1350d + ", recordSize=" + this.f1351e + ", maximumSizeMap=" + this.f1352f + ", maximum4x3SizeMap=" + this.f1353g + ", maximum16x9SizeMap=" + this.f1354h + ", ultraMaximumSizeMap=" + this.f1355i + "}";
    }
}
