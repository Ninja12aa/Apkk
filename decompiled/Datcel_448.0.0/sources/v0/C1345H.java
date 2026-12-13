package v0;

import android.util.SparseBooleanArray;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: v0.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1345H {

    /* renamed from: a, reason: collision with root package name */
    public final C1370m f16767a;

    static {
        new SparseBooleanArray();
        AbstractC1506a.i(!false);
        AbstractC1527v.F(0);
    }

    public C1345H(C1370m c1370m) {
        this.f16767a = c1370m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1345H) {
            return this.f16767a.equals(((C1345H) obj).f16767a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16767a.f16905a.hashCode();
    }
}
