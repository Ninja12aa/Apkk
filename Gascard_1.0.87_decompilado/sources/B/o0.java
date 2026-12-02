package B;

import H.AbstractC0089n;
import H.InterfaceC0104v;
import O2.O0;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o0 extends AbstractC0089n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f280a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f281b;

    public /* synthetic */ o0(int i6, Object obj) {
        this.f280a = i6;
        this.f281b = obj;
    }

    @Override // H.AbstractC0089n
    public void b(int i6, InterfaceC0104v interfaceC0104v) {
        switch (this.f280a) {
            case 0:
                p0 p0Var = (p0) this.f281b;
                synchronized (p0Var.f282H) {
                    try {
                        if (!p0Var.f286X) {
                            p0Var.f290b0.put(interfaceC0104v.d(), new L.c(interfaceC0104v));
                            p0Var.e();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 1:
            default:
                return;
            case 2:
                T.h hVar = (T.h) ((WeakReference) this.f281b).get();
                if (hVar != null) {
                    Iterator it = hVar.f4186H.iterator();
                    while (it.hasNext()) {
                        H.G0 g02 = ((L0) it.next()).f156n;
                        Iterator it2 = g02.f1167g.f1222d.iterator();
                        while (it2.hasNext()) {
                            ((AbstractC0089n) it2.next()).b(i6, new T.i(interfaceC0104v, g02.f1167g.f1224f, -1L));
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override // H.AbstractC0089n
    public void d(int i6) {
        switch (this.f280a) {
            case 1:
                O0.d().execute(new A.d(5, this));
                return;
            default:
                return;
        }
    }

    public o0(T.h hVar) {
        this.f280a = 2;
        this.f281b = new WeakReference(hVar);
    }
}
