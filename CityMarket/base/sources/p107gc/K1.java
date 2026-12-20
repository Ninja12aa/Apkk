package p107gc;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
public class K1 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f27817a = null;

    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            SecureRandom secureRandom = this.f27817a;
            if (secureRandom == null) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = (byte) secureRandom.nextInt();
            }
            i10++;
        }
        bArr[i10] = length;
        return length;
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
        this.f27817a = secureRandom;
    }

    @Override // p107gc.N
    public final int c(byte[] bArr) throws C2750i1 {
        int i10 = bArr[bArr.length - 1] & 255;
        if (i10 <= bArr.length) {
            return i10;
        }
        throw new C2750i1("pad block corrupted");
    }
}
