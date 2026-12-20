package p107gc;

import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2779n0 implements N {
    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        int length = bArr.length - i10;
        bArr[i10] = -128;
        while (true) {
            i10++;
            if (i10 >= bArr.length) {
                return length;
            }
            bArr[i10] = 0;
        }
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
    }

    @Override // p107gc.N
    public final int c(byte[] bArr) throws C2750i1 {
        int length = bArr.length - 1;
        while (length > 0 && bArr[length] == 0) {
            length--;
        }
        if (bArr[length] == -128) {
            return bArr.length - length;
        }
        throw new C2750i1("pad block corrupted");
    }
}
