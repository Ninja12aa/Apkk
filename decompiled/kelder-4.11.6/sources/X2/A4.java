package X2;

import c5.C0754h;
import java.util.concurrent.CancellationException;
import k3.AbstractC1497j;
import k3.C1504q;

/* loaded from: classes.dex */
public abstract class A4 {
    public static final Object a(AbstractC1497j abstractC1497j, I4.f fVar) {
        if (!abstractC1497j.j()) {
            C0754h c0754h = new C0754h(1, B2.b(fVar));
            c0754h.r();
            abstractC1497j.b(l5.a.f10736S, new i1.n(5, c0754h));
            Object q2 = c0754h.q();
            J4.a aVar = J4.a.f2168S;
            return q2;
        }
        Exception h6 = abstractC1497j.h();
        if (h6 != null) {
            throw h6;
        }
        if (!((C1504q) abstractC1497j).f10517d) {
            return abstractC1497j.i();
        }
        throw new CancellationException("Task " + abstractC1497j + " was cancelled normally.");
    }
}
