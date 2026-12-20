package p107gc;

import com.medallia.digital.mobilesdk.C2606t1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class D3 extends AbstractC2746h3 {
    public D3(InterfaceC2823u3 interfaceC2823u3) {
        super(interfaceC2823u3.c().b("DER"), 0);
    }

    public D3(byte[] bArr) {
        this(bArr, 0);
    }

    public D3(byte[] bArr, int i10) {
        super(bArr, i10);
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        byte[] bArr = this.f28249a;
        byte[] bArrD = C2761k0.d(bArr);
        int i10 = this.f28250b;
        if (i10 > 0) {
            int length = bArr.length - 1;
            bArrD[length] = (byte) (bArrD[length] & (C2606t1.f25309c << i10));
        }
        int length2 = bArrD.length;
        byte[] bArr2 = new byte[length2 + 1];
        bArr2[0] = (byte) i10;
        System.arraycopy(bArrD, 0, bArr2, 1, length2);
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
