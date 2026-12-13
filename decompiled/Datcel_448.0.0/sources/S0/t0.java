package S0;

import org.apache.tika.utils.StringUtils;
import v0.C1353P;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: d, reason: collision with root package name */
    public static final t0 f6165d = new t0(new C1353P[0]);

    /* renamed from: a, reason: collision with root package name */
    public final int f6166a;

    /* renamed from: b, reason: collision with root package name */
    public final x4.i0 f6167b;

    /* renamed from: c, reason: collision with root package name */
    public int f6168c;

    static {
        AbstractC1527v.F(0);
    }

    public t0(C1353P... c1353pArr) {
        this.f6167b = AbstractC1451L.E(c1353pArr);
        this.f6166a = c1353pArr.length;
        int i9 = 0;
        while (true) {
            x4.i0 i0Var = this.f6167b;
            if (i9 >= i0Var.f17554d) {
                return;
            }
            int i10 = i9 + 1;
            for (int i11 = i10; i11 < i0Var.f17554d; i11++) {
                if (((C1353P) i0Var.get(i9)).equals(i0Var.get(i11))) {
                    AbstractC1506a.n("TrackGroupArray", StringUtils.EMPTY, new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i9 = i10;
        }
    }

    public final C1353P a(int i9) {
        return (C1353P) this.f6167b.get(i9);
    }

    public final int b(C1353P c1353p) {
        int indexOf = this.f6167b.indexOf(c1353p);
        if (indexOf >= 0) {
            return indexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f6166a == t0Var.f6166a && this.f6167b.equals(t0Var.f6167b);
    }

    public final int hashCode() {
        if (this.f6168c == 0) {
            this.f6168c = this.f6167b.hashCode();
        }
        return this.f6168c;
    }

    public final String toString() {
        return this.f6167b.toString();
    }
}
