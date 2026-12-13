package v0;

import java.util.Arrays;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public final int f16849a;

    /* renamed from: b, reason: collision with root package name */
    public final C1353P f16850b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16851c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f16852d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f16853e;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
    }

    public V(C1353P c1353p, boolean z8, int[] iArr, boolean[] zArr) {
        int i9 = c1353p.f16804a;
        this.f16849a = i9;
        boolean z9 = false;
        AbstractC1506a.c(i9 == iArr.length && i9 == zArr.length);
        this.f16850b = c1353p;
        if (z8 && i9 > 1) {
            z9 = true;
        }
        this.f16851c = z9;
        this.f16852d = (int[]) iArr.clone();
        this.f16853e = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass()) {
            V v9 = (V) obj;
            if (this.f16851c == v9.f16851c && this.f16850b.equals(v9.f16850b) && Arrays.equals(this.f16852d, v9.f16852d) && Arrays.equals(this.f16853e, v9.f16853e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16853e) + ((Arrays.hashCode(this.f16852d) + (((this.f16850b.hashCode() * 31) + (this.f16851c ? 1 : 0)) * 31)) * 31);
    }
}
