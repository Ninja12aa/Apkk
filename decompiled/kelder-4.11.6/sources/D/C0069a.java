package D;

import android.util.Range;
import android.util.Size;
import java.util.List;
import t.C1737a;

/* renamed from: D.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0069a {

    /* renamed from: a, reason: collision with root package name */
    public final C0093m f1038a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1039b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f1040c;

    /* renamed from: d, reason: collision with root package name */
    public final B.E f1041d;

    /* renamed from: e, reason: collision with root package name */
    public final List f1042e;

    /* renamed from: f, reason: collision with root package name */
    public final C1737a f1043f;

    /* renamed from: g, reason: collision with root package name */
    public final Range f1044g;

    public C0069a(C0093m c0093m, int i5, Size size, B.E e6, List list, C1737a c1737a, Range range) {
        if (c0093m == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.f1038a = c0093m;
        this.f1039b = i5;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.f1040c = size;
        if (e6 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.f1041d = e6;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.f1042e = list;
        this.f1043f = c1737a;
        this.f1044g = range;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0069a)) {
            return false;
        }
        C0069a c0069a = (C0069a) obj;
        if (!this.f1038a.equals(c0069a.f1038a) || this.f1039b != c0069a.f1039b || !this.f1040c.equals(c0069a.f1040c) || !this.f1041d.equals(c0069a.f1041d) || !this.f1042e.equals(c0069a.f1042e)) {
            return false;
        }
        C1737a c1737a = c0069a.f1043f;
        C1737a c1737a2 = this.f1043f;
        if (c1737a2 == null) {
            if (c1737a != null) {
                return false;
            }
        } else if (!c1737a2.equals(c1737a)) {
            return false;
        }
        Range range = c0069a.f1044g;
        Range range2 = this.f1044g;
        return range2 == null ? range == null : range2.equals(range);
    }

    public final int hashCode() {
        int hashCode = (((((((((this.f1038a.hashCode() ^ 1000003) * 1000003) ^ this.f1039b) * 1000003) ^ this.f1040c.hashCode()) * 1000003) ^ this.f1041d.hashCode()) * 1000003) ^ this.f1042e.hashCode()) * 1000003;
        C1737a c1737a = this.f1043f;
        int hashCode2 = (hashCode ^ (c1737a == null ? 0 : c1737a.hashCode())) * 1000003;
        Range range = this.f1044g;
        return hashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f1038a + ", imageFormat=" + this.f1039b + ", size=" + this.f1040c + ", dynamicRange=" + this.f1041d + ", captureTypes=" + this.f1042e + ", implementationOptions=" + this.f1043f + ", targetFrameRate=" + this.f1044g + "}";
    }
}
