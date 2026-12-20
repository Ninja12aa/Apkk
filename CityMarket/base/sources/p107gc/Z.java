package p107gc;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class Z implements N {
    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        int length = bArr.length - i10;
        int i11 = 0;
        if (i10 <= 0 ? (bArr[bArr.length - 1] & 1) == 0 : (bArr[i10 - 1] & 1) == 0) {
            i11 = 255;
        }
        byte b10 = (byte) i11;
        while (i10 < bArr.length) {
            bArr[i10] = b10;
            i10++;
        }
        return length;
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
    }

    @Override // p107gc.N
    public final int c(byte[] bArr) {
        byte b10 = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        while (length > 0 && bArr[length - 1] == b10) {
            length--;
        }
        return bArr.length - length;
    }
}
