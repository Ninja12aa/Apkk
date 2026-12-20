package p107gc;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public class A3 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f27631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f27633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f27634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f27635f;

    public A3(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f27630a = i10;
        this.f27631b = C2761k0.d(bArr);
        this.f27632c = C2761k0.d(bArr2);
        this.f27633d = C2761k0.d(bArr3);
        this.f27634e = C2761k0.d(bArr4);
        this.f27635f = C2761k0.d(bArr5);
    }

    private A3(AbstractC2730f abstractC2730f) {
        if (!C2777m4.s(abstractC2730f.t(0)).v().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        if (abstractC2730f.size() != 2 && abstractC2730f.size() != 3) {
            throw new IllegalArgumentException("key sequence wrong size");
        }
        AbstractC2730f abstractC2730fS = AbstractC2730f.s(abstractC2730f.t(1));
        this.f27630a = C2777m4.s(abstractC2730fS.t(0)).v().intValue();
        this.f27631b = C2761k0.d(P4.s(abstractC2730fS.t(1)).t());
        this.f27632c = C2761k0.d(P4.s(abstractC2730fS.t(2)).t());
        this.f27633d = C2761k0.d(P4.s(abstractC2730fS.t(3)).t());
        this.f27634e = C2761k0.d(P4.s(abstractC2730fS.t(4)).t());
        if (abstractC2730f.size() == 3) {
            this.f27635f = C2761k0.d(P4.s(A.s(abstractC2730f.t(2)).t()).t());
        } else {
            this.f27635f = null;
        }
    }

    public static A3 e(o5 o5Var) {
        if (o5Var != null) {
            return new A3(AbstractC2730f.s(o5Var));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(0L));
        B3 b11 = new B3();
        b11.b(new C2777m4(this.f27630a));
        b11.b(new R4(this.f27631b));
        b11.b(new R4(this.f27632c));
        b11.b(new R4(this.f27633d));
        b11.b(new R4(this.f27634e));
        b10.b(new C2706b(b11));
        b10.b(new C(true, 0, new R4(this.f27635f)));
        return new C2706b(b10);
    }
}
