package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X extends C0587g {

    /* renamed from: b0, reason: collision with root package name */
    public final C0592l f3770b0;

    public X(v5.e eVar, C0592l c0592l) {
        super(1, eVar);
        this.f3770b0 = c0592l;
    }

    @Override // P5.C0587g
    public final Throwable q(a0 a0Var) {
        Throwable c6;
        C0592l c0592l = this.f3770b0;
        c0592l.getClass();
        Object obj = a0.f3780H.get(c0592l);
        if ((obj instanceof Z) && (c6 = ((Z) obj).c()) != null) {
            return c6;
        }
        if (obj instanceof C0594n) {
            return ((C0594n) obj).f3809a;
        }
        return a0Var.C();
    }

    @Override // P5.C0587g
    public final String x() {
        return "AwaitContinuation";
    }
}
