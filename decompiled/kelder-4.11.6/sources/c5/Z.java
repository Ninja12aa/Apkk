package c5;

/* loaded from: classes.dex */
public final class Z extends C0754h {

    /* renamed from: a0, reason: collision with root package name */
    public final C0760n f6587a0;

    public Z(I4.f fVar, C0760n c0760n) {
        super(1, fVar);
        this.f6587a0 = c0760n;
    }

    @Override // c5.C0754h
    public final Throwable p(c0 c0Var) {
        Throwable d4;
        C0760n c0760n = this.f6587a0;
        c0760n.getClass();
        Object obj = c0.f6600S.get(c0760n);
        return (!(obj instanceof b0) || (d4 = ((b0) obj).d()) == null) ? obj instanceof C0762p ? ((C0762p) obj).f6631a : c0Var.n() : d4;
    }

    @Override // c5.C0754h
    public final String w() {
        return "AwaitContinuation";
    }
}
