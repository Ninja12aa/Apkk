package nc;

import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.math.BigInteger;

/* loaded from: classes3.dex */
public class k extends s {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f31998a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31999b;

    public k(long j10) {
        this.f31998a = BigInteger.valueOf(j10).toByteArray();
        this.f31999b = 0;
    }

    public static k C(Object obj) {
        if (obj == null || (obj instanceof k)) {
            return (k) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (k) s.y((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static k D(y yVar, boolean z10) {
        s D = yVar.D();
        return (z10 || (D instanceof k)) ? C(D) : new k(o.C(D).E());
    }

    static int I(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 4);
        int i12 = i11 & bArr[max];
        while (true) {
            max++;
            if (max >= length) {
                return i12;
            }
            i12 = (i12 << 8) | (bArr[max] & j3.f23711c);
        }
    }

    static boolean K(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || xd.f.b("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    static long L(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 8);
        long j10 = i11 & bArr[max];
        while (true) {
            max++;
            if (max >= length) {
                return j10;
            }
            j10 = (j10 << 8) | (bArr[max] & UnsignedBytes.MAX_VALUE);
        }
    }

    static int R(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    public BigInteger E() {
        return new BigInteger(this.f31998a);
    }

    public boolean H(BigInteger bigInteger) {
        return bigInteger != null && I(this.f31998a, this.f31999b, -1) == bigInteger.intValue() && E().equals(bigInteger);
    }

    public int J() {
        byte[] bArr = this.f31998a;
        int length = bArr.length;
        int i10 = this.f31999b;
        if (length - i10 <= 4) {
            return I(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public long Q() {
        byte[] bArr = this.f31998a;
        int length = bArr.length;
        int i10 = this.f31999b;
        if (length - i10 <= 8) {
            return L(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return xd.a.j(this.f31998a);
    }

    public String toString() {
        return E().toString();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar instanceof k) {
            return xd.a.a(this.f31998a, ((k) sVar).f31998a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 2, this.f31998a);
    }

    @Override // nc.s
    int w() {
        return b2.a(this.f31998a.length) + 1 + this.f31998a.length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }

    public k(BigInteger bigInteger) {
        this.f31998a = bigInteger.toByteArray();
        this.f31999b = 0;
    }

    public k(byte[] bArr) {
        this(bArr, true);
    }

    k(byte[] bArr, boolean z10) {
        if (K(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f31998a = z10 ? xd.a.d(bArr) : bArr;
        this.f31999b = R(bArr);
    }
}
