package V;

import B.AbstractC0020i;
import C0.C0058o;
import android.util.Range;
import java.util.Arrays;

/* renamed from: V.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0196l {

    /* renamed from: e, reason: collision with root package name */
    public static final Range f3376e = new Range(0, Integer.MAX_VALUE);

    /* renamed from: f, reason: collision with root package name */
    public static final Range f3377f = new Range(0, Integer.MAX_VALUE);

    /* renamed from: g, reason: collision with root package name */
    public static final U.g f3378g;

    /* renamed from: a, reason: collision with root package name */
    public final U.g f3379a;

    /* renamed from: b, reason: collision with root package name */
    public final Range f3380b;

    /* renamed from: c, reason: collision with root package name */
    public final Range f3381c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3382d;

    static {
        C0192h c0192h = C0192h.f3346f;
        f3378g = U.g.g(Arrays.asList(c0192h, C0192h.f3345e, C0192h.f3344d), new C0187c(c0192h, 1));
    }

    public C0196l(U.g gVar, Range range, Range range2, int i5) {
        this.f3379a = gVar;
        this.f3380b = range;
        this.f3381c = range2;
        this.f3382d = i5;
    }

    public static C0058o a() {
        C0058o c0058o = new C0058o();
        U.g gVar = f3378g;
        if (gVar == null) {
            throw new NullPointerException("Null qualitySelector");
        }
        c0058o.f700S = gVar;
        Range range = f3376e;
        if (range == null) {
            throw new NullPointerException("Null frameRate");
        }
        c0058o.f701T = range;
        Range range2 = f3377f;
        if (range2 == null) {
            throw new NullPointerException("Null bitrate");
        }
        c0058o.f702U = range2;
        c0058o.f703V = -1;
        return c0058o;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0196l) {
            C0196l c0196l = (C0196l) obj;
            if (this.f3379a.equals(c0196l.f3379a) && this.f3380b.equals(c0196l.f3380b) && this.f3381c.equals(c0196l.f3381c) && this.f3382d == c0196l.f3382d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f3379a.hashCode() ^ 1000003) * 1000003) ^ this.f3380b.hashCode()) * 1000003) ^ this.f3381c.hashCode()) * 1000003) ^ this.f3382d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoSpec{qualitySelector=");
        sb.append(this.f3379a);
        sb.append(", frameRate=");
        sb.append(this.f3380b);
        sb.append(", bitrate=");
        sb.append(this.f3381c);
        sb.append(", aspectRatio=");
        return AbstractC0020i.k(sb, this.f3382d, "}");
    }
}
