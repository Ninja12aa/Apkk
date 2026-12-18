package n;

import androidx.constraintlayout.core.LinearSystem;
import n.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    static boolean[] f13887a = new boolean[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(f fVar, LinearSystem linearSystem, e eVar) {
        eVar.f13806t = -1;
        eVar.f13808u = -1;
        e.b bVar = fVar.Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.Z[0] == e.b.MATCH_PARENT) {
            int i6 = eVar.O.f13754g;
            int W = fVar.W() - eVar.Q.f13754g;
            d dVar = eVar.O;
            dVar.f13756i = linearSystem.q(dVar);
            d dVar2 = eVar.Q;
            dVar2.f13756i = linearSystem.q(dVar2);
            linearSystem.f(eVar.O.f13756i, i6);
            linearSystem.f(eVar.Q.f13756i, W);
            eVar.f13806t = 2;
            eVar.O0(i6, W);
        }
        if (fVar.Z[1] != bVar2 && eVar.Z[1] == e.b.MATCH_PARENT) {
            int i7 = eVar.P.f13754g;
            int x6 = fVar.x() - eVar.R.f13754g;
            d dVar3 = eVar.P;
            dVar3.f13756i = linearSystem.q(dVar3);
            d dVar4 = eVar.R;
            dVar4.f13756i = linearSystem.q(dVar4);
            linearSystem.f(eVar.P.f13756i, i7);
            linearSystem.f(eVar.R.f13756i, x6);
            if (eVar.f13791l0 > 0 || eVar.V() == 8) {
                d dVar5 = eVar.S;
                dVar5.f13756i = linearSystem.q(dVar5);
                linearSystem.f(eVar.S.f13756i, eVar.f13791l0 + i7);
            }
            eVar.f13808u = 2;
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
