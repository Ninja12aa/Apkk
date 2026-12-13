package Q7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class m0 extends C0234m {

    /* renamed from: v, reason: collision with root package name */
    public final u0 f5584v;

    public m0(u0 u0Var, InterfaceC1572f interfaceC1572f) {
        super(1, interfaceC1572f);
        this.f5584v = u0Var;
    }

    @Override // Q7.C0234m
    public final Throwable p(u0 u0Var) {
        Throwable b9;
        Object w9 = this.f5584v.w();
        return (!(w9 instanceof o0) || (b9 = ((o0) w9).b()) == null) ? w9 instanceof C0242v ? ((C0242v) w9).f5616a : u0Var.getCancellationException() : b9;
    }

    @Override // Q7.C0234m
    public final String w() {
        return "AwaitContinuation";
    }
}
