package t;

import t.e;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    static boolean[] f34205a = new boolean[3];

    static void a(f fVar, s.d dVar, e eVar) {
        eVar.f34159j = -1;
        eVar.f34161k = -1;
        e.b bVar = fVar.M[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.M[0] == e.b.MATCH_PARENT) {
            int i10 = eVar.B.f34126e;
            int N = fVar.N() - eVar.D.f34126e;
            d dVar2 = eVar.B;
            dVar2.f34128g = dVar.q(dVar2);
            d dVar3 = eVar.D;
            dVar3.f34128g = dVar.q(dVar3);
            dVar.f(eVar.B.f34128g, i10);
            dVar.f(eVar.D.f34128g, N);
            eVar.f34159j = 2;
            eVar.h0(i10, N);
        }
        if (fVar.M[1] == bVar2 || eVar.M[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar.C.f34126e;
        int t10 = fVar.t() - eVar.E.f34126e;
        d dVar4 = eVar.C;
        dVar4.f34128g = dVar.q(dVar4);
        d dVar5 = eVar.E;
        dVar5.f34128g = dVar.q(dVar5);
        dVar.f(eVar.C.f34128g, i11);
        dVar.f(eVar.E.f34128g, t10);
        if (eVar.Y > 0 || eVar.M() == 8) {
            d dVar6 = eVar.F;
            dVar6.f34128g = dVar.q(dVar6);
            dVar.f(eVar.F.f34128g, eVar.Y + i11);
        }
        eVar.f34161k = 2;
        eVar.v0(i11, t10);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
