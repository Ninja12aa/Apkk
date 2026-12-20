package p107gc;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: renamed from: gc.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2803r1 implements InterfaceC2826v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f28404d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1 f28405a = new D1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public W1 f28406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SecureRandom f28407c;

    public final void a(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        SecureRandom secureRandom;
        D1 d10 = this.f28405a;
        d10.getClass();
        boolean z11 = interfaceC2815t1 instanceof C2843y;
        d10.f27659a = z11 ? (W1) ((C2843y) interfaceC2815t1).f28515b : (W1) interfaceC2815t1;
        d10.f27660b = z10;
        if (z11) {
            C2843y c2843y = (C2843y) interfaceC2815t1;
            this.f28406b = (W1) c2843y.f28515b;
            secureRandom = c2843y.f28514a;
        } else {
            this.f28406b = (W1) interfaceC2815t1;
            secureRandom = new SecureRandom();
        }
        this.f28407c = secureRandom;
    }

    public final byte[] b(int i10, byte[] bArr) {
        BigInteger bigIntegerB;
        byte[] bArr2;
        C2721d2 c2721d2;
        BigInteger bigInteger;
        if (this.f28406b == null) {
            throw new IllegalStateException("RSA engine not initialised");
        }
        D1 d10 = this.f28405a;
        int iBitLength = (d10.f27659a.f28062a.bitLength() + 7) / 8;
        if (d10.f27660b) {
            iBitLength--;
        }
        if (i10 > iBitLength + 1) {
            throw new Q0("input too large for RSA cipher.");
        }
        int iBitLength2 = d10.f27659a.f28062a.bitLength();
        boolean z10 = d10.f27660b;
        int i11 = (iBitLength2 + 7) / 8;
        if (z10) {
            i11--;
        }
        if (i10 == i11 + 1 && !z10) {
            throw new Q0("input too large for RSA cipher.");
        }
        if (i10 != bArr.length) {
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr, 0, bArr3, 0, i10);
            bArr = bArr3;
        }
        BigInteger bigInteger2 = new BigInteger(1, bArr);
        if (bigInteger2.compareTo(d10.f27659a.f28062a) >= 0) {
            throw new Q0("input too large for RSA cipher.");
        }
        W1 w10 = this.f28406b;
        if (!(w10 instanceof C2721d2) || (bigInteger = (c2721d2 = (C2721d2) w10).f28184d) == null) {
            bigIntegerB = d10.b(bigInteger2);
        } else {
            BigInteger bigInteger3 = c2721d2.f28062a;
            BigInteger bigInteger4 = f28404d;
            BigInteger bigIntegerA = B.a(bigInteger4, bigInteger3.subtract(bigInteger4), this.f28407c);
            bigIntegerB = d10.b(bigIntegerA.modPow(bigInteger, bigInteger3).multiply(bigInteger2).mod(bigInteger3)).multiply(bigIntegerA.modInverse(bigInteger3)).mod(bigInteger3);
            if (!bigInteger2.equals(bigIntegerB.modPow(bigInteger, bigInteger3))) {
                throw new IllegalStateException("RSA engine faulty decryption/signing detected");
            }
        }
        byte[] byteArray = bigIntegerB.toByteArray();
        if (d10.f27660b) {
            if (byteArray[0] == 0 && byteArray.length > d10.a()) {
                int length = byteArray.length - 1;
                bArr2 = new byte[length];
                System.arraycopy(byteArray, 1, bArr2, 0, length);
            } else {
                if (byteArray.length >= d10.a()) {
                    return byteArray;
                }
                int iA = d10.a();
                bArr2 = new byte[iA];
                System.arraycopy(byteArray, 0, bArr2, iA - byteArray.length, byteArray.length);
            }
        } else {
            if (byteArray[0] != 0) {
                return byteArray;
            }
            int length2 = byteArray.length - 1;
            bArr2 = new byte[length2];
            System.arraycopy(byteArray, 1, bArr2, 0, length2);
        }
        return bArr2;
    }
}
