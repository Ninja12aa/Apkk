package H;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface U {
    static void F(C0090n0 c0090n0, U u6, U u7, C0075g c0075g) {
        if (Objects.equals(c0075g, InterfaceC0076g0.f1323r)) {
            S.b bVar = (S.b) u7.h(c0075g, null);
            S.b bVar2 = (S.b) u6.h(c0075g, null);
            T i6 = u7.i(c0075g);
            if (bVar == null) {
                bVar = bVar2;
            } else if (bVar2 != null) {
                S.a aVar = bVar2.f4044a;
                S.c cVar = bVar2.f4045b;
                S.a aVar2 = bVar.f4044a;
                if (aVar2 != null) {
                    aVar = aVar2;
                }
                S.c cVar2 = bVar.f4045b;
                if (cVar2 != null) {
                    cVar = cVar2;
                }
                bVar = new S.b(aVar, cVar);
            }
            c0090n0.q(c0075g, i6, bVar);
            return;
        }
        c0090n0.q(c0075g, u7.i(c0075g), u7.b(c0075g));
    }

    static C0099s0 u(U u6, U u7) {
        C0090n0 k6;
        if (u6 == null && u7 == null) {
            return C0099s0.f1366M;
        }
        if (u7 != null) {
            k6 = C0090n0.p(u7);
        } else {
            k6 = C0090n0.k();
        }
        if (u6 != null) {
            Iterator it = u6.e().iterator();
            while (it.hasNext()) {
                F(k6, u7, u6, (C0075g) it.next());
            }
        }
        return C0099s0.c(k6);
    }

    Set a(C0075g c0075g);

    Object b(C0075g c0075g);

    boolean d(C0075g c0075g);

    Set e();

    Object f(C0075g c0075g, T t6);

    void g(A.h hVar);

    Object h(C0075g c0075g, Object obj);

    T i(C0075g c0075g);
}
