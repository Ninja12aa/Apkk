package C;

import B.k;
import B2.v;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class a extends i {

    /* renamed from: f0, reason: collision with root package name */
    public int f461f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f462g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f463h0;

    @Override // C.d
    public final void a(B.e eVar) {
        boolean z8;
        int i9;
        int i10;
        c[] cVarArr = this.f491F;
        c cVar = this.f535x;
        cVarArr[0] = cVar;
        c cVar2 = this.f536y;
        int i11 = 2;
        cVarArr[2] = cVar2;
        c cVar3 = this.f537z;
        cVarArr[1] = cVar3;
        c cVar4 = this.f486A;
        cVarArr[3] = cVar4;
        for (c cVar5 : cVarArr) {
            cVar5.f485g = eVar.j(cVar5);
        }
        int i12 = this.f461f0;
        if (i12 < 0 || i12 >= 4) {
            return;
        }
        c cVar6 = cVarArr[i12];
        for (int i13 = 0; i13 < this.f608e0; i13++) {
            d dVar = this.d0[i13];
            if ((this.f462g0 || dVar.b()) && ((((i10 = this.f461f0) == 0 || i10 == 1) && dVar.f516c0[0] == 3 && dVar.f535x.f482d != null && dVar.f537z.f482d != null) || ((i10 == 2 || i10 == 3) && dVar.f516c0[1] == 3 && dVar.f536y.f482d != null && dVar.f486A.f482d != null))) {
                z8 = true;
                break;
            }
        }
        z8 = false;
        boolean z9 = cVar.e() || cVar3.e();
        boolean z10 = cVar2.e() || cVar4.e();
        int i14 = (z8 || !(((i9 = this.f461f0) == 0 && z9) || ((i9 == 2 && z10) || ((i9 == 1 && z9) || (i9 == 3 && z10))))) ? 4 : 5;
        int i15 = 0;
        while (i15 < this.f608e0) {
            d dVar2 = this.d0[i15];
            if (this.f462g0 || dVar2.b()) {
                k j9 = eVar.j(dVar2.f491F[this.f461f0]);
                int i16 = this.f461f0;
                c cVar7 = dVar2.f491F[i16];
                cVar7.f485g = j9;
                c cVar8 = cVar7.f482d;
                int i17 = (cVar8 == null || cVar8.f480b != this) ? 0 : cVar7.f483e;
                if (i16 == 0 || i16 == i11) {
                    k kVar = cVar6.f485g;
                    int i18 = this.f463h0 - i17;
                    B.c k2 = eVar.k();
                    k l = eVar.l();
                    l.f220d = 0;
                    k2.c(kVar, j9, l, i18);
                    eVar.c(k2);
                } else {
                    k kVar2 = cVar6.f485g;
                    int i19 = this.f463h0 + i17;
                    B.c k8 = eVar.k();
                    k l8 = eVar.l();
                    l8.f220d = 0;
                    k8.b(kVar2, j9, l8, i19);
                    eVar.c(k8);
                }
                eVar.e(cVar6.f485g, j9, this.f463h0 + i17, i14);
            }
            i15++;
            i11 = 2;
        }
        int i20 = this.f461f0;
        if (i20 == 0) {
            eVar.e(cVar3.f485g, cVar.f485g, 0, 8);
            eVar.e(cVar.f485g, this.f494I.f537z.f485g, 0, 4);
            eVar.e(cVar.f485g, this.f494I.f535x.f485g, 0, 0);
            return;
        }
        if (i20 == 1) {
            eVar.e(cVar.f485g, cVar3.f485g, 0, 8);
            eVar.e(cVar.f485g, this.f494I.f535x.f485g, 0, 4);
            eVar.e(cVar.f485g, this.f494I.f537z.f485g, 0, 0);
        } else if (i20 == 2) {
            eVar.e(cVar4.f485g, cVar2.f485g, 0, 8);
            eVar.e(cVar2.f485g, this.f494I.f486A.f485g, 0, 4);
            eVar.e(cVar2.f485g, this.f494I.f536y.f485g, 0, 0);
        } else if (i20 == 3) {
            eVar.e(cVar2.f485g, cVar4.f485g, 0, 8);
            eVar.e(cVar2.f485g, this.f494I.f536y.f485g, 0, 4);
            eVar.e(cVar2.f485g, this.f494I.f486A.f485g, 0, 0);
        }
    }

    @Override // C.d
    public final boolean b() {
        return true;
    }

    @Override // C.d
    public final String toString() {
        String n2 = v.n(new StringBuilder("[Barrier] "), this.f507W, " {");
        for (int i9 = 0; i9 < this.f608e0; i9++) {
            d dVar = this.d0[i9];
            if (i9 > 0) {
                n2 = AbstractC1330t.c(n2, ", ");
            }
            StringBuilder b9 = B.j.b(n2);
            b9.append(dVar.f507W);
            n2 = b9.toString();
        }
        return AbstractC1330t.c(n2, "}");
    }
}
