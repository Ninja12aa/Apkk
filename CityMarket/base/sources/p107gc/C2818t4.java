package p107gc;

import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.t4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2818t4 implements N {
    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        int length = bArr.length - i10;
        while (i10 < bArr.length) {
            bArr[i10] = 0;
            i10++;
        }
        return length;
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
    }

    @Override // p107gc.N
    public final int c(byte[] bArr) {
        int length = bArr.length;
        while (length > 0 && bArr[length - 1] == 0) {
            length--;
        }
        return bArr.length - length;
    }
}
