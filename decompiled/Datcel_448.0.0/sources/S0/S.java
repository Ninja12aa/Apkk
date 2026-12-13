package S0;

import C0.z0;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import v0.C1353P;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class S implements H, G {

    /* renamed from: a, reason: collision with root package name */
    public final H[] f5920a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean[] f5921b;

    /* renamed from: c, reason: collision with root package name */
    public final IdentityHashMap f5922c;

    /* renamed from: d, reason: collision with root package name */
    public final i4.e f5923d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f5924e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f5925f = new HashMap();

    /* renamed from: t, reason: collision with root package name */
    public G f5926t;

    /* renamed from: u, reason: collision with root package name */
    public t0 f5927u;

    /* renamed from: v, reason: collision with root package name */
    public H[] f5928v;

    /* renamed from: w, reason: collision with root package name */
    public C0264n f5929w;

    public S(i4.e eVar, long[] jArr, H... hArr) {
        this.f5923d = eVar;
        this.f5920a = hArr;
        eVar.getClass();
        C1448I c1448i = AbstractC1451L.f17499b;
        x4.i0 i0Var = x4.i0.f17552e;
        this.f5929w = new C0264n(i0Var, i0Var);
        this.f5922c = new IdentityHashMap();
        this.f5928v = new H[0];
        this.f5921b = new boolean[hArr.length];
        for (int i9 = 0; i9 < hArr.length; i9++) {
            long j9 = jArr[i9];
            if (j9 != 0) {
                this.f5921b[i9] = true;
                this.f5920a[i9] = new s0(hArr[i9], j9);
            }
        }
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        H[] hArr = this.f5928v;
        return (hArr.length > 0 ? hArr[0] : this.f5920a[0]).b(j9, z0Var);
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f5929w.c();
    }

    @Override // S0.G
    public final void f(H h9) {
        ArrayList arrayList = this.f5924e;
        arrayList.remove(h9);
        if (arrayList.isEmpty()) {
            H[] hArr = this.f5920a;
            int i9 = 0;
            for (H h10 : hArr) {
                i9 += h10.n().f6166a;
            }
            C1353P[] c1353pArr = new C1353P[i9];
            int i10 = 0;
            for (int i11 = 0; i11 < hArr.length; i11++) {
                t0 n2 = hArr[i11].n();
                int i12 = n2.f6166a;
                int i13 = 0;
                while (i13 < i12) {
                    C1353P a2 = n2.a(i13);
                    int i14 = a2.f16804a;
                    C1372o[] c1372oArr = new C1372o[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        C1372o c1372o = a2.f16807d[i15];
                        C1371n a4 = c1372o.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i11);
                        sb.append(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER);
                        String str = c1372o.f16959a;
                        if (str == null) {
                            str = StringUtils.EMPTY;
                        }
                        sb.append(str);
                        a4.f16920a = sb.toString();
                        c1372oArr[i15] = new C1372o(a4);
                    }
                    C1353P c1353p = new C1353P(i11 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + a2.f16805b, c1372oArr);
                    this.f5925f.put(c1353p, a2);
                    c1353pArr[i10] = c1353p;
                    i13++;
                    i10++;
                }
            }
            this.f5927u = new t0(c1353pArr);
            G g2 = this.f5926t;
            g2.getClass();
            g2.f(this);
        }
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        G g2 = this.f5926t;
        g2.getClass();
        g2.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f5926t = g2;
        ArrayList arrayList = this.f5924e;
        H[] hArr = this.f5920a;
        Collections.addAll(arrayList, hArr);
        for (H h9 : hArr) {
            h9.k(this, j9);
        }
    }

    @Override // S0.l0
    public final long l() {
        return this.f5929w.l();
    }

    @Override // S0.H
    public final long m() {
        long j9 = -9223372036854775807L;
        for (H h9 : this.f5928v) {
            long m = h9.m();
            if (m != -9223372036854775807L) {
                if (j9 == -9223372036854775807L) {
                    for (H h10 : this.f5928v) {
                        if (h10 == h9) {
                            break;
                        }
                        if (h10.u(m) != m) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j9 = m;
                } else if (m != j9) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j9 != -9223372036854775807L && h9.u(j9) != j9) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j9;
    }

    @Override // S0.H
    public final t0 n() {
        t0 t0Var = this.f5927u;
        t0Var.getClass();
        return t0Var;
    }

    @Override // S0.l0
    public final boolean o(C0.Y y8) {
        ArrayList arrayList = this.f5924e;
        if (arrayList.isEmpty()) {
            return this.f5929w.o(y8);
        }
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((H) arrayList.get(i9)).o(y8);
        }
        return false;
    }

    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[rVarArr.length];
        int[] iArr3 = new int[rVarArr.length];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int length = rVarArr.length;
            identityHashMap = this.f5922c;
            if (i10 >= length) {
                break;
            }
            j0 j0Var = j0VarArr[i10];
            Integer num = j0Var == null ? null : (Integer) identityHashMap.get(j0Var);
            iArr2[i10] = num == null ? -1 : num.intValue();
            V0.r rVar = rVarArr[i10];
            if (rVar != null) {
                String str = rVar.h().f16805b;
                iArr3[i10] = Integer.parseInt(str.substring(0, str.indexOf(TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER)));
            } else {
                iArr3[i10] = -1;
            }
            i10++;
        }
        identityHashMap.clear();
        int length2 = rVarArr.length;
        j0[] j0VarArr2 = new j0[length2];
        j0[] j0VarArr3 = new j0[rVarArr.length];
        V0.r[] rVarArr2 = new V0.r[rVarArr.length];
        H[] hArr = this.f5920a;
        ArrayList arrayList = new ArrayList(hArr.length);
        long j10 = j9;
        int i11 = 0;
        while (i11 < hArr.length) {
            int i12 = i9;
            while (i12 < rVarArr.length) {
                j0VarArr3[i12] = iArr2[i12] == i11 ? j0VarArr[i12] : null;
                if (iArr3[i12] == i11) {
                    V0.r rVar2 = rVarArr[i12];
                    rVar2.getClass();
                    iArr = iArr2;
                    C1353P c1353p = (C1353P) this.f5925f.get(rVar2.h());
                    c1353p.getClass();
                    rVarArr2[i12] = new Q(rVar2, c1353p);
                } else {
                    iArr = iArr2;
                    rVarArr2[i12] = null;
                }
                i12++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            H[] hArr2 = hArr;
            int i13 = i11;
            long q4 = hArr2[i11].q(rVarArr2, zArr, j0VarArr3, zArr2, j10);
            if (i13 == 0) {
                j10 = q4;
            } else if (q4 != j10) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z8 = false;
            for (int i14 = 0; i14 < rVarArr.length; i14++) {
                if (iArr3[i14] == i13) {
                    j0 j0Var2 = j0VarArr3[i14];
                    j0Var2.getClass();
                    j0VarArr2[i14] = j0VarArr3[i14];
                    identityHashMap.put(j0Var2, Integer.valueOf(i13));
                    z8 = true;
                } else if (iArr4[i14] == i13) {
                    AbstractC1506a.i(j0VarArr3[i14] == null);
                }
            }
            if (z8) {
                arrayList.add(hArr2[i13]);
            }
            i11 = i13 + 1;
            hArr = hArr2;
            iArr2 = iArr4;
            i9 = 0;
        }
        int i15 = i9;
        System.arraycopy(j0VarArr2, i15, j0VarArr, i15, length2);
        this.f5928v = (H[]) arrayList.toArray(new H[i15]);
        AbstractList u6 = AbstractC1484t.u(arrayList, new D4.B(29));
        this.f5923d.getClass();
        this.f5929w = new C0264n(arrayList, u6);
        return j10;
    }

    @Override // S0.l0
    public final long s() {
        return this.f5929w.s();
    }

    @Override // S0.H
    public final void t() {
        for (H h9 : this.f5920a) {
            h9.t();
        }
    }

    @Override // S0.H
    public final long u(long j9) {
        long u6 = this.f5928v[0].u(j9);
        int i9 = 1;
        while (true) {
            H[] hArr = this.f5928v;
            if (i9 >= hArr.length) {
                return u6;
            }
            if (hArr[i9].u(u6) != u6) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i9++;
        }
    }

    @Override // S0.H
    public final void v(long j9) {
        for (H h9 : this.f5928v) {
            h9.v(j9);
        }
    }

    @Override // S0.l0
    public final void x(long j9) {
        this.f5929w.x(j9);
    }
}
