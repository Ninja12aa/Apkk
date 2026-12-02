package n;

import androidx.constraintlayout.core.LinearSystem;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    static boolean[] f13890a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(f fVar, LinearSystem linearSystem, e eVar) {
        eVar.f13809t = -1;
        eVar.f13811u = -1;
        e.b bVar = fVar.Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.Z[0] == e.b.MATCH_PARENT) {
            int i6 = eVar.O.f13757g;
            int W = fVar.W() - eVar.Q.f13757g;
            d dVar = eVar.O;
            dVar.f13759i = linearSystem.q(dVar);
            d dVar2 = eVar.Q;
            dVar2.f13759i = linearSystem.q(dVar2);
            linearSystem.f(eVar.O.f13759i, i6);
            linearSystem.f(eVar.Q.f13759i, W);
            eVar.f13809t = 2;
            eVar.O0(i6, W);
        }
        if (fVar.Z[1] != bVar2 && eVar.Z[1] == e.b.MATCH_PARENT) {
            int i7 = eVar.P.f13757g;
            int x6 = fVar.x() - eVar.R.f13757g;
            d dVar3 = eVar.P;
            dVar3.f13759i = linearSystem.q(dVar3);
            d dVar4 = eVar.R;
            dVar4.f13759i = linearSystem.q(dVar4);
            linearSystem.f(eVar.P.f13759i, i7);
            linearSystem.f(eVar.R.f13759i, x6);
            if (eVar.f13794l0 > 0 || eVar.V() == 8) {
                d dVar5 = eVar.S;
                dVar5.f13759i = linearSystem.q(dVar5);
                linearSystem.f(eVar.S.f13759i, eVar.f13794l0 + i7);
            }
            eVar.f13811u = 2;
            eVar.f1(i7, x6);
        }
    }

    public static final boolean b(int i6, int i7) {
        if ((i6 & i7) == i7) {
            return true;
        }
        return false;
    }
}
