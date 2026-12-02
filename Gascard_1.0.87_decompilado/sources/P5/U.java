package P5;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class U extends a0 {

    /* renamed from: M, reason: collision with root package name */
    public final boolean f3767M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U() {
        super(true);
        C0591k c0591k;
        C0591k c0591k2;
        boolean z3 = true;
        B(null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a0.f3781L;
        InterfaceC0590j interfaceC0590j = (InterfaceC0590j) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0590j instanceof C0591k) {
            c0591k = (C0591k) interfaceC0590j;
        } else {
            c0591k = null;
        }
        if (c0591k != null) {
            a0 j = c0591k.j();
            while (!j.w()) {
                InterfaceC0590j interfaceC0590j2 = (InterfaceC0590j) atomicReferenceFieldUpdater.get(j);
                if (interfaceC0590j2 instanceof C0591k) {
                    c0591k2 = (C0591k) interfaceC0590j2;
                } else {
                    c0591k2 = null;
                }
                if (c0591k2 != null) {
                    j = c0591k2.j();
                }
            }
            this.f3767M = z3;
        }
        z3 = false;
        this.f3767M = z3;
    }

    @Override // P5.a0
    public final boolean w() {
        return this.f3767M;
    }

    @Override // P5.a0
    public final boolean x() {
        return true;
    }
}
