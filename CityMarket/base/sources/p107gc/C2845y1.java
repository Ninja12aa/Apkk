package p107gc;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;

/* JADX INFO: renamed from: gc.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2845y1 implements Key, PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2763k2 f28517a;

    public C2845y1(C2814t0 c2814t0) {
        byte[] bArrT = P4.s(c2814t0.f()).t();
        int length = bArrT.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            int i11 = i10 * 2;
            sArr[i10] = (short) (((bArrT[i11 + 1] & 255) << 8) | (bArrT[i11] & 255));
        }
        this.f28517a = new C2763k2(sArr);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C2845y1)) {
            return false;
        }
        short[] sArrE = C2761k0.e(this.f28517a.f28312a);
        short[] sArrE2 = C2761k0.e(((C2845y1) obj).f28517a.f28312a);
        if (sArrE != sArrE2) {
            if (sArrE == null || sArrE2 == null || sArrE.length != sArrE2.length) {
                return false;
            }
            for (int i10 = 0; i10 != sArrE.length; i10++) {
                if (sArrE[i10] != sArrE2[i10]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            U u10 = new U(m5.f28349e);
            short[] sArrE = C2761k0.e(this.f28517a.f28312a);
            byte[] bArr = new byte[sArrE.length * 2];
            for (int i10 = 0; i10 != sArrE.length; i10++) {
                short s10 = sArrE[i10];
                int i11 = i10 * 2;
                bArr[i11] = (byte) s10;
                bArr[i11 + 1] = (byte) (s10 >>> 8);
            }
            return new C2814t0(u10, new R4(bArr)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        return C2761k0.g(C2761k0.e(this.f28517a.f28312a));
    }
}
