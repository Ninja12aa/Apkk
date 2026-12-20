package p107gc;

import android.support.v4.media.session.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class C4 extends o5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f27644c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f27646b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27647a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f27648b;

        public a(byte[] bArr) {
            this.f27647a = C2761k0.f(bArr);
            this.f27648b = bArr;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return C2761k0.c(this.f27648b, ((a) obj).f27648b);
        }

        public final int hashCode() {
            return this.f27647a;
        }
    }

    public C4(C4 c10, String str) {
        if (!x(0, str)) {
            throw new IllegalArgumentException(c.k("string ", str, " not a valid OID branch"));
        }
        this.f27645a = Dc.a.m(new StringBuilder(), c10.f27645a, ".", str);
    }

    public C4(String str) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("'identifier' cannot be null");
        }
        boolean zX = false;
        if (str.length() >= 3 && str.charAt(1) == '.' && (cCharAt = str.charAt(0)) >= '0' && cCharAt <= '2') {
            zX = x(2, str);
        }
        if (!zX) {
            throw new IllegalArgumentException(c.k("string ", str, " not an OID"));
        }
        this.f27645a = str;
    }

    public C4(byte[] bArr) {
        int i10;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        BigInteger bigIntegerShiftLeft = null;
        int i11 = 0;
        long j10 = 0;
        while (i11 != bArr.length) {
            byte b10 = bArr[i11];
            if (j10 <= 72057594037927808L) {
                i10 = i11;
                long j11 = j10 + ((long) (b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            stringBuffer.append('0');
                        } else if (j11 < 80) {
                            stringBuffer.append('1');
                            j11 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j11 -= 80;
                        }
                        z10 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(j11);
                    j10 = 0;
                } else {
                    j10 = j11 << 7;
                }
            } else {
                i10 = i11;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j10) : bigIntegerShiftLeft).or(BigInteger.valueOf(b10 & 127));
                if ((b10 & 128) == 0) {
                    if (z10) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z10 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j10 = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
            i11 = i10 + 1;
        }
        this.f27645a = stringBuffer.toString();
        this.f27646b = C2761k0.d(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C4 s(InterfaceC2823u3 interfaceC2823u3) {
        if (interfaceC2823u3 == 0 || (interfaceC2823u3 instanceof C4)) {
            return (C4) interfaceC2823u3;
        }
        if (interfaceC2823u3.c() instanceof C4) {
            return (C4) interfaceC2823u3.c();
        }
        if (!(interfaceC2823u3 instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(interfaceC2823u3.getClass().getName()));
        }
        try {
            return (C4) o5.e((byte[]) interfaceC2823u3);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
        }
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & 127);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) ((((int) j10) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    public static void w(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i10 = iBitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    public static boolean x(int i10, String str) {
        boolean z10;
        char cCharAt;
        int length = str.length();
        do {
            z10 = false;
            while (true) {
                length--;
                if (length < i10) {
                    return z10;
                }
                cCharAt = str.charAt(length);
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                z10 = true;
            }
            if (cCharAt != '.') {
                break;
            }
        } while (z10);
        return false;
    }

    public final C4 A() {
        a aVar = new a(z());
        ConcurrentHashMap concurrentHashMap = f27644c;
        C4 c10 = (C4) concurrentHashMap.get(aVar);
        if (c10 != null) {
            return c10;
        }
        C4 c11 = (C4) concurrentHashMap.putIfAbsent(aVar, this);
        return c11 == null ? this : c11;
    }

    @Override // p107gc.o5
    public final void f(W4 w10) throws IOException {
        byte[] bArrZ = z();
        w10.b(6);
        w10.g(bArrZ.length);
        w10.f28076a.write(bArrZ);
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (o5Var == this) {
            return true;
        }
        if (!(o5Var instanceof C4)) {
            return false;
        }
        return this.f27645a.equals(((C4) o5Var).f27645a);
    }

    @Override // p107gc.o5
    public final int h() {
        int length = z().length;
        return C2849z.a(length) + 1 + length;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        return this.f27645a.hashCode();
    }

    @Override // p107gc.o5
    public final boolean i() {
        return false;
    }

    public final void t(ByteArrayOutputStream byteArrayOutputStream) {
        Q2 q10 = new Q2(this.f27645a);
        int i10 = Integer.parseInt(q10.a()) * 40;
        String strA = q10.a();
        if (strA.length() <= 18) {
            v(byteArrayOutputStream, Long.parseLong(strA) + ((long) i10));
        } else {
            w(byteArrayOutputStream, new BigInteger(strA).add(BigInteger.valueOf(i10)));
        }
        while (q10.f27948b != -1) {
            String strA2 = q10.a();
            if (strA2.length() <= 18) {
                v(byteArrayOutputStream, Long.parseLong(strA2));
            } else {
                w(byteArrayOutputStream, new BigInteger(strA2));
            }
        }
    }

    public final String toString() {
        return this.f27645a;
    }

    public final void y(String str) {
        new C4(this, str);
    }

    public final synchronized byte[] z() {
        try {
            if (this.f27646b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                t(byteArrayOutputStream);
                this.f27646b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f27646b;
    }
}
