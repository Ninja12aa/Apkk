package p107gc;

import p183l7.i;

/* JADX INFO: loaded from: classes3.dex */
public class O4 extends V3 implements InterfaceC2771l4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O4(int i10) {
        super(i10);
        if (i10 != 128 && i10 != 256) {
            throw new IllegalArgumentException(i.h("'bitLength' ", i10, " not supported for SHAKE"));
        }
    }

    @Override // p107gc.V3, p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        int iD = d();
        d(i10, iD, bArr);
        return iD;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHAKE" + this.f28056e;
    }

    @Override // p107gc.InterfaceC2771l4
    public final int d(int i10, int i11, byte[] bArr) {
        if (!this.f28057f) {
            f(15, 4);
        }
        g(bArr, i10, ((long) i11) * 8);
        b();
        return i11;
    }
}
