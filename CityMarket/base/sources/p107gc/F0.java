package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class F0 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U f27701f;

    public F0(int i10, int i11, L4 l9, C2719d0 c2719d0, Y y10, U u10) {
        this.f27696a = i10;
        this.f27697b = i11;
        int i12 = l9.f27865b;
        this.f27698c = new byte[]{(byte) i12, (byte) (i12 >>> 8), (byte) (i12 >>> 16), (byte) (i12 >>> 24)};
        this.f27699d = c2719d0.f();
        this.f27700e = y10.a();
        this.f27701f = u10;
    }

    private F0(AbstractC2730f abstractC2730f) {
        this.f27696a = ((C2777m4) abstractC2730f.t(0)).v().intValue();
        this.f27697b = ((C2777m4) abstractC2730f.t(1)).v().intValue();
        this.f27698c = ((P4) abstractC2730f.t(2)).t();
        this.f27699d = ((P4) abstractC2730f.t(3)).t();
        this.f27700e = ((P4) abstractC2730f.t(4)).t();
        this.f27701f = U.e(abstractC2730f.t(5));
    }

    public static F0 e(o5 o5Var) {
        if (o5Var != null) {
            return new F0(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(this.f27696a));
        b10.b(new C2777m4(this.f27697b));
        b10.b(new R4(this.f27698c));
        b10.b(new R4(this.f27699d));
        b10.b(new R4(this.f27700e));
        b10.b(this.f27701f);
        return new C2706b(b10);
    }
}
