package D;

import android.util.Range;
import android.util.Size;
import t.C1737a;

/* renamed from: D.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0091l {

    /* renamed from: f, reason: collision with root package name */
    public static final Range f1130f = new Range(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final Size f1131a;

    /* renamed from: b, reason: collision with root package name */
    public final B.E f1132b;

    /* renamed from: c, reason: collision with root package name */
    public final Range f1133c;

    /* renamed from: d, reason: collision with root package name */
    public final C1737a f1134d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1135e;

    public C0091l(Size size, B.E e6, Range range, C1737a c1737a, boolean z2) {
        this.f1131a = size;
        this.f1132b = e6;
        this.f1133c = range;
        this.f1134d = c1737a;
        this.f1135e = z2;
    }

    public final C.l a() {
        C.l lVar = new C.l();
        lVar.f430T = this.f1131a;
        lVar.f431U = this.f1132b;
        lVar.f432V = this.f1133c;
        lVar.f429S = this.f1134d;
        lVar.f433W = Boolean.valueOf(this.f1135e);
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0091l)) {
            return false;
        }
        C0091l c0091l = (C0091l) obj;
        if (!this.f1131a.equals(c0091l.f1131a) || !this.f1132b.equals(c0091l.f1132b) || !this.f1133c.equals(c0091l.f1133c)) {
            return false;
        }
        C1737a c1737a = c0091l.f1134d;
        C1737a c1737a2 = this.f1134d;
        if (c1737a2 == null) {
            if (c1737a != null) {
                return false;
            }
        } else if (!c1737a2.equals(c1737a)) {
            return false;
        }
        return this.f1135e == c0091l.f1135e;
    }

    public final int hashCode() {
        int hashCode = (((((this.f1131a.hashCode() ^ 1000003) * 1000003) ^ this.f1132b.hashCode()) * 1000003) ^ this.f1133c.hashCode()) * 1000003;
        C1737a c1737a = this.f1134d;
        return ((hashCode ^ (c1737a == null ? 0 : c1737a.hashCode())) * 1000003) ^ (this.f1135e ? 1231 : 1237);
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.f1131a + ", dynamicRange=" + this.f1132b + ", expectedFrameRateRange=" + this.f1133c + ", implementationOptions=" + this.f1134d + ", zslDisabled=" + this.f1135e + "}";
    }
}
