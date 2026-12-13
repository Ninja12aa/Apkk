package V7;

import Q7.AbstractC0213a;
import Q7.E;
import a.AbstractC0345a;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public class s extends AbstractC0213a implements B7.d {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1572f f7150d;

    public s(InterfaceC1572f interfaceC1572f, z7.k kVar) {
        super(kVar, true);
        this.f7150d = interfaceC1572f;
    }

    @Override // Q7.u0
    public final boolean B() {
        return true;
    }

    @Override // Q7.u0
    public void g(Object obj) {
        a.g(E.r(obj), AbstractC0345a.m(this.f7150d));
    }

    @Override // B7.d
    public final B7.d getCallerFrame() {
        InterfaceC1572f interfaceC1572f = this.f7150d;
        if (interfaceC1572f instanceof B7.d) {
            return (B7.d) interfaceC1572f;
        }
        return null;
    }

    @Override // Q7.u0
    public void h(Object obj) {
        this.f7150d.resumeWith(E.r(obj));
    }
}
