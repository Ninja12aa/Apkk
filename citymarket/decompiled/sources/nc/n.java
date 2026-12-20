package nc;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class n extends s {

    /* renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap f32007c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final String f32008a;

    /* renamed from: b, reason: collision with root package name */
    private byte[] f32009b;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f32010a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f32011b;

        a(byte[] bArr) {
            this.f32010a = xd.a.j(bArr);
            this.f32011b = bArr;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return xd.a.a(this.f32011b, ((a) obj).f32011b);
            }
            return false;
        }

        public int hashCode() {
            return this.f32010a;
        }
    }

    public n(String str) {
        if (str == null) {
            throw new NullPointerException("'identifier' cannot be null");
        }
        if (Q(str)) {
            this.f32008a = str;
            return;
        }
        throw new IllegalArgumentException("string " + str + " not an OID");
    }

    private void D(ByteArrayOutputStream byteArrayOutputStream) {
        a2 a2Var = new a2(this.f32008a);
        int parseInt = Integer.parseInt(a2Var.b()) * 40;
        String b10 = a2Var.b();
        if (b10.length() <= 18) {
            S(byteArrayOutputStream, parseInt + Long.parseLong(b10));
        } else {
            T(byteArrayOutputStream, new BigInteger(b10).add(BigInteger.valueOf(parseInt)));
        }
        while (a2Var.a()) {
            String b11 = a2Var.b();
            if (b11.length() <= 18) {
                S(byteArrayOutputStream, Long.parseLong(b11));
            } else {
                T(byteArrayOutputStream, new BigInteger(b11));
            }
        }
    }

    static n E(byte[] bArr) {
        n nVar = (n) f32007c.get(new a(bArr));
        return nVar == null ? new n(bArr) : nVar;
    }

    private synchronized byte[] H() {
        try {
            if (this.f32009b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                D(byteArrayOutputStream);
                this.f32009b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f32009b;
    }

    public static n J(Object obj) {
        if (obj == null || (obj instanceof n)) {
            return (n) obj;
        }
        if (obj instanceof d) {
            s m10 = ((d) obj).m();
            if (m10 instanceof n) {
                return (n) m10;
            }
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (n) s.y((byte[]) obj);
        } catch (IOException e10) {
            throw new IllegalArgumentException("failed to construct object identifier from byte[]: " + e10.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean L(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (true) {
            int i12 = length - 1;
            if (i12 < i10) {
                return i11 != 0 && (i11 <= 1 || str.charAt(length) != '0');
            }
            char charAt = str.charAt(i12);
            if (charAt == '.') {
                if (i11 == 0 || (i11 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                i11 = 0;
            } else {
                if ('0' > charAt || charAt > '9') {
                    break;
                }
                i11++;
            }
            length = i12;
        }
        return false;
    }

    private static boolean Q(String str) {
        char charAt;
        if (str.length() < 3 || str.charAt(1) != '.' || (charAt = str.charAt(0)) < '0' || charAt > '2') {
            return false;
        }
        return L(str, 2);
    }

    private void S(ByteArrayOutputStream byteArrayOutputStream, long j10) {
        byte[] bArr = new byte[9];
        int i10 = 8;
        bArr[8] = (byte) (((int) j10) & j3.f23712d);
        while (j10 >= 128) {
            j10 >>= 7;
            i10--;
            bArr[i10] = (byte) ((((int) j10) & j3.f23712d) | 128);
        }
        byteArrayOutputStream.write(bArr, i10, 9 - i10);
    }

    private void T(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i10 = bitLength - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            bArr[i11] = (byte) ((bigInteger.intValue() & j3.f23712d) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i10] = (byte) (bArr[i10] & Ascii.DEL);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    public n C(String str) {
        return new n(this, str);
    }

    public String I() {
        return this.f32008a;
    }

    public n K() {
        a aVar = new a(H());
        ConcurrentMap concurrentMap = f32007c;
        n nVar = (n) concurrentMap.get(aVar);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = (n) concurrentMap.putIfAbsent(aVar, this);
        return nVar2 == null ? this : nVar2;
    }

    public boolean R(n nVar) {
        String I = I();
        String I2 = nVar.I();
        return I.length() > I2.length() && I.charAt(I2.length()) == '.' && I.startsWith(I2);
    }

    @Override // nc.s, nc.m
    public int hashCode() {
        return this.f32008a.hashCode();
    }

    public String toString() {
        return I();
    }

    @Override // nc.s
    boolean u(s sVar) {
        if (sVar == this) {
            return true;
        }
        if (sVar instanceof n) {
            return this.f32008a.equals(((n) sVar).f32008a);
        }
        return false;
    }

    @Override // nc.s
    void v(q qVar, boolean z10) {
        qVar.n(z10, 6, H());
    }

    @Override // nc.s
    int w() {
        int length = H().length;
        return b2.a(length) + 1 + length;
    }

    @Override // nc.s
    boolean z() {
        return false;
    }

    n(n nVar, String str) {
        if (!L(str, 0)) {
            throw new IllegalArgumentException("string " + str + " not a valid OID branch");
        }
        this.f32008a = nVar.I() + "." + str;
    }

    n(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        boolean z10 = true;
        BigInteger bigInteger = null;
        long j10 = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            byte b10 = bArr[i10];
            if (j10 <= 72057594037927808L) {
                long j11 = j10 + (b10 & Ascii.DEL);
                if ((b10 & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    if (z10) {
                        if (j11 < 40) {
                            stringBuffer.append(PolyshapeWriter.KEY_POINT);
                        } else if (j11 < 80) {
                            stringBuffer.append(PolyshapeWriter.KEY_LINE);
                            j11 -= 40;
                        } else {
                            stringBuffer.append(PolyshapeWriter.KEY_POLYGON);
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
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j10) : bigInteger).or(BigInteger.valueOf(b10 & Ascii.DEL));
                if ((b10 & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
                    if (z10) {
                        stringBuffer.append(PolyshapeWriter.KEY_POLYGON);
                        or = or.subtract(BigInteger.valueOf(80L));
                        z10 = false;
                    }
                    stringBuffer.append('.');
                    stringBuffer.append(or);
                    bigInteger = null;
                    j10 = 0;
                } else {
                    bigInteger = or.shiftLeft(7);
                }
            }
        }
        this.f32008a = stringBuffer.toString();
        this.f32009b = xd.a.d(bArr);
    }
}
