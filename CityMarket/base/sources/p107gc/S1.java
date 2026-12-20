package p107gc;

import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class S1 implements PrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[][] f27957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short[] f27958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short[][] f27959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short[] f27960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2712c[] f27961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f27962f;

    public S1(C2734f3 c2734f3) {
        this(c2734f3.f28231a, c2734f3.f28232b, c2734f3.f28233c, c2734f3.f28234d, c2734f3.f28235e, c2734f3.f28236f);
    }

    public S1(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, C2712c[] c2712cArr) {
        this.f27957a = sArr;
        this.f27958b = sArr2;
        this.f27959c = sArr3;
        this.f27960d = sArr4;
        this.f27962f = iArr;
        this.f27961e = c2712cArr;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof S1)) {
            return false;
        }
        S1 s10 = (S1) obj;
        boolean zEquals = C2807s.d(this.f27957a, s10.f27957a) && C2807s.d(this.f27959c, s10.f27959c) && C2807s.c(this.f27958b, s10.f27958b) && C2807s.c(this.f27960d, s10.f27960d) && Arrays.equals(this.f27962f, s10.f27962f);
        C2712c[] c2712cArr = this.f27961e;
        int length = c2712cArr.length;
        C2712c[] c2712cArr2 = s10.f27961e;
        if (length != c2712cArr2.length) {
            return false;
        }
        for (int length2 = c2712cArr.length - 1; length2 >= 0; length2--) {
            zEquals &= c2712cArr[length2].equals(c2712cArr2[length2]);
        }
        return zEquals;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        try {
            return new C2814t0(new U(m5.f28345a, E4.f27693a), new X2(this.f27957a, this.f27958b, this.f27959c, this.f27960d, this.f27962f, this.f27961e)).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "PKCS#8";
    }

    public final int hashCode() {
        int i10;
        C2712c[] c2712cArr = this.f27961e;
        int iG = (C2761k0.g(this.f27960d) + ((C2761k0.a(this.f27959c) + ((C2761k0.g(this.f27958b) + ((C2761k0.a(this.f27957a) + (c2712cArr.length * 37)) * 37)) * 37)) * 37)) * 37;
        int[] iArr = this.f27962f;
        if (iArr == null) {
            i10 = 0;
        } else {
            int length = iArr.length;
            int i11 = length + 1;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                i11 = (i11 * 257) ^ iArr[length];
            }
            i10 = i11;
        }
        int iHashCode = iG + i10;
        for (int length2 = c2712cArr.length - 1; length2 >= 0; length2--) {
            iHashCode = (iHashCode * 37) + c2712cArr[length2].hashCode();
        }
        return iHashCode;
    }
}
