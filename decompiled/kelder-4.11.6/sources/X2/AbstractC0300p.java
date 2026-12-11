package X2;

import c5.AbstractC0767v;

/* renamed from: X2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0300p {
    public static F0.b a(String str, D0.a aVar, com.google.firebase.datastorage.a aVar2, int i5) {
        I4.e eVar;
        if ((i5 & 2) != 0) {
            aVar = null;
        }
        R4.l lVar = aVar2;
        if ((i5 & 4) != 0) {
            lVar = F0.a.f1473S;
        }
        j5.e eVar2 = c5.E.f6563a;
        I4.k kVar = j5.d.f10381U;
        c5.i0 i0Var = new c5.i0();
        kVar.getClass();
        I4.l lVar2 = I4.l.f2130S;
        if (i0Var != lVar2) {
            I4.k p6 = kVar.p(i0Var.getKey());
            if (p6 == lVar2) {
                kVar = i0Var;
            } else {
                I4.g gVar = I4.g.f2129S;
                I4.h hVar = (I4.h) p6.f(gVar);
                if (hVar == null) {
                    eVar = new I4.e(p6, i0Var);
                } else {
                    I4.k p7 = p6.p(gVar);
                    if (p7 == lVar2) {
                        kVar = new I4.e(i0Var, hVar);
                    } else {
                        eVar = new I4.e(new I4.e(p7, i0Var), hVar);
                    }
                }
                kVar = eVar;
            }
        }
        return new F0.b(str, aVar, lVar, AbstractC0767v.a(kVar));
    }
}
