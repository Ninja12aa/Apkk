package p107gc;

/* JADX INFO: renamed from: gc.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2795p4 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28377b;

    private C2795p4(AbstractC2730f abstractC2730f) {
        this.f28376a = P4.s(abstractC2730f.t(0)).t();
        this.f28377b = abstractC2730f.size() == 2 ? C2777m4.s(abstractC2730f.t(1)).v().intValue() : 12;
    }

    public C2795p4(byte[] bArr, int i10) {
        this.f28376a = C2761k0.d(bArr);
        this.f28377b = i10;
    }

    public static C2795p4 e(Object obj) {
        if (obj instanceof C2795p4) {
            return (C2795p4) obj;
        }
        if (obj != null) {
            return new C2795p4(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new R4(this.f28376a));
        int i10 = this.f28377b;
        if (i10 != 12) {
            b10.b(new C2777m4(i10));
        }
        return new C2706b(b10);
    }
}
