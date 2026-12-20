package p107gc;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class Q3 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27950b;

    private Q3(AbstractC2730f abstractC2730f) {
        if (!C2777m4.s(abstractC2730f.t(0)).v().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f27949a = C2761k0.d(P4.s(abstractC2730f.t(1)).t());
        this.f27950b = C2761k0.d(P4.s(abstractC2730f.t(2)).t());
    }

    public Q3(byte[] bArr, byte[] bArr2) {
        this.f27949a = C2761k0.d(bArr);
        this.f27950b = C2761k0.d(bArr2);
    }

    public static Q3 e(o5 o5Var) {
        if (o5Var != null) {
            return new Q3(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(0L));
        b10.b(new R4(this.f27949a));
        b10.b(new R4(this.f27950b));
        return new C2706b(b10);
    }
}
