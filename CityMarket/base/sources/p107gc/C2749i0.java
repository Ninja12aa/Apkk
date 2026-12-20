package p107gc;

import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2749i0 implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecureRandom f28255a;

    @Override // p107gc.N
    public final int a(int i10, byte[] bArr) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length - 1) {
            bArr[i10] = (byte) this.f28255a.nextInt();
            i10++;
        }
        bArr[i10] = length;
        return length;
    }

    @Override // p107gc.N
    public final void b(SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
        }
        this.f28255a = secureRandom;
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
