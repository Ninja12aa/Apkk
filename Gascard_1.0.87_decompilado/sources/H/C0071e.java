package H;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071e {

    /* renamed from: a, reason: collision with root package name */
    public final P0 f1289a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1290b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f1291c;

    /* renamed from: d, reason: collision with root package name */
    public final B.E f1292d;

    /* renamed from: e, reason: collision with root package name */
    public final List f1293e;

    /* renamed from: f, reason: collision with root package name */
    public final U f1294f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1295g;

    /* renamed from: h, reason: collision with root package name */
    public final Range f1296h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1297i;

    public C0071e(P0 p02, int i6, Size size, B.E e5, List list, U u6, int i7, Range range, boolean z3) {
        this.f1289a = p02;
        this.f1290b = i6;
        if (size != null) {
            this.f1291c = size;
            if (e5 != null) {
                this.f1292d = e5;
                if (list != null) {
                    this.f1293e = list;
                    this.f1294f = u6;
                    this.f1295g = i7;
                    if (range != null) {
                        this.f1296h = range;
                        this.f1297i = z3;
                        return;
                    }
                    throw new NullPointerException("Null targetFrameRate");
                }
                throw new NullPointerException("Null captureTypes");
            }
            throw new NullPointerException("Null dynamicRange");
        }
        throw new NullPointerException("Null size");
    }

    public final boolean equals(Object obj) {
        U u6;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0071e) {
            C0071e c0071e = (C0071e) obj;
            U u7 = c0071e.f1294f;
            if (this.f1289a.equals(c0071e.f1289a) && this.f1290b == c0071e.f1290b && this.f1291c.equals(c0071e.f1291c) && this.f1292d.equals(c0071e.f1292d) && this.f1293e.equals(c0071e.f1293e) && ((u6 = this.f1294f) != null ? u6.equals(u7) : u7 == null) && this.f1295g == c0071e.f1295g && this.f1296h.equals(c0071e.f1296h) && this.f1297i == c0071e.f1297i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i6;
        int hashCode2 = (((((((((this.f1289a.hashCode() ^ 1000003) * 1000003) ^ this.f1290b) * 1000003) ^ this.f1291c.hashCode()) * 1000003) ^ this.f1292d.hashCode()) * 1000003) ^ this.f1293e.hashCode()) * 1000003;
        U u6 = this.f1294f;
        if (u6 == null) {
            hashCode = 0;
        } else {
            hashCode = u6.hashCode();
        }
        int hashCode3 = (((((hashCode2 ^ hashCode) * 1000003) ^ this.f1295g) * 1000003) ^ this.f1296h.hashCode()) * 1000003;
        if (this.f1297i) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode3 ^ i6;
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f1289a + ", imageFormat=" + this.f1290b + ", size=" + this.f1291c + ", dynamicRange=" + this.f1292d + ", captureTypes=" + this.f1293e + ", implementationOptions=" + this.f1294f + ", sessionType=" + this.f1295g + ", targetFrameRate=" + this.f1296h + ", strictFrameRateRequired=" + this.f1297i + "}";
    }
}
