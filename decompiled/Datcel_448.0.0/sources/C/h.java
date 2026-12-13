package C;

import B.k;
import B2.v;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h extends d {
    public float d0 = -1.0f;

    /* renamed from: e0, reason: collision with root package name */
    public int f604e0 = -1;

    /* renamed from: f0, reason: collision with root package name */
    public int f605f0 = -1;

    /* renamed from: g0, reason: collision with root package name */
    public c f606g0 = this.f536y;

    /* renamed from: h0, reason: collision with root package name */
    public int f607h0 = 0;

    public h() {
        this.f492G.clear();
        this.f492G.add(this.f606g0);
        int length = this.f491F.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f491F[i9] = this.f606g0;
        }
    }

    @Override // C.d
    public final void A(B.e eVar) {
        if (this.f494I == null) {
            return;
        }
        c cVar = this.f606g0;
        eVar.getClass();
        int m = B.e.m(cVar);
        if (this.f607h0 == 1) {
            this.f499N = m;
            this.f500O = 0;
            v(this.f494I.i());
            y(0);
            return;
        }
        this.f499N = 0;
        this.f500O = m;
        y(this.f494I.l());
        v(0);
    }

    public final void B(int i9) {
        if (this.f607h0 == i9) {
            return;
        }
        this.f607h0 = i9;
        ArrayList arrayList = this.f492G;
        arrayList.clear();
        if (this.f607h0 == 1) {
            this.f606g0 = this.f535x;
        } else {
            this.f606g0 = this.f536y;
        }
        arrayList.add(this.f606g0);
        c[] cVarArr = this.f491F;
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            cVarArr[i10] = this.f606g0;
        }
    }

    @Override // C.d
    public final void a(B.e eVar) {
        e eVar2 = (e) this.f494I;
        if (eVar2 == null) {
            return;
        }
        c g2 = eVar2.g(2);
        c g9 = eVar2.g(4);
        d dVar = this.f494I;
        boolean z8 = dVar != null && dVar.f516c0[0] == 2;
        if (this.f607h0 == 0) {
            g2 = eVar2.g(3);
            g9 = eVar2.g(5);
            d dVar2 = this.f494I;
            z8 = dVar2 != null && dVar2.f516c0[1] == 2;
        }
        if (this.f604e0 != -1) {
            k j9 = eVar.j(this.f606g0);
            eVar.e(j9, eVar.j(g2), this.f604e0, 8);
            if (z8) {
                eVar.f(eVar.j(g9), j9, 0, 5);
                return;
            }
            return;
        }
        if (this.f605f0 != -1) {
            k j10 = eVar.j(this.f606g0);
            k j11 = eVar.j(g9);
            eVar.e(j10, j11, -this.f605f0, 8);
            if (z8) {
                eVar.f(j10, eVar.j(g2), 0, 5);
                eVar.f(j11, j10, 0, 5);
                return;
            }
            return;
        }
        if (this.d0 != -1.0f) {
            k j12 = eVar.j(this.f606g0);
            k j13 = eVar.j(g9);
            float f9 = this.d0;
            B.c k2 = eVar.k();
            k2.f189d.h(j12, -1.0f);
            k2.f189d.h(j13, f9);
            eVar.c(k2);
        }
    }

    @Override // C.d
    public final boolean b() {
        return true;
    }

    @Override // C.d
    public final c g(int i9) {
        switch (B.j.d(i9)) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.f607h0 == 1) {
                    return this.f606g0;
                }
                break;
            case 2:
            case 4:
                if (this.f607h0 == 0) {
                    return this.f606g0;
                }
                break;
        }
        throw new AssertionError(v.q(i9));
    }
}
