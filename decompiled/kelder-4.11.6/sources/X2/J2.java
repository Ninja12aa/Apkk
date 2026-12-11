package X2;

import Y2.W7;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class J2 {
    public static Q3.g a(O3.h hVar) {
        Q3.h hVar2 = (Q3.h) K3.h.c().a(Q3.h.class);
        hVar2.getClass();
        Q3.a aVar = (Q3.a) hVar2.f2960a.t(hVar);
        Executor a3 = hVar.a();
        K3.d dVar = hVar2.f2961b;
        if (a3 != null) {
            dVar.getClass();
        } else {
            a3 = (Executor) dVar.f2276a.get();
        }
        return new Q3.g(aVar, a3, W7.a(hVar.c()), hVar);
    }
}
