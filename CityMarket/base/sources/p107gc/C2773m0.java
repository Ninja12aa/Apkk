package p107gc;

import java.io.IOException;

/* JADX INFO: renamed from: gc.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2773m0 extends AbstractC2746h3 {
    public C2773m0(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        byte[] bArr = this.f28249a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        bArr2[0] = (byte) this.f28250b;
        System.arraycopy(bArr, 0, bArr2, 1, length);
        w10.d(3, bArr2);
    }

    @Override // p107gc.o5
    public final int h() {
        byte[] bArr = this.f28249a;
        return C2849z.a(bArr.length + 1) + 1 + bArr.length + 1;
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }
}
