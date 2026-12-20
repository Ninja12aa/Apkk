package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class S0 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F4 f27955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U f27956d;

    public S0(int i10, int i11, F4 f10, U u10) {
        this.f27953a = i10;
        this.f27954b = i11;
        this.f27955c = new F4(f10.a());
        this.f27956d = u10;
    }

    private S0(AbstractC2730f abstractC2730f) {
        this.f27953a = ((C2777m4) abstractC2730f.t(0)).v().intValue();
        this.f27954b = ((C2777m4) abstractC2730f.t(1)).v().intValue();
        this.f27955c = new F4(((P4) abstractC2730f.t(2)).t());
        this.f27956d = U.e(abstractC2730f.t(3));
    }

    public static S0 e(o5 o5Var) {
        if (o5Var != null) {
            return new S0(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(this.f27953a));
        b10.b(new C2777m4(this.f27954b));
        b10.b(new R4(this.f27955c.a()));
        b10.b(this.f27956d);
        return new C2706b(b10);
    }
}
