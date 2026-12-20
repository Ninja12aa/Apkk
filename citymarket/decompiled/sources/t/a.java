package t;

import t.e;

/* loaded from: classes.dex */
public class a extends i {

    /* renamed from: y0, reason: collision with root package name */
    private int f34098y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    private boolean f34099z0 = true;
    private int A0 = 0;

    public boolean G0() {
        return this.f34099z0;
    }

    public int H0() {
        return this.f34098y0;
    }

    public int I0() {
        return this.A0;
    }

    protected void J0() {
        for (int i10 = 0; i10 < this.f34204x0; i10++) {
            e eVar = this.f34203w0[i10];
            int i11 = this.f34098y0;
            if (i11 == 0 || i11 == 1) {
                eVar.l0(0, true);
            } else if (i11 == 2 || i11 == 3) {
                eVar.l0(1, true);
            }
        }
    }

    public void K0(boolean z10) {
        this.f34099z0 = z10;
    }

    public void L0(int i10) {
        this.f34098y0 = i10;
    }

    public void M0(int i10) {
        this.A0 = i10;
    }

    @Override // t.e
    public void f(s.d dVar) {
        d[] dVarArr;
        boolean z10;
        s.i iVar;
        d dVar2;
        int i10;
        int i11;
        int i12;
        d[] dVarArr2 = this.J;
        dVarArr2[0] = this.B;
        dVarArr2[2] = this.C;
        dVarArr2[1] = this.D;
        dVarArr2[3] = this.E;
        int i13 = 0;
        while (true) {
            dVarArr = this.J;
            if (i13 >= dVarArr.length) {
                break;
            }
            d dVar3 = dVarArr[i13];
            dVar3.f34128g = dVar.q(dVar3);
            i13++;
        }
        int i14 = this.f34098y0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        d dVar4 = dVarArr[i14];
        for (int i15 = 0; i15 < this.f34204x0; i15++) {
            e eVar = this.f34203w0[i15];
            if ((this.f34099z0 || eVar.g()) && ((((i11 = this.f34098y0) == 0 || i11 == 1) && eVar.w() == e.b.MATCH_CONSTRAINT && eVar.B.f34125d != null && eVar.D.f34125d != null) || (((i12 = this.f34098y0) == 2 || i12 == 3) && eVar.K() == e.b.MATCH_CONSTRAINT && eVar.C.f34125d != null && eVar.E.f34125d != null))) {
                z10 = true;
                break;
            }
        }
        z10 = false;
        boolean z11 = this.B.h() || this.D.h();
        boolean z12 = this.C.h() || this.E.h();
        int i16 = !(!z10 && (((i10 = this.f34098y0) == 0 && z11) || ((i10 == 2 && z12) || ((i10 == 1 && z11) || (i10 == 3 && z12))))) ? 4 : 5;
        for (int i17 = 0; i17 < this.f34204x0; i17++) {
            e eVar2 = this.f34203w0[i17];
            if (this.f34099z0 || eVar2.g()) {
                s.i q10 = dVar.q(eVar2.J[this.f34098y0]);
                d[] dVarArr3 = eVar2.J;
                int i18 = this.f34098y0;
                d dVar5 = dVarArr3[i18];
                dVar5.f34128g = q10;
                d dVar6 = dVar5.f34125d;
                int i19 = (dVar6 == null || dVar6.f34123b != this) ? 0 : dVar5.f34126e;
                if (i18 == 0 || i18 == 2) {
                    dVar.i(dVar4.f34128g, q10, this.A0 - i19, z10);
                } else {
                    dVar.g(dVar4.f34128g, q10, this.A0 + i19, z10);
                }
                dVar.e(dVar4.f34128g, q10, this.A0 + i19, i16);
            }
        }
        int i20 = this.f34098y0;
        if (i20 == 0) {
            dVar.e(this.D.f34128g, this.B.f34128g, 0, 8);
            dVar.e(this.B.f34128g, this.N.D.f34128g, 0, 4);
            iVar = this.B.f34128g;
            dVar2 = this.N.B;
        } else if (i20 == 1) {
            dVar.e(this.B.f34128g, this.D.f34128g, 0, 8);
            dVar.e(this.B.f34128g, this.N.B.f34128g, 0, 4);
            iVar = this.B.f34128g;
            dVar2 = this.N.D;
        } else if (i20 == 2) {
            dVar.e(this.E.f34128g, this.C.f34128g, 0, 8);
            dVar.e(this.C.f34128g, this.N.E.f34128g, 0, 4);
            iVar = this.C.f34128g;
            dVar2 = this.N.C;
        } else {
            if (i20 != 3) {
                return;
            }
            dVar.e(this.C.f34128g, this.E.f34128g, 0, 8);
            dVar.e(this.C.f34128g, this.N.C.f34128g, 0, 4);
            iVar = this.C.f34128g;
            dVar2 = this.N.E;
        }
        dVar.e(iVar, dVar2.f34128g, 0, 0);
    }

    @Override // t.e
    public boolean g() {
        return true;
    }

    @Override // t.e
    public String toString() {
        String str = "[Barrier] " + p() + " {";
        for (int i10 = 0; i10 < this.f34204x0; i10++) {
            e eVar = this.f34203w0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + eVar.p();
        }
        return str + "}";
    }
}
