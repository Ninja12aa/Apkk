package U5;

import P2.AbstractC0468h;
import P5.AbstractC0581a;
import P5.AbstractC0603x;
import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class r extends AbstractC0581a implements InterfaceC1904d {

    /* renamed from: Q, reason: collision with root package name */
    public final v5.e f4528Q;

    public r(v5.e eVar, v5.j jVar) {
        super(jVar, true);
        this.f4528Q = eVar;
    }

    @Override // P5.a0
    public final boolean F() {
        return true;
    }

    @Override // x5.InterfaceC1904d
    public final InterfaceC1904d d() {
        v5.e eVar = this.f4528Q;
        if (eVar instanceof InterfaceC1904d) {
            return (InterfaceC1904d) eVar;
        }
        return null;
    }

    @Override // P5.a0
    public void j(Object obj) {
        b.h(AbstractC0603x.i(obj), AbstractC0468h.a(this.f4528Q));
    }

    @Override // P5.a0
    public void k(Object obj) {
        this.f4528Q.resumeWith(AbstractC0603x.i(obj));
    }

    public void X() {
    }
}
