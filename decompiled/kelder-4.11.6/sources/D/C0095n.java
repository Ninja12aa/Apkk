package D;

import android.util.Size;
import java.util.HashMap;

/* renamed from: D.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0095n {

    /* renamed from: a, reason: collision with root package name */
    public final Size f1146a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f1147b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f1148c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f1149d;

    /* renamed from: e, reason: collision with root package name */
    public final Size f1150e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f1151f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f1152g;

    public C0095n(Size size, HashMap hashMap, Size size2, HashMap hashMap2, Size size3, HashMap hashMap3, HashMap hashMap4) {
        if (size == null) {
            throw new NullPointerException("Null analysisSize");
        }
        this.f1146a = size;
        this.f1147b = hashMap;
        if (size2 == null) {
            throw new NullPointerException("Null previewSize");
        }
        this.f1148c = size2;
        this.f1149d = hashMap2;
        if (size3 == null) {
            throw new NullPointerException("Null recordSize");
        }
        this.f1150e = size3;
        this.f1151f = hashMap3;
        this.f1152g = hashMap4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0095n)) {
            return false;
        }
        C0095n c0095n = (C0095n) obj;
        return this.f1146a.equals(c0095n.f1146a) && this.f1147b.equals(c0095n.f1147b) && this.f1148c.equals(c0095n.f1148c) && this.f1149d.equals(c0095n.f1149d) && this.f1150e.equals(c0095n.f1150e) && this.f1151f.equals(c0095n.f1151f) && this.f1152g.equals(c0095n.f1152g);
    }

    public final int hashCode() {
        return ((((((((((((this.f1146a.hashCode() ^ 1000003) * 1000003) ^ this.f1147b.hashCode()) * 1000003) ^ this.f1148c.hashCode()) * 1000003) ^ this.f1149d.hashCode()) * 1000003) ^ this.f1150e.hashCode()) * 1000003) ^ this.f1151f.hashCode()) * 1000003) ^ this.f1152g.hashCode();
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f1146a + ", s720pSizeMap=" + this.f1147b + ", previewSize=" + this.f1148c + ", s1440pSizeMap=" + this.f1149d + ", recordSize=" + this.f1150e + ", maximumSizeMap=" + this.f1151f + ", ultraMaximumSizeMap=" + this.f1152g + "}";
    }
}
