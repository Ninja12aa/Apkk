package ee;

import java.util.LinkedList;

/* loaded from: classes3.dex */
class t extends LinkedList {
    public t(he.g gVar) {
        l(gVar);
    }

    private void l(he.g gVar) {
        he.j G = gVar.G();
        if (G != null) {
            offer(G);
            m(G);
        }
    }

    private void m(he.n nVar) {
        he.o o02 = nVar.o0();
        int length = o02.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            he.n d10 = o02.d(i10);
            if (d10.t0() != 8) {
                offer(d10);
                m(d10);
            }
        }
    }
}
