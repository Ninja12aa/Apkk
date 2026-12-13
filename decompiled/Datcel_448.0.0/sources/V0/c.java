package V0;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import v0.C1353P;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class c implements r {

    /* renamed from: a, reason: collision with root package name */
    public final C1353P f6919a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6920b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f6921c;

    /* renamed from: d, reason: collision with root package name */
    public final C1372o[] f6922d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f6923e;

    /* renamed from: f, reason: collision with root package name */
    public int f6924f;

    public c(C1353P c1353p, int[] iArr) {
        int i9 = 0;
        AbstractC1506a.i(iArr.length > 0);
        c1353p.getClass();
        this.f6919a = c1353p;
        int length = iArr.length;
        this.f6920b = length;
        this.f6922d = new C1372o[length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            this.f6922d[i10] = c1353p.f16807d[iArr[i10]];
        }
        Arrays.sort(this.f6922d, new F0.a(9));
        this.f6921c = new int[this.f6920b];
        while (true) {
            int i11 = this.f6920b;
            if (i9 >= i11) {
                this.f6923e = new long[i11];
                return;
            } else {
                this.f6921c[i9] = c1353p.a(this.f6922d[i9]);
                i9++;
            }
        }
    }

    @Override // V0.r
    public final boolean b(int i9, long j9) {
        return this.f6923e[i9] > j9;
    }

    @Override // V0.r
    public final C1372o c(int i9) {
        return this.f6922d[i9];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f6919a.equals(cVar.f6919a) && Arrays.equals(this.f6921c, cVar.f6921c)) {
                return true;
            }
        }
        return false;
    }

    @Override // V0.r
    public final int f(int i9) {
        return this.f6921c[i9];
    }

    @Override // V0.r
    public final int g() {
        return this.f6921c[l()];
    }

    @Override // V0.r
    public final C1353P h() {
        return this.f6919a;
    }

    public final int hashCode() {
        if (this.f6924f == 0) {
            this.f6924f = Arrays.hashCode(this.f6921c) + (System.identityHashCode(this.f6919a) * 31);
        }
        return this.f6924f;
    }

    @Override // V0.r
    public final int i(C1372o c1372o) {
        for (int i9 = 0; i9 < this.f6920b; i9++) {
            if (this.f6922d[i9] == c1372o) {
                return i9;
            }
        }
        return -1;
    }

    @Override // V0.r
    public final C1372o j() {
        return this.f6922d[l()];
    }

    @Override // V0.r
    public final int length() {
        return this.f6921c.length;
    }

    @Override // V0.r
    public final boolean m(int i9, long j9) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean b9 = b(i9, elapsedRealtime);
        int i10 = 0;
        while (i10 < this.f6920b && !b9) {
            b9 = (i10 == i9 || b(i10, elapsedRealtime)) ? false : true;
            i10++;
        }
        if (!b9) {
            return false;
        }
        long[] jArr = this.f6923e;
        long j10 = jArr[i9];
        String str = AbstractC1527v.f17731a;
        long j11 = elapsedRealtime + j9;
        if (((j9 ^ j11) & (elapsedRealtime ^ j11)) < 0) {
            j11 = Long.MAX_VALUE;
        }
        jArr[i9] = Math.max(j10, j11);
        return true;
    }

    @Override // V0.r
    public int t(List list, long j9) {
        return list.size();
    }

    @Override // V0.r
    public final int u(int i9) {
        for (int i10 = 0; i10 < this.f6920b; i10++) {
            if (this.f6921c[i10] == i9) {
                return i10;
            }
        }
        return -1;
    }

    @Override // V0.r
    public void d() {
    }

    @Override // V0.r
    public void e() {
    }

    @Override // V0.r
    public final void a(boolean z8) {
    }

    @Override // V0.r
    public void n(float f9) {
    }
}
