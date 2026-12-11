package D;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public interface S {
    static void l(C0100p0 c0100p0, S s6, S s7, C0073c c0073c) {
        if (!Objects.equals(c0073c, InterfaceC0084h0.f1121q)) {
            c0100p0.w(c0073c, s7.b(c0073c), s7.f(c0073c));
            return;
        }
        P.b bVar = (P.b) s7.g(c0073c, null);
        P.b bVar2 = (P.b) s6.g(c0073c, null);
        Q b2 = s7.b(c0073c);
        if (bVar != null) {
            if (bVar2 != null) {
                P.a aVar = bVar.f2833a;
                if (aVar == null) {
                    aVar = bVar2.f2833a;
                }
                P.c cVar = bVar.f2834b;
                if (cVar == null) {
                    cVar = bVar2.f2834b;
                }
                bVar2 = new P.b(aVar, cVar);
            }
            c0100p0.w(c0073c, b2, bVar);
        }
        bVar = bVar2;
        c0100p0.w(c0073c, b2, bVar);
    }

    static C0111v0 o(S s6, S s7) {
        if (s6 == null && s7 == null) {
            return C0111v0.f1184U;
        }
        C0100p0 v3 = s7 != null ? C0100p0.v(s7) : C0100p0.s();
        if (s6 != null) {
            Iterator it = s6.c().iterator();
            while (it.hasNext()) {
                l(v3, s7, s6, (C0073c) it.next());
            }
        }
        return C0111v0.q(v3);
    }

    Set a(C0073c c0073c);

    Q b(C0073c c0073c);

    Set c();

    void d(A.f fVar);

    Object e(C0073c c0073c, Q q2);

    Object f(C0073c c0073c);

    Object g(C0073c c0073c, Object obj);

    boolean h(C0073c c0073c);
}
