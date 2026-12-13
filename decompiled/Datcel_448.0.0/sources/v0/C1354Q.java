package v0;

import java.util.Collections;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1527v;

/* renamed from: v0.Q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1354Q {

    /* renamed from: a, reason: collision with root package name */
    public final C1353P f16809a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1451L f16810b;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
    }

    public C1354Q(C1353P c1353p, int i9) {
        i0 H8 = AbstractC1451L.H(Integer.valueOf(i9));
        if (!H8.isEmpty() && (((Integer) Collections.min(H8)).intValue() < 0 || ((Integer) Collections.max(H8)).intValue() >= c1353p.f16804a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f16809a = c1353p;
        this.f16810b = AbstractC1451L.D(H8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1354Q.class == obj.getClass()) {
            C1354Q c1354q = (C1354Q) obj;
            if (this.f16809a.equals(c1354q.f16809a) && this.f16810b.equals(c1354q.f16810b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f16810b.hashCode() * 31) + this.f16809a.hashCode();
    }
}
