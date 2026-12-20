package t;

import java.util.ArrayList;
import java.util.Arrays;
import t.e;
import u.b;

/* loaded from: classes.dex */
public class f extends k {
    int C0;
    int D0;
    int E0;
    int F0;

    /* renamed from: x0, reason: collision with root package name */
    u.b f34195x0 = new u.b(this);

    /* renamed from: y0, reason: collision with root package name */
    public u.e f34196y0 = new u.e(this);

    /* renamed from: z0, reason: collision with root package name */
    protected b.InterfaceC0291b f34197z0 = null;
    private boolean A0 = false;
    protected s.d B0 = new s.d();
    int G0 = 0;
    int H0 = 0;
    c[] I0 = new c[4];
    c[] J0 = new c[4];
    public boolean K0 = false;
    public boolean L0 = false;
    public boolean M0 = false;
    public int N0 = 0;
    public int O0 = 0;
    private int P0 = 263;
    public boolean Q0 = false;
    private boolean R0 = false;
    private boolean S0 = false;
    int T0 = 0;

    private void L0(e eVar) {
        int i10 = this.G0 + 1;
        c[] cVarArr = this.J0;
        if (i10 >= cVarArr.length) {
            this.J0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.J0[this.G0] = new c(eVar, 0, W0());
        this.G0++;
    }

    private void M0(e eVar) {
        int i10 = this.H0 + 1;
        c[] cVarArr = this.I0;
        if (i10 >= cVarArr.length) {
            this.I0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.I0[this.H0] = new c(eVar, 1, W0());
        this.H0++;
    }

    private void a1() {
        this.G0 = 0;
        this.H0 = 0;
    }

    @Override // t.e
    public void E0(boolean z10, boolean z11) {
        super.E0(z10, z11);
        int size = this.f34206w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f34206w0.get(i10)).E0(z10, z11);
        }
    }

    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [boolean] */
    @Override // t.k
    public void G0() {
        boolean z10;
        ?? r11;
        boolean z11;
        this.S = 0;
        this.T = 0;
        int max = Math.max(0, N());
        int max2 = Math.max(0, t());
        this.R0 = false;
        this.S0 = false;
        boolean z12 = Z0(64) || Z0(128);
        s.d dVar = this.B0;
        dVar.f33544g = false;
        dVar.f33545h = false;
        if (this.P0 != 0 && z12) {
            dVar.f33545h = true;
        }
        e.b[] bVarArr = this.M;
        e.b bVar = bVarArr[1];
        e.b bVar2 = bVarArr[0];
        ArrayList arrayList = this.f34206w0;
        e.b w10 = w();
        e.b bVar3 = e.b.WRAP_CONTENT;
        boolean z13 = w10 == bVar3 || K() == bVar3;
        a1();
        int size = this.f34206w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.f34206w0.get(i10);
            if (eVar instanceof k) {
                ((k) eVar).G0();
            }
        }
        int i11 = 0;
        boolean z14 = true;
        boolean z15 = false;
        while (z14) {
            int i12 = i11 + 1;
            try {
                this.B0.E();
                a1();
                j(this.B0);
                for (int i13 = 0; i13 < size; i13++) {
                    ((e) this.f34206w0.get(i13)).j(this.B0);
                }
                z14 = K0(this.B0);
                if (z14) {
                    this.B0.A();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                System.out.println("EXCEPTION : " + e10);
            }
            s.d dVar2 = this.B0;
            if (z14) {
                e1(dVar2, j.f34205a);
            } else {
                F0(dVar2);
                for (int i14 = 0; i14 < size; i14++) {
                    ((e) this.f34206w0.get(i14)).F0(this.B0);
                }
            }
            if (z13 && i12 < 8 && j.f34205a[2]) {
                int i15 = 0;
                int i16 = 0;
                for (int i17 = 0; i17 < size; i17++) {
                    e eVar2 = (e) this.f34206w0.get(i17);
                    i15 = Math.max(i15, eVar2.S + eVar2.N());
                    i16 = Math.max(i16, eVar2.T + eVar2.t());
                }
                int max3 = Math.max(this.Z, i15);
                int max4 = Math.max(this.f34142a0, i16);
                e.b bVar4 = e.b.WRAP_CONTENT;
                if (bVar2 != bVar4 || N() >= max3) {
                    z10 = false;
                } else {
                    A0(max3);
                    this.M[0] = bVar4;
                    z10 = true;
                    z15 = true;
                }
                if (bVar == bVar4 && t() < max4) {
                    e0(max4);
                    this.M[1] = bVar4;
                    z10 = true;
                    z15 = true;
                }
            } else {
                z10 = false;
            }
            int max5 = Math.max(this.Z, N());
            if (max5 > N()) {
                A0(max5);
                this.M[0] = e.b.FIXED;
                z10 = true;
                z15 = true;
            }
            int max6 = Math.max(this.f34142a0, t());
            if (max6 > t()) {
                e0(max6);
                r11 = 1;
                this.M[1] = e.b.FIXED;
                z10 = true;
                z11 = true;
            } else {
                r11 = 1;
                z11 = z15;
            }
            if (!z11) {
                e.b bVar5 = this.M[0];
                e.b bVar6 = e.b.WRAP_CONTENT;
                if (bVar5 == bVar6 && max > 0 && N() > max) {
                    this.R0 = r11;
                    this.M[0] = e.b.FIXED;
                    A0(max);
                    z10 = true;
                    z11 = true;
                }
                if (this.M[r11] == bVar6 && max2 > 0 && t() > max2) {
                    this.S0 = r11;
                    this.M[r11] = e.b.FIXED;
                    e0(max2);
                    z14 = true;
                    z15 = true;
                    i11 = i12;
                }
            }
            z14 = z10;
            z15 = z11;
            i11 = i12;
        }
        this.f34206w0 = arrayList;
        if (z15) {
            e.b[] bVarArr2 = this.M;
            bVarArr2[0] = bVar2;
            bVarArr2[1] = bVar;
        }
        X(this.B0.w());
    }

    void J0(e eVar, int i10) {
        if (i10 == 0) {
            L0(eVar);
        } else if (i10 == 1) {
            M0(eVar);
        }
    }

    public boolean K0(s.d dVar) {
        f(dVar);
        int size = this.f34206w0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.f34206w0.get(i10);
            eVar.l0(0, false);
            eVar.l0(1, false);
            if (eVar instanceof a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = (e) this.f34206w0.get(i11);
                if (eVar2 instanceof a) {
                    ((a) eVar2).J0();
                }
            }
        }
        for (int i12 = 0; i12 < size; i12++) {
            e eVar3 = (e) this.f34206w0.get(i12);
            if (eVar3.e()) {
                eVar3.f(dVar);
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            e eVar4 = (e) this.f34206w0.get(i13);
            if (eVar4 instanceof f) {
                e.b[] bVarArr = eVar4.M;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar == bVar3) {
                    eVar4.i0(e.b.FIXED);
                }
                if (bVar2 == bVar3) {
                    eVar4.w0(e.b.FIXED);
                }
                eVar4.f(dVar);
                if (bVar == bVar3) {
                    eVar4.i0(bVar);
                }
                if (bVar2 == bVar3) {
                    eVar4.w0(bVar2);
                }
            } else {
                j.a(this, dVar, eVar4);
                if (!eVar4.e()) {
                    eVar4.f(dVar);
                }
            }
        }
        if (this.G0 > 0) {
            b.a(this, dVar, 0);
        }
        if (this.H0 > 0) {
            b.a(this, dVar, 1);
        }
        return true;
    }

    public boolean N0(boolean z10) {
        return this.f34196y0.f(z10);
    }

    public boolean O0(boolean z10) {
        return this.f34196y0.g(z10);
    }

    public boolean P0(boolean z10, int i10) {
        return this.f34196y0.h(z10, i10);
    }

    public void Q0(s.e eVar) {
        this.B0.v(eVar);
    }

    public b.InterfaceC0291b R0() {
        return this.f34197z0;
    }

    public int S0() {
        return this.P0;
    }

    public void T0() {
        this.f34196y0.j();
    }

    public void U0() {
        this.f34196y0.k();
    }

    public boolean V0() {
        return this.S0;
    }

    @Override // t.k, t.e
    public void W() {
        this.B0.E();
        this.C0 = 0;
        this.E0 = 0;
        this.D0 = 0;
        this.F0 = 0;
        this.Q0 = false;
        super.W();
    }

    public boolean W0() {
        return this.A0;
    }

    public boolean X0() {
        return this.R0;
    }

    public long Y0(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.C0 = i17;
        this.D0 = i18;
        return this.f34195x0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean Z0(int i10) {
        return (this.P0 & i10) == i10;
    }

    public void b1(b.InterfaceC0291b interfaceC0291b) {
        this.f34197z0 = interfaceC0291b;
        this.f34196y0.n(interfaceC0291b);
    }

    public void c1(int i10) {
        this.P0 = i10;
        s.d.f33535r = j.b(i10, 256);
    }

    public void d1(boolean z10) {
        this.A0 = z10;
    }

    public void e1(s.d dVar, boolean[] zArr) {
        zArr[2] = false;
        F0(dVar);
        int size = this.f34206w0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.f34206w0.get(i10)).F0(dVar);
        }
    }

    public void f1() {
        this.f34195x0.e(this);
    }
}
