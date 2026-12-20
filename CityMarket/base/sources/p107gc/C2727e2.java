package p107gc;

/* JADX INFO: renamed from: gc.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2727e2 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2777m4 f28215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f28217c;

    public C2727e2(int i10, U u10) {
        this.f28215a = new C2777m4(0L);
        this.f28216b = i10;
        this.f28217c = u10;
    }

    private C2727e2(AbstractC2730f abstractC2730f) {
        this.f28215a = C2777m4.s(abstractC2730f.t(0));
        this.f28216b = C2777m4.s(abstractC2730f.t(1)).v().intValue();
        this.f28217c = U.e(abstractC2730f.t(2));
    }

    public static C2727e2 e(Object obj) {
        if (obj instanceof C2727e2) {
            return (C2727e2) obj;
        }
        if (obj != null) {
            return new C2727e2(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(this.f28215a);
        b10.b(new C2777m4(this.f28216b));
        b10.b(this.f28217c);
        return new C2706b(b10);
    }
}
