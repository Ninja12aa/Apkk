package n;

import androidx.constraintlayout.core.LinearSystem;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends i {
    private int N0 = 0;
    private boolean O0 = true;
    private int P0 = 0;
    boolean Q0 = false;

    public void A1(int i6) {
        this.N0 = i6;
    }

    public void B1(int i6) {
        this.P0 = i6;
    }

    @Override // n.e
    public void g(LinearSystem linearSystem, boolean z6) {
        d[] dVarArr;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        d[] dVarArr2 = this.W;
        dVarArr2[0] = this.O;
        dVarArr2[2] = this.P;
        dVarArr2[1] = this.Q;
        dVarArr2[3] = this.R;
        int i11 = 0;
        while (true) {
            dVarArr = this.W;
            if (i11 >= dVarArr.length) {
                break;
            }
            d dVar = dVarArr[i11];
            dVar.f13759i = linearSystem.q(dVar);
            i11++;
        }
        int i12 = this.N0;
        if (i12 >= 0 && i12 < 4) {
            d dVar2 = dVarArr[i12];
            if (!this.Q0) {
                t1();
            }
            if (this.Q0) {
                this.Q0 = false;
                int i13 = this.N0;
                if (i13 != 0 && i13 != 1) {
                    if (i13 == 2 || i13 == 3) {
                        linearSystem.f(this.P.f13759i, this.f13784g0);
                        linearSystem.f(this.R.f13759i, this.f13784g0);
                        return;
                    }
                    return;
                }
                linearSystem.f(this.O.f13759i, this.f13782f0);
                linearSystem.f(this.Q.f13759i, this.f13782f0);
                return;
            }
            for (int i14 = 0; i14 < this.M0; i14++) {
                e eVar = this.L0[i14];
                if ((this.O0 || eVar.h()) && ((((i9 = this.N0) == 0 || i9 == 1) && eVar.A() == e.b.MATCH_CONSTRAINT && eVar.O.f13756f != null && eVar.Q.f13756f != null) || (((i10 = this.N0) == 2 || i10 == 3) && eVar.T() == e.b.MATCH_CONSTRAINT && eVar.P.f13756f != null && eVar.R.f13756f != null))) {
                    z7 = true;
                    break;
                }
            }
            z7 = false;
            if (!this.O.l() && !this.Q.l()) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!this.P.l() && !this.R.l()) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (!z7 && (((i8 = this.N0) == 0 && z8) || ((i8 == 2 && z9) || ((i8 == 1 && z8) || (i8 == 3 && z9))))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i6 = 4;
            } else {
                i6 = 5;
            }
            for (int i15 = 0; i15 < this.M0; i15++) {
                e eVar2 = this.L0[i15];
                if (this.O0 || eVar2.h()) {
                    androidx.constraintlayout.core.f q6 = linearSystem.q(eVar2.W[this.N0]);
                    d[] dVarArr3 = eVar2.W;
                    int i16 = this.N0;
                    d dVar3 = dVarArr3[i16];
                    dVar3.f13759i = q6;
                    d dVar4 = dVar3.f13756f;
                    if (dVar4 != null && dVar4.f13754d == this) {
                        i7 = dVar3.f13757g;
                    } else {
                        i7 = 0;
                    }
                    if (i16 != 0 && i16 != 2) {
                        linearSystem.g(dVar2.f13759i, q6, this.P0 + i7, z7);
                    } else {
                        linearSystem.i(dVar2.f13759i, q6, this.P0 - i7, z7);
                    }
                    linearSystem.e(dVar2.f13759i, q6, this.P0 + i7, i6);
                }
            }
            int i17 = this.N0;
            if (i17 == 0) {
                linearSystem.e(this.Q.f13759i, this.O.f13759i, 0, 8);
                linearSystem.e(this.O.f13759i, this.f13772a0.Q.f13759i, 0, 4);
                linearSystem.e(this.O.f13759i, this.f13772a0.O.f13759i, 0, 0);
                return;
            }
            if (i17 == 1) {
                linearSystem.e(this.O.f13759i, this.Q.f13759i, 0, 8);
                linearSystem.e(this.O.f13759i, this.f13772a0.O.f13759i, 0, 4);
                linearSystem.e(this.O.f13759i, this.f13772a0.Q.f13759i, 0, 0);
            } else if (i17 == 2) {
                linearSystem.e(this.R.f13759i, this.P.f13759i, 0, 8);
                linearSystem.e(this.P.f13759i, this.f13772a0.R.f13759i, 0, 4);
                linearSystem.e(this.P.f13759i, this.f13772a0.P.f13759i, 0, 0);
            } else if (i17 == 3) {
                linearSystem.e(this.P.f13759i, this.R.f13759i, 0, 8);
                linearSystem.e(this.P.f13759i, this.f13772a0.P.f13759i, 0, 4);
                linearSystem.e(this.P.f13759i, this.f13772a0.R.f13759i, 0, 0);
            }
        }
    }

    @Override // n.e
    public boolean h() {
        return true;
    }

    @Override // n.e
    public boolean n0() {
        return this.Q0;
    }

    @Override // n.e
    public boolean o0() {
        return this.Q0;
    }

    public boolean t1() {
        int i6;
        int i7;
        int i8;
        boolean z6 = true;
        int i9 = 0;
        while (true) {
            i6 = this.M0;
            if (i9 >= i6) {
                break;
            }
            e eVar = this.L0[i9];
            if ((this.O0 || eVar.h()) && ((((i7 = this.N0) == 0 || i7 == 1) && !eVar.n0()) || (((i8 = this.N0) == 2 || i8 == 3) && !eVar.o0()))) {
                z6 = false;
            }
            i9++;
        }
        if (!z6 || i6 <= 0) {
            return false;
        }
        int i10 = 0;
        boolean z7 = false;
        for (int i11 = 0; i11 < this.M0; i11++) {
            e eVar2 = this.L0[i11];
            if (this.O0 || eVar2.h()) {
                if (!z7) {
                    int i12 = this.N0;
                    if (i12 == 0) {
                        i10 = eVar2.o(d.b.LEFT).e();
                    } else if (i12 == 1) {
                        i10 = eVar2.o(d.b.RIGHT).e();
                    } else if (i12 == 2) {
                        i10 = eVar2.o(d.b.TOP).e();
                    } else if (i12 == 3) {
                        i10 = eVar2.o(d.b.BOTTOM).e();
                    }
                    z7 = true;
                }
                int i13 = this.N0;
                if (i13 == 0) {
                    i10 = Math.min(i10, eVar2.o(d.b.LEFT).e());
                } else if (i13 == 1) {
                    i10 = Math.max(i10, eVar2.o(d.b.RIGHT).e());
                } else if (i13 == 2) {
                    i10 = Math.min(i10, eVar2.o(d.b.TOP).e());
                } else if (i13 == 3) {
                    i10 = Math.max(i10, eVar2.o(d.b.BOTTOM).e());
                }
            }
        }
        int i14 = i10 + this.P0;
        int i15 = this.N0;
        if (i15 != 0 && i15 != 1) {
            I0(i14, i14);
        } else {
            F0(i14, i14);
        }
        this.Q0 = true;
        return true;
    }

    @Override // n.e
    public String toString() {
        String str = "[Barrier] " + t() + " {";
        for (int i6 = 0; i6 < this.M0; i6++) {
            e eVar = this.L0[i6];
            if (i6 > 0) {
                str = str + ", ";
            }
            str = str + eVar.t();
        }
        return str + "}";
    }

    public boolean u1() {
        return this.O0;
    }

    public int v1() {
        return this.N0;
    }

    public int w1() {
        return this.P0;
    }

    public int x1() {
        int i6 = this.N0;
        if (i6 != 0 && i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                return 1;
            }
            return -1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y1() {
        for (int i6 = 0; i6 < this.M0; i6++) {
            e eVar = this.L0[i6];
            if (this.O0 || eVar.h()) {
                int i7 = this.N0;
                if (i7 != 0 && i7 != 1) {
                    if (i7 == 2 || i7 == 3) {
                        eVar.S0(1, true);
                    }
                } else {
                    eVar.S0(0, true);
                }
            }
        }
    }

    public void z1(boolean z6) {
        this.O0 = z6;
    }
}
