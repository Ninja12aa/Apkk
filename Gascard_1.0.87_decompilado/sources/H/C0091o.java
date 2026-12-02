package H;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0091o extends AbstractC0089n {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1357a = new ArrayList();

    public C0091o(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0089n abstractC0089n = (AbstractC0089n) it.next();
            if (!(abstractC0089n instanceof C0093p)) {
                this.f1357a.add(abstractC0089n);
            }
        }
    }

    @Override // H.AbstractC0089n
    public final void a(int i6) {
        Iterator it = this.f1357a.iterator();
        while (it.hasNext()) {
            ((AbstractC0089n) it.next()).a(i6);
        }
    }

    @Override // H.AbstractC0089n
    public final void b(int i6, InterfaceC0104v interfaceC0104v) {
        Iterator it = this.f1357a.iterator();
        while (it.hasNext()) {
            ((AbstractC0089n) it.next()).b(i6, interfaceC0104v);
        }
    }

    @Override // H.AbstractC0089n
    public final void c(int i6, N2.u uVar) {
        Iterator it = this.f1357a.iterator();
        while (it.hasNext()) {
            ((AbstractC0089n) it.next()).c(i6, uVar);
        }
    }

    @Override // H.AbstractC0089n
    public final void d(int i6) {
        Iterator it = this.f1357a.iterator();
        while (it.hasNext()) {
            ((AbstractC0089n) it.next()).d(i6);
        }
    }
}
