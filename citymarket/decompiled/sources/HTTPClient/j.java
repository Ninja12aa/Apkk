package HTTPClient;

import com.medallia.digital.mobilesdk.j3;
import java.io.EOFException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.BitSet;

/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private static BitSet f108a = new BitSet(256);

    /* renamed from: b, reason: collision with root package name */
    private static BitSet f109b;

    /* renamed from: c, reason: collision with root package name */
    private static byte[] f110c;

    /* renamed from: d, reason: collision with root package name */
    private static byte[] f111d;

    /* renamed from: e, reason: collision with root package name */
    private static char[] f112e;

    /* renamed from: f, reason: collision with root package name */
    private static byte[] f113f;

    /* renamed from: g, reason: collision with root package name */
    private static h0[] f114g;

    static {
        for (int i10 = 48; i10 <= 57; i10++) {
            f108a.set(i10);
        }
        for (int i11 = 65; i11 <= 90; i11++) {
            f108a.set(i11);
        }
        for (int i12 = 97; i12 <= 122; i12++) {
            f108a.set(i12);
        }
        f108a.set(43);
        f108a.set(95);
        f108a.set(45);
        f108a.set(46);
        BitSet bitSet = new BitSet(256);
        f109b = bitSet;
        bitSet.set(33);
        f109b.set(34);
        f109b.set(35);
        f109b.set(36);
        f109b.set(64);
        f109b.set(91);
        f109b.set(92);
        f109b.set(93);
        f109b.set(94);
        f109b.set(96);
        f109b.set(123);
        f109b.set(124);
        f109b.set(125);
        f109b.set(126);
        f110c = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f111d = new byte[128];
        int i13 = 0;
        while (true) {
            byte[] bArr = f110c;
            if (i13 >= bArr.length) {
                break;
            }
            f111d[bArr[i13]] = (byte) i13;
            i13++;
        }
        f112e = new char[64];
        int i14 = 0;
        while (true) {
            char[] cArr = f112e;
            if (i14 >= cArr.length) {
                break;
            }
            cArr[i14] = (char) (i14 + 32);
            i14++;
        }
        f113f = new byte[128];
        int i15 = 0;
        while (true) {
            char[] cArr2 = f112e;
            if (i15 >= cArr2.length) {
                f114g = new h0[0];
                return;
            } else {
                f113f[cArr2[i15]] = (byte) i15;
                i15++;
            }
        }
    }

    public static final String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    public static final byte[] b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        while (bArr[length - 1] == 61) {
            length--;
        }
        int length2 = length - (bArr.length / 4);
        byte[] bArr2 = new byte[length2];
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr[i11] = f111d[bArr[i11]];
        }
        int i12 = 0;
        while (i10 < length2 - 2) {
            int i13 = i12 + 1;
            bArr2[i10] = (byte) (((bArr[i12] << 2) & j3.f23711c) | ((bArr[i13] >>> 4) & 3));
            int i14 = i12 + 2;
            bArr2[i10 + 1] = (byte) (((bArr[i13] << 4) & j3.f23711c) | ((bArr[i14] >>> 2) & 15));
            bArr2[i10 + 2] = (byte) (((bArr[i14] << 6) & j3.f23711c) | (bArr[i12 + 3] & 63));
            i12 += 4;
            i10 += 3;
        }
        if (i10 < length2) {
            bArr2[i10] = (byte) (((bArr[i12] << 2) & j3.f23711c) | ((bArr[i12 + 1] >>> 4) & 3));
        }
        int i15 = i10 + 1;
        if (i15 < length2) {
            bArr2[i15] = (byte) (((bArr[i12 + 2] >>> 2) & 15) | ((bArr[i12 + 1] << 4) & j3.f23711c));
        }
        return bArr2;
    }

    public static final String c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new String(d(str.getBytes("8859_1")), "8859_1");
        } catch (UnsupportedEncodingException e10) {
            throw new Error(e10.toString());
        }
    }

    public static final byte[] d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = ((bArr.length + 2) / 3) * 4;
        byte[] bArr2 = new byte[length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length - 2) {
            byte[] bArr3 = f110c;
            bArr2[i11] = bArr3[(bArr[i10] >>> 2) & 63];
            int i12 = i10 + 1;
            bArr2[i11 + 1] = bArr3[((bArr[i12] >>> 4) & 15) | ((bArr[i10] << 4) & 63)];
            int i13 = i11 + 3;
            int i14 = i10 + 2;
            bArr2[i11 + 2] = bArr3[((bArr[i12] << 2) & 63) | ((bArr[i14] >>> 6) & 3)];
            i11 += 4;
            bArr2[i13] = bArr3[bArr[i14] & 63];
            i10 += 3;
        }
        if (i10 < bArr.length) {
            int i15 = i11 + 1;
            byte[] bArr4 = f110c;
            bArr2[i11] = bArr4[(bArr[i10] >>> 2) & 63];
            if (i10 < bArr.length - 1) {
                int i16 = i11 + 2;
                int i17 = i10 + 1;
                bArr2[i15] = bArr4[((bArr[i10] << 4) & 63) | ((bArr[i17] >>> 4) & 15)];
                i11 += 3;
                bArr2[i16] = bArr4[(bArr[i17] << 2) & 63];
            } else {
                i11 += 2;
                bArr2[i15] = bArr4[(bArr[i10] << 4) & 63];
            }
        }
        while (i11 < length) {
            bArr2[i11] = 61;
            i11++;
        }
        return bArr2;
    }

    static final long e(InputStream inputStream) {
        int read;
        int read2;
        byte[] bArr = new byte[16];
        while (true) {
            read = inputStream.read();
            if (read <= 0 || (read != 32 && read != 9)) {
                break;
            }
        }
        if (read < 0) {
            throw new EOFException("Premature EOF while reading chunk length");
        }
        bArr[0] = (byte) read;
        int i10 = 1;
        while (true) {
            read2 = inputStream.read();
            if (read2 <= 0 || read2 == 13 || read2 == 10 || read2 == 32 || read2 == 9 || read2 == 59 || i10 >= 16) {
                break;
            }
            bArr[i10] = (byte) read2;
            i10++;
        }
        do {
            if (read2 != 32 && read2 != 9) {
                break;
            }
            read2 = inputStream.read();
        } while (read2 > 0);
        if (read2 == 59) {
            do {
                read2 = inputStream.read();
                if (read2 <= 0 || read2 == 13) {
                    break;
                }
            } while (read2 != 10);
        }
        if (read2 < 0) {
            throw new EOFException("Premature EOF while reading chunk length");
        }
        if (read2 != 10 && (read2 != 13 || inputStream.read() != 10)) {
            throw new i0("Didn't find valid chunk length: " + new String(bArr, 0, i10, "8859_1"));
        }
        try {
            return Long.parseLong(new String(bArr, 0, i10, "8859_1").trim(), 16);
        } catch (NumberFormatException unused) {
            throw new i0("Didn't find valid chunk length: " + new String(bArr, 0, i10, "8859_1"));
        }
    }

    public static final String f(h0[] h0VarArr) {
        if (h0VarArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < h0VarArr.length; i10++) {
            if (h0VarArr[i10] != null) {
                stringBuffer.append(a(h0VarArr[i10].a()) + "=" + a(h0VarArr[i10].b()) + "&");
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.setLength(stringBuffer.length() - 1);
        }
        return stringBuffer.toString();
    }
}
