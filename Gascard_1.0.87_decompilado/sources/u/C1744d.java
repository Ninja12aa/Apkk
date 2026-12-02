package u;

import android.util.Range;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1744d {

    /* renamed from: a, reason: collision with root package name */
    public final int f13227a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13228b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13229c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13230d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13231e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13232f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f13233g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f13234h;

    /* renamed from: i, reason: collision with root package name */
    public final Range f13235i;
    public final boolean j;

    public C1744d(int i6, boolean z3, int i7, boolean z4, boolean z6, boolean z7, boolean z8, boolean z9, Range range, boolean z10) {
        this.f13227a = i6;
        this.f13228b = z3;
        this.f13229c = i7;
        this.f13230d = z4;
        this.f13231e = z6;
        this.f13232f = z7;
        this.f13233g = z8;
        this.f13234h = z9;
        if (range != null) {
            this.f13235i = range;
            this.j = z10;
            return;
        }
        throw new NullPointerException("Null getTargetFpsRange");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C1744d) {
                C1744d c1744d = (C1744d) obj;
                if (this.f13227a == c1744d.f13227a && this.f13228b == c1744d.f13228b && this.f13229c == c1744d.f13229c && this.f13230d == c1744d.f13230d && this.f13231e == c1744d.f13231e && this.f13232f == c1744d.f13232f && this.f13233g == c1744d.f13233g && this.f13234h == c1744d.f13234h && this.f13235i.equals(c1744d.f13235i) && this.j == c1744d.j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = (this.f13227a ^ 1000003) * 1000003;
        int i13 = 1237;
        if (this.f13228b) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        int i14 = (((i12 ^ i6) * 1000003) ^ this.f13229c) * 1000003;
        if (this.f13230d) {
            i7 = 1231;
        } else {
            i7 = 1237;
        }
        int i15 = (i14 ^ i7) * 1000003;
        if (this.f13231e) {
            i8 = 1231;
        } else {
            i8 = 1237;
        }
        int i16 = (i15 ^ i8) * 1000003;
        if (this.f13232f) {
            i9 = 1231;
        } else {
            i9 = 1237;
        }
        int i17 = (i16 ^ i9) * 1000003;
        if (this.f13233g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i18 = (i17 ^ i10) * 1000003;
        if (this.f13234h) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        int hashCode = (((i18 ^ i11) * 1000003) ^ this.f13235i.hashCode()) * 1000003;
        if (this.j) {
            i13 = 1231;
        }
        return hashCode ^ i13;
    }

    public final String toString() {
        return "FeatureSettings{getCameraMode=" + this.f13227a + ", hasVideoCapture=" + this.f13228b + ", getRequiredMaxBitDepth=" + this.f13229c + ", isPreviewStabilizationOn=" + this.f13230d + ", isUltraHdrOn=" + this.f13231e + ", isHighSpeedOn=" + this.f13232f + ", isFeatureComboInvocation=" + this.f13233g + ", requiresFeatureComboQuery=" + this.f13234h + ", getTargetFpsRange=" + this.f13235i + ", isStrictFpsRequired=" + this.j + "}";
    }
}
