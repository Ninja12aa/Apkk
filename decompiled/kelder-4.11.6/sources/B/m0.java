package B;

import D.AbstractC0097o;
import D.InterfaceC0110v;
import D.Q0;
import X2.AbstractC0329u;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m0 extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f233b;

    public /* synthetic */ m0(int i5, Object obj) {
        this.f232a = i5;
        this.f233b = obj;
    }

    @Override // D.AbstractC0097o
    public void b(int i5, InterfaceC0110v interfaceC0110v) {
        switch (this.f232a) {
            case 0:
                n0 n0Var = (n0) this.f233b;
                synchronized (n0Var.f240S) {
                    try {
                        if (n0Var.f244W) {
                            return;
                        }
                        n0Var.f248a0.put(interfaceC0110v.c(), new I.c(interfaceC0110v));
                        n0Var.g();
                        return;
                    } finally {
                    }
                }
            case 1:
            default:
                return;
            case 2:
                Iterator it = ((Q.g) this.f233b).f2914S.iterator();
                while (it.hasNext()) {
                    Q0 q0 = ((G0) it.next()).f109m;
                    Iterator it2 = q0.f976g.f956e.iterator();
                    while (it2.hasNext()) {
                        ((AbstractC0097o) it2.next()).b(i5, new Q.h(interfaceC0110v, q0.f976g.f958g, -1L));
                    }
                }
                return;
        }
    }

    @Override // D.AbstractC0097o
    public void d(int i5) {
        switch (this.f232a) {
            case 1:
                AbstractC0329u.d().execute(new A.b(3, this));
                break;
        }
    }
}
