package c5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class W extends c0 {

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6585U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W() {
        super(true);
        boolean z2 = true;
        E(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c0.f6601T;
        InterfaceC0757k interfaceC0757k = (InterfaceC0757k) atomicReferenceFieldUpdater.get(this);
        C0758l c0758l = interfaceC0757k instanceof C0758l ? (C0758l) interfaceC0757k : null;
        if (c0758l != null) {
            c0 i5 = c0758l.i();
            while (!i5.z()) {
                InterfaceC0757k interfaceC0757k2 = (InterfaceC0757k) atomicReferenceFieldUpdater.get(i5);
                C0758l c0758l2 = interfaceC0757k2 instanceof C0758l ? (C0758l) interfaceC0757k2 : null;
                if (c0758l2 != null) {
                    i5 = c0758l2.i();
                }
            }
            this.f6585U = z2;
        }
        z2 = false;
        this.f6585U = z2;
    }

    @Override // c5.c0
    public final boolean A() {
        return true;
    }

    @Override // c5.c0
    public final boolean z() {
        return this.f6585U;
    }
}
