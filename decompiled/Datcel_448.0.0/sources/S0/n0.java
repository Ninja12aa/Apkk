package S0;

import C0.z0;
import java.util.ArrayList;
import org.apache.tika.utils.StringUtils;
import v0.C1353P;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n0 implements H {

    /* renamed from: c, reason: collision with root package name */
    public static final t0 f6118c = new t0(new C1353P(StringUtils.EMPTY, p0.f6133w));

    /* renamed from: a, reason: collision with root package name */
    public final long f6119a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6120b = new ArrayList();

    public n0(long j9) {
        this.f6119a = j9;
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        return AbstractC1527v.j(j9, 0L, this.f6119a);
    }

    @Override // S0.l0
    public final boolean c() {
        return false;
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        g2.f(this);
    }

    @Override // S0.l0
    public final long l() {
        return Long.MIN_VALUE;
    }

    @Override // S0.H
    public final long m() {
        return -9223372036854775807L;
    }

    @Override // S0.H
    public final t0 n() {
        return f6118c;
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        return false;
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        long j10 = AbstractC1527v.j(j9, 0L, this.f6119a);
        for (int i9 = 0; i9 < rVarArr.length; i9++) {
            j0 j0Var = j0VarArr[i9];
            ArrayList arrayList = this.f6120b;
            if (j0Var != null && (rVarArr[i9] == null || !zArr[i9])) {
                arrayList.remove(j0Var);
                j0VarArr[i9] = null;
            }
            if (j0VarArr[i9] == null && rVarArr[i9] != null) {
                o0 o0Var = new o0(this.f6119a);
                o0Var.b(j10);
                arrayList.add(o0Var);
                j0VarArr[i9] = o0Var;
                zArr2[i9] = true;
            }
        }
        return j10;
    }

    @Override // S0.l0
    public final long s() {
        return Long.MIN_VALUE;
    }

    @Override // S0.H
    public final long u(long j9) {
        long j10 = AbstractC1527v.j(j9, 0L, this.f6119a);
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f6120b;
            if (i9 >= arrayList.size()) {
                return j10;
            }
            ((o0) arrayList.get(i9)).b(j10);
            i9++;
        }
    }

    @Override // S0.H
    public final void t() {
    }

    @Override // S0.H
    public final void v(long j9) {
    }

    @Override // S0.l0
    public final void x(long j9) {
    }
}
