package p107gc;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class R4 extends P4 {
    public R4(byte[] bArr) {
        super(bArr);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        w10.d(4, this.f27923a);
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f27923a;
        return C2849z.a(bArr.length) + 1 + bArr.length;
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }
}
