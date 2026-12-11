package D;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: D.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0099p extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1154a = new ArrayList();

    public C0099p(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0097o abstractC0097o = (AbstractC0097o) it.next();
            if (!(abstractC0097o instanceof C0101q)) {
                this.f1154a.add(abstractC0097o);
            }
        }
    }

    @Override // D.AbstractC0097o
    public final void a(int i5) {
        Iterator it = this.f1154a.iterator();
        while (it.hasNext()) {
            ((AbstractC0097o) it.next()).a(i5);
        }
    }

    @Override // D.AbstractC0097o
    public final void b(int i5, InterfaceC0110v interfaceC0110v) {
        Iterator it = this.f1154a.iterator();
        while (it.hasNext()) {
            ((AbstractC0097o) it.next()).b(i5, interfaceC0110v);
        }
    }

    @Override // D.AbstractC0097o
    public final void c(int i5, r rVar) {
        Iterator it = this.f1154a.iterator();
        while (it.hasNext()) {
            ((AbstractC0097o) it.next()).c(i5, rVar);
        }
    }

    @Override // D.AbstractC0097o
    public final void d(int i5) {
        Iterator it = this.f1154a.iterator();
        while (it.hasNext()) {
            ((AbstractC0097o) it.next()).d(i5);
        }
    }
}
