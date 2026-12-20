package cd;

import nc.a1;
import nc.s;
import nc.w0;

/* loaded from: classes3.dex */
public class l extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f6018a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6019b;

    public l(byte[] bArr, byte[] bArr2) {
        this.f6018a = xd.a.d(bArr);
        this.f6019b = xd.a.d(bArr2);
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        eVar.a(new nc.k(0L));
        eVar.a(new w0(this.f6018a));
        eVar.a(new w0(this.f6019b));
        return new a1(eVar);
    }
}
