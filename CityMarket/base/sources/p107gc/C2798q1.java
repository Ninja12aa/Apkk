package p107gc;

/* JADX INFO: renamed from: gc.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2798q1 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28386g;

    public C2798q1(int i10, int i11, L4 l9, C2719d0 c2719d0, Y y10, Y y11, F4 f10) {
        this.f28380a = i10;
        this.f28381b = i11;
        int i12 = l9.f27865b;
        this.f28382c = new byte[]{(byte) i12, (byte) (i12 >>> 8), (byte) (i12 >>> 16), (byte) (i12 >>> 24)};
        this.f28383d = c2719d0.f();
        this.f28384e = f10.a();
        this.f28385f = y10.a();
        this.f28386g = y11.a();
    }

    private C2798q1(AbstractC2730f abstractC2730f) {
        this.f28380a = ((C2777m4) abstractC2730f.t(0)).v().intValue();
        this.f28381b = ((C2777m4) abstractC2730f.t(1)).v().intValue();
        this.f28382c = ((P4) abstractC2730f.t(2)).t();
        this.f28383d = ((P4) abstractC2730f.t(3)).t();
        this.f28385f = ((P4) abstractC2730f.t(4)).t();
        this.f28386g = ((P4) abstractC2730f.t(5)).t();
        this.f28384e = ((P4) abstractC2730f.t(6)).t();
    }

    public static C2798q1 e(o5 o5Var) {
        if (o5Var != null) {
            return new C2798q1(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(this.f28380a));
        b10.b(new C2777m4(this.f28381b));
        b10.b(new R4(this.f28382c));
        b10.b(new R4(this.f28383d));
        b10.b(new R4(this.f28385f));
        b10.b(new R4(this.f28386g));
        b10.b(new R4(this.f28384e));
        return new C2706b(b10);
    }
}
