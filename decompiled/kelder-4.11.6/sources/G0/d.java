package G0;

import C0.InterfaceC0053j;
import R4.p;
import f5.InterfaceC1329e;

/* loaded from: classes.dex */
public final class d implements InterfaceC0053j {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0053j f1695a;

    public d(InterfaceC0053j interfaceC0053j) {
        this.f1695a = interfaceC0053j;
    }

    @Override // C0.InterfaceC0053j
    public final Object a(p pVar, I4.f fVar) {
        return this.f1695a.a(new c(pVar, null), fVar);
    }

    @Override // C0.InterfaceC0053j
    public final InterfaceC1329e getData() {
        return this.f1695a.getData();
    }
}
