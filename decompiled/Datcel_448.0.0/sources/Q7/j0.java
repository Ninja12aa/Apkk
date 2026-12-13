package Q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class j0 extends u0 {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5577c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0() {
        super(true);
        boolean z8 = true;
        z(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.f5614b;
        InterfaceC0237p interfaceC0237p = (InterfaceC0237p) atomicReferenceFieldUpdater.get(this);
        C0238q c0238q = interfaceC0237p instanceof C0238q ? (C0238q) interfaceC0237p : null;
        if (c0238q != null) {
            u0 j9 = c0238q.j();
            while (!j9.t()) {
                InterfaceC0237p interfaceC0237p2 = (InterfaceC0237p) atomicReferenceFieldUpdater.get(j9);
                C0238q c0238q2 = interfaceC0237p2 instanceof C0238q ? (C0238q) interfaceC0237p2 : null;
                if (c0238q2 != null) {
                    j9 = c0238q2.j();
                }
            }
            this.f5577c = z8;
        }
        z8 = false;
        this.f5577c = z8;
    }

    @Override // Q7.u0
    public final boolean t() {
        return this.f5577c;
    }

    @Override // Q7.u0
    public final boolean u() {
        return true;
    }
}
