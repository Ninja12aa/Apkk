package p107gc;

/* JADX INFO: renamed from: gc.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2804r2 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2777m4 f28408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final U f28411d;

    public C2804r2(int i10, int i11, U u10) {
        this.f28408a = new C2777m4(0L);
        this.f28409b = i10;
        this.f28410c = i11;
        this.f28411d = u10;
    }

    private C2804r2(AbstractC2730f abstractC2730f) {
        this.f28408a = C2777m4.s(abstractC2730f.t(0));
        this.f28409b = C2777m4.s(abstractC2730f.t(1)).v().intValue();
        this.f28410c = C2777m4.s(abstractC2730f.t(2)).v().intValue();
        this.f28411d = U.e(abstractC2730f.t(3));
    }

    public static C2804r2 e(Object obj) {
        if (obj instanceof C2804r2) {
            return (C2804r2) obj;
        }
        if (obj != null) {
            return new C2804r2(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(this.f28408a);
        b10.b(new C2777m4(this.f28409b));
        b10.b(new C2777m4(this.f28410c));
        b10.b(this.f28411d);
        return new C2706b(b10);
    }
}
