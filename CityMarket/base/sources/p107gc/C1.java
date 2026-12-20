package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class C1 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F4 f27642c;

    public C1(int i10, int i11, F4 f10) {
        this.f27640a = i10;
        this.f27641b = i11;
        this.f27642c = new F4(f10);
    }

    private C1(AbstractC2730f abstractC2730f) {
        this.f27640a = ((C2777m4) abstractC2730f.t(0)).v().intValue();
        this.f27641b = ((C2777m4) abstractC2730f.t(1)).v().intValue();
        this.f27642c = new F4(((P4) abstractC2730f.t(2)).t());
    }

    public static C1 e(o5 o5Var) {
        if (o5Var != null) {
            return new C1(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(this.f27640a));
        b10.b(new C2777m4(this.f27641b));
        b10.b(new R4(this.f27642c.a()));
        return new C2706b(b10);
    }
}
