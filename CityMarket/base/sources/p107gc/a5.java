package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public class a5 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2777m4 f28139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f28140b;

    public a5(U u10) {
        this.f28139a = new C2777m4(0L);
        this.f28140b = u10;
    }

    private a5(AbstractC2730f abstractC2730f) {
        this.f28139a = C2777m4.s(abstractC2730f.t(0));
        this.f28140b = U.e(abstractC2730f.t(1));
    }

    public static final a5 e(Object obj) {
        if (obj instanceof a5) {
            return (a5) obj;
        }
        if (obj != null) {
            return new a5(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(this.f28139a);
        b10.b(this.f28140b);
        return new C2706b(b10);
    }
}
