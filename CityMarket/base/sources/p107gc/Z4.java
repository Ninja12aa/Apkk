package p107gc;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class Z4 implements N {
    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length) {
            bArr[i10] = length;
            i10++;
        }
        return length;
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
    }

    @Override // p107gc.N
    public final int c(byte[] bArr) throws C2750i1 {
        int i10 = bArr[bArr.length - 1] & 255;
        byte b10 = (byte) i10;
        boolean z10 = (i10 > bArr.length) | (i10 == 0);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            z10 |= (bArr.length - i11 <= i10) & (bArr[i11] != b10);
        }
        if (z10) {
            throw new C2750i1("pad block corrupted");
        }
        return i10;
    }
}
