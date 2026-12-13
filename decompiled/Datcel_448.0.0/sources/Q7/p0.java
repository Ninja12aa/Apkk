package Q7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class p0 extends V7.b {

    /* renamed from: b, reason: collision with root package name */
    public final l0 f5595b;

    /* renamed from: c, reason: collision with root package name */
    public v0 f5596c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f5597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0216b0 f5598e;

    public p0(l0 l0Var, u0 u0Var, InterfaceC0216b0 interfaceC0216b0) {
        this.f5597d = u0Var;
        this.f5598e = interfaceC0216b0;
        this.f5595b = l0Var;
    }

    @Override // V7.b
    public final void b(Object obj, Object obj2) {
        V7.k kVar = (V7.k) obj;
        boolean z8 = obj2 == null;
        V7.k kVar2 = this.f5595b;
        V7.k kVar3 = z8 ? kVar2 : this.f5596c;
        if (kVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V7.k.f7136a;
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, this, kVar3)) {
                if (atomicReferenceFieldUpdater.get(kVar) != this) {
                    return;
                }
            }
            if (z8) {
                V7.k kVar4 = this.f5596c;
                kotlin.jvm.internal.k.c(kVar4);
                kVar2.f(kVar4);
            }
        }
    }

    @Override // V7.b
    public final V7.v c(Object obj) {
        if (this.f5597d.w() == this.f5598e) {
            return null;
        }
        return V7.a.f7116e;
    }
}
