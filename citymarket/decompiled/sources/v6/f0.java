package v6;

import android.R;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.lang.reflect.Array;
import java.security.InvalidKeyException;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    static final boolean f34717a = g0.b("Twofish_Algorithm");

    /* renamed from: b, reason: collision with root package name */
    private static final byte[][] f34718b = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, UnsignedBytes.MAX_POWER_OF_TWO, 120, -28, -35, -47, 56, Ascii.CR, -58, 53, -104, Ascii.CAN, -9, -20, 108, 67, 117, 55, 38, -6, 19, -108, 72, -14, -48, -117, 48, -124, 84, -33, 35, Ascii.EM, 91, 61, 89, -13, -82, -94, -126, 99, 1, -125, 46, -39, 81, -101, 124, -90, -21, -91, -66, Ascii.SYN, Ascii.FF, -29, 97, -64, -116, 58, -11, 115, 44, 37, Ascii.VT, ByteSourceJsonBootstrapper.UTF8_BOM_2, 78, -119, 107, 83, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, Ascii.FS, Ascii.RS, -41, -5, -61, -114, -75, -23, -49, ByteSourceJsonBootstrapper.UTF8_BOM_3, -70, -22, 119, 57, -81, 51, -55, 98, 113, -127, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, -95, Ascii.GS, -86, -19, 6, 112, -78, -46, 65, 123, -96, 17, 49, -62, 39, -112, 32, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, Ascii.ESC, 95, -109, 10, ByteSourceJsonBootstrapper.UTF8_BOM_1, -111, -123, 73, -18, 45, 79, -113, 59, 71, -121, 109, 70, -42, 62, 105, 100, 42, -50, -53, 47, -4, -105, 5, 122, -84, Ascii.DEL, -43, Ascii.SUB, 75, Ascii.SO, -89, 90, 40, Ascii.DC4, 63, 41, -120, 60, 76, 2, -72, -38, -80, Ascii.ETB, 85, Ascii.US, -118, 125, 87, -57, -115, 116, -73, -60, -97, 114, 126, Ascii.NAK, 34, Ascii.DC2, 88, 7, -103, 52, 110, 80, -34, 104, 101, -68, -37, -8, -56, -88, 43, SignedBytes.MAX_POWER_OF_TWO, -36, -2, 50, -92, -54, Ascii.DLE, 33, -16, -45, 93, Ascii.SI, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, 50, -40, -3, 55, 113, -15, -31, 48, Ascii.SI, -8, Ascii.ESC, -121, -6, 6, 63, 94, -70, -82, 91, -118, 0, -68, -99, 109, -63, -79, Ascii.SO, UnsignedBytes.MAX_POWER_OF_TWO, 93, -46, -43, -96, -124, 7, Ascii.DC4, -75, -112, 44, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, Ascii.DLE, 124, 40, 39, -116, 19, -107, -100, -57, 36, 70, 59, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, 32, -1, -97, 119, -61, -52, 3, 111, 8, ByteSourceJsonBootstrapper.UTF8_BOM_3, SignedBytes.MAX_POWER_OF_TWO, -25, 43, -30, 121, Ascii.FF, -86, -126, 65, 58, -22, -71, -28, -102, -92, -105, 126, -38, 122, Ascii.ETB, 102, -108, -95, Ascii.GS, 61, -16, -34, -77, Ascii.VT, 114, -89, Ascii.FS, ByteSourceJsonBootstrapper.UTF8_BOM_1, -47, 83, 62, -113, 51, 38, 95, -20, 118, 42, 73, -127, -120, -18, 33, -60, Ascii.SUB, -21, -39, -59, 57, -103, -51, -83, 49, -117, 1, Ascii.CAN, 35, -35, Ascii.US, 78, 45, -7, 72, 79, -14, 101, -114, 120, 92, 88, Ascii.EM, -115, -27, -104, 87, 103, Ascii.DEL, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, 104, 68, -32, 77, 67, 105, 41, 46, -84, Ascii.NAK, 89, -88, 10, -98, 110, 71, -33, 52, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, Ascii.DC2, -94, Ascii.CR, 82, ByteSourceJsonBootstrapper.UTF8_BOM_2, 2, 47, -87, -41, 97, Ascii.RS, -76, 80, 4, -10, -62, Ascii.SYN, 37, -122, 86, 85, 9, -66, -111}};

    /* renamed from: c, reason: collision with root package name */
    private static final int[][] f34719c = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 4, 256);

    /* renamed from: d, reason: collision with root package name */
    private static final char[] f34720d = {PolyshapeWriter.KEY_POINT, PolyshapeWriter.KEY_LINE, PolyshapeWriter.KEY_POLYGON, PolyshapeWriter.KEY_MULTIPOINT, PolyshapeWriter.KEY_CIRCLE, PolyshapeWriter.KEY_BOX, '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        System.currentTimeMillis();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        int[] iArr3 = new int[2];
        for (int i10 = 0; i10 < 256; i10++) {
            byte[][] bArr = f34718b;
            int i11 = bArr[0][i10] & UnsignedBytes.MAX_VALUE;
            iArr[0] = i11;
            iArr2[0] = e(i11) & j3.f23711c;
            iArr3[0] = f(i11) & j3.f23711c;
            int i12 = bArr[1][i10] & UnsignedBytes.MAX_VALUE;
            iArr[1] = i12;
            iArr2[1] = e(i12) & j3.f23711c;
            int f10 = f(i12) & j3.f23711c;
            iArr3[1] = f10;
            int[][] iArr4 = f34719c;
            iArr4[0][i10] = (f10 << 24) | iArr[1] | (iArr2[1] << 8) | (f10 << 16);
            int[] iArr5 = iArr4[1];
            int i13 = iArr3[0];
            iArr5[i10] = i13 | (i13 << 8) | (iArr2[0] << 16) | (iArr[0] << 24);
            int[] iArr6 = iArr4[2];
            int i14 = iArr2[1];
            int i15 = iArr3[1];
            iArr6[i10] = i14 | (i15 << 8) | (iArr[1] << 16) | (i15 << 24);
            int[] iArr7 = iArr4[3];
            int i16 = iArr2[0];
            iArr7[i10] = (i16 << 24) | (iArr[0] << 8) | i16 | (iArr3[0] << 16);
        }
        System.currentTimeMillis();
    }

    private static final int a(int i10, int i11, int[] iArr) {
        int i12;
        int i13;
        int j10 = j(i11);
        int k10 = k(i11);
        int l10 = l(i11);
        int m10 = m(i11);
        int i14 = iArr[0];
        int i15 = iArr[1];
        int i16 = iArr[2];
        int i17 = iArr[3];
        int i18 = i10 & 3;
        if (i18 != 0) {
            if (i18 == 1) {
                int[][] iArr2 = f34719c;
                int[] iArr3 = iArr2[0];
                byte[][] bArr = f34718b;
                i12 = (iArr3[(bArr[0][j10] & UnsignedBytes.MAX_VALUE) ^ j(i14)] ^ iArr2[1][(bArr[0][k10] & UnsignedBytes.MAX_VALUE) ^ k(i14)]) ^ iArr2[2][(bArr[1][l10] & UnsignedBytes.MAX_VALUE) ^ l(i14)];
                i13 = iArr2[3][(bArr[1][m10] & UnsignedBytes.MAX_VALUE) ^ m(i14)];
                return i12 ^ i13;
            }
            if (i18 != 2) {
                if (i18 != 3) {
                    return 0;
                }
            }
            int[][] iArr4 = f34719c;
            int[] iArr5 = iArr4[0];
            byte[][] bArr2 = f34718b;
            byte[] bArr3 = bArr2[0];
            i12 = (iArr5[(bArr3[(bArr3[j10] & UnsignedBytes.MAX_VALUE) ^ j(i15)] & UnsignedBytes.MAX_VALUE) ^ j(i14)] ^ iArr4[1][(bArr2[0][(bArr2[1][k10] & UnsignedBytes.MAX_VALUE) ^ k(i15)] & UnsignedBytes.MAX_VALUE) ^ k(i14)]) ^ iArr4[2][(bArr2[1][(bArr2[0][l10] & UnsignedBytes.MAX_VALUE) ^ l(i15)] & UnsignedBytes.MAX_VALUE) ^ l(i14)];
            int[] iArr6 = iArr4[3];
            byte[] bArr4 = bArr2[1];
            i13 = iArr6[(bArr4[(bArr4[m10] & UnsignedBytes.MAX_VALUE) ^ m(i15)] & UnsignedBytes.MAX_VALUE) ^ m(i14)];
            return i12 ^ i13;
        }
        byte[][] bArr5 = f34718b;
        j10 = (bArr5[1][j10] & UnsignedBytes.MAX_VALUE) ^ j(i17);
        k10 = (bArr5[0][k10] & UnsignedBytes.MAX_VALUE) ^ k(i17);
        l10 = (bArr5[0][l10] & UnsignedBytes.MAX_VALUE) ^ l(i17);
        m10 = m(i17) ^ (bArr5[1][m10] & UnsignedBytes.MAX_VALUE);
        byte[][] bArr6 = f34718b;
        j10 = j(i16) ^ (bArr6[1][j10] & UnsignedBytes.MAX_VALUE);
        k10 = k(i16) ^ (bArr6[1][k10] & UnsignedBytes.MAX_VALUE);
        l10 = l(i16) ^ (bArr6[0][l10] & UnsignedBytes.MAX_VALUE);
        m10 = m(i16) ^ (bArr6[0][m10] & UnsignedBytes.MAX_VALUE);
        int[][] iArr42 = f34719c;
        int[] iArr52 = iArr42[0];
        byte[][] bArr22 = f34718b;
        byte[] bArr32 = bArr22[0];
        i12 = (iArr52[(bArr32[(bArr32[j10] & UnsignedBytes.MAX_VALUE) ^ j(i15)] & UnsignedBytes.MAX_VALUE) ^ j(i14)] ^ iArr42[1][(bArr22[0][(bArr22[1][k10] & UnsignedBytes.MAX_VALUE) ^ k(i15)] & UnsignedBytes.MAX_VALUE) ^ k(i14)]) ^ iArr42[2][(bArr22[1][(bArr22[0][l10] & UnsignedBytes.MAX_VALUE) ^ l(i15)] & UnsignedBytes.MAX_VALUE) ^ l(i14)];
        int[] iArr62 = iArr42[3];
        byte[] bArr42 = bArr22[1];
        i13 = iArr62[(bArr42[(bArr42[m10] & UnsignedBytes.MAX_VALUE) ^ m(i15)] & UnsignedBytes.MAX_VALUE) ^ m(i14)];
        return i12 ^ i13;
    }

    private static final int b(int[] iArr, int i10, int i11) {
        return iArr[(i(i10, i11 + 3) * 2) + 513] ^ ((iArr[i(i10, i11) * 2] ^ iArr[(i(i10, i11 + 1) * 2) + 1]) ^ iArr[(i(i10, i11 + 2) * 2) + 512]);
    }

    private static final int c(int i10) {
        return ((i10 & 1) != 0 ? 180 : 0) ^ (i10 >> 1);
    }

    private static final int d(int i10) {
        return ((i10 >> 2) ^ ((i10 & 2) != 0 ? 180 : 0)) ^ ((i10 & 1) != 0 ? 90 : 0);
    }

    private static final int e(int i10) {
        return i10 ^ d(i10);
    }

    private static final int f(int i10) {
        return d(i10) ^ (c(i10) ^ i10);
    }

    private static final int g(int i10, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            i11 = h(i11);
        }
        int i13 = i10 ^ i11;
        for (int i14 = 0; i14 < 4; i14++) {
            i13 = h(i13);
        }
        return i13;
    }

    private static final int h(int i10) {
        int i11 = i10 >>> 24;
        int i12 = i11 & j3.f23711c;
        int i13 = ((i12 << 1) ^ ((i11 & 128) != 0 ? 333 : 0)) & j3.f23711c;
        int i14 = ((i12 >>> 1) ^ ((i11 & 1) != 0 ? 166 : 0)) ^ i13;
        return ((((i10 << 8) ^ (i14 << 24)) ^ (i13 << 16)) ^ (i14 << 8)) ^ i12;
    }

    private static final int i(int i10, int i11) {
        int i12 = i11 % 4;
        if (i12 == 0) {
            return j(i10);
        }
        if (i12 == 1) {
            return k(i10);
        }
        if (i12 == 2) {
            return l(i10);
        }
        if (i12 != 3) {
            return 0;
        }
        return m(i10);
    }

    private static final int j(int i10) {
        return i10 & j3.f23711c;
    }

    private static final int k(int i10) {
        return (i10 >>> 8) & j3.f23711c;
    }

    private static final int l(int i10) {
        return (i10 >>> 16) & j3.f23711c;
    }

    private static final int m(int i10) {
        return (i10 >>> 24) & j3.f23711c;
    }

    public static byte[] n(byte[] bArr, int i10, Object obj) {
        Object[] objArr = (Object[]) obj;
        int[] iArr = (int[]) objArr[0];
        int[] iArr2 = (int[]) objArr[1];
        int i11 = ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24);
        int i12 = ((bArr[i10 + 5] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 4] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 6] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 7] & UnsignedBytes.MAX_VALUE) << 24);
        int i13 = ((bArr[i10 + 9] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 8] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 10] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 11] & UnsignedBytes.MAX_VALUE) << 24);
        int i14 = ((bArr[i10 + 13] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 12] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 14] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 15] & UnsignedBytes.MAX_VALUE) << 24);
        int i15 = i11 ^ iArr2[4];
        int i16 = i12 ^ iArr2[5];
        int i17 = i13 ^ iArr2[6];
        int i18 = i14 ^ iArr2[7];
        int i19 = 39;
        for (int i20 = 0; i20 < 16; i20 += 2) {
            int b10 = b(iArr, i15, 0);
            int b11 = b(iArr, i16, 3);
            int i21 = i18 ^ ((b10 + (b11 * 2)) + iArr2[i19]);
            i18 = (i21 >>> 1) | (i21 << 31);
            i17 = ((i17 << 1) | (i17 >>> 31)) ^ ((b10 + b11) + iArr2[i19 - 1]);
            int b12 = b(iArr, i17, 0);
            int b13 = b(iArr, i18, 3);
            int i22 = i19 - 3;
            int i23 = i16 ^ ((b12 + (b13 * 2)) + iArr2[i19 - 2]);
            i16 = (i23 >>> 1) | (i23 << 31);
            i19 -= 4;
            i15 = ((i15 << 1) | (i15 >>> 31)) ^ ((b12 + b13) + iArr2[i22]);
        }
        int i24 = iArr2[0] ^ i17;
        int i25 = iArr2[1] ^ i18;
        int i26 = i15 ^ iArr2[2];
        int i27 = iArr2[3] ^ i16;
        return new byte[]{(byte) i24, (byte) (i24 >>> 8), (byte) (i24 >>> 16), (byte) (i24 >>> 24), (byte) i25, (byte) (i25 >>> 8), (byte) (i25 >>> 16), (byte) (i25 >>> 24), (byte) i26, (byte) (i26 >>> 8), (byte) (i26 >>> 16), (byte) (i26 >>> 24), (byte) i27, (byte) (i27 >>> 8), (byte) (i27 >>> 16), (byte) (i27 >>> 24)};
    }

    public static byte[] o(byte[] bArr, int i10, Object obj) {
        Object[] objArr = (Object[]) obj;
        int[] iArr = (int[]) objArr[0];
        int[] iArr2 = (int[]) objArr[1];
        int i11 = ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) << 24);
        int i12 = ((bArr[i10 + 5] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 4] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 6] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 7] & UnsignedBytes.MAX_VALUE) << 24);
        int i13 = ((bArr[i10 + 9] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 8] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 10] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 11] & UnsignedBytes.MAX_VALUE) << 24);
        int i14 = ((bArr[i10 + 13] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i10 + 12] & UnsignedBytes.MAX_VALUE) | ((bArr[i10 + 14] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 15] & UnsignedBytes.MAX_VALUE) << 24);
        int i15 = i11 ^ iArr2[0];
        int i16 = i12 ^ iArr2[1];
        int i17 = i13 ^ iArr2[2];
        int i18 = i14 ^ iArr2[3];
        int i19 = 8;
        for (int i20 = 0; i20 < 16; i20 += 2) {
            int b10 = b(iArr, i15, 0);
            int b11 = b(iArr, i16, 3);
            int i21 = i17 ^ ((b10 + b11) + iArr2[i19]);
            i17 = (i21 >>> 1) | (i21 << 31);
            i18 = ((i18 << 1) | (i18 >>> 31)) ^ ((b10 + (b11 * 2)) + iArr2[i19 + 1]);
            int b12 = b(iArr, i17, 0);
            int b13 = b(iArr, i18, 3);
            int i22 = i19 + 3;
            int i23 = i15 ^ ((b12 + b13) + iArr2[i19 + 2]);
            i15 = (i23 >>> 1) | (i23 << 31);
            i19 += 4;
            i16 = ((i16 << 1) | (i16 >>> 31)) ^ ((b12 + (b13 * 2)) + iArr2[i22]);
        }
        int i24 = iArr2[4] ^ i17;
        int i25 = i18 ^ iArr2[5];
        int i26 = i15 ^ iArr2[6];
        int i27 = iArr2[7] ^ i16;
        return new byte[]{(byte) i24, (byte) (i24 >>> 8), (byte) (i24 >>> 16), (byte) (i24 >>> 24), (byte) i25, (byte) (i25 >>> 8), (byte) (i25 >>> 16), (byte) (i25 >>> 24), (byte) i26, (byte) (i26 >>> 8), (byte) (i26 >>> 16), (byte) (i26 >>> 24), (byte) i27, (byte) (i27 >>> 8), (byte) (i27 >>> 16), (byte) (i27 >>> 24)};
    }

    public static synchronized Object p(byte[] bArr) {
        Object[] objArr;
        int j10;
        int k10;
        int l10;
        int m10;
        int i10;
        int i11;
        int i12;
        int i13;
        synchronized (f0.class) {
            try {
                if (bArr == null) {
                    throw new InvalidKeyException("Empty key");
                }
                int length = bArr.length;
                if (length != 8 && length != 16 && length != 24 && length != 32) {
                    throw new InvalidKeyException("Incorrect key length");
                }
                int i14 = length / 8;
                int[] iArr = new int[4];
                int[] iArr2 = new int[4];
                int[] iArr3 = new int[4];
                int i15 = i14 - 1;
                int i16 = 0;
                int i17 = 0;
                for (int i18 = 4; i16 < i18 && i17 < length; i18 = 4) {
                    iArr[i16] = (bArr[i17] & UnsignedBytes.MAX_VALUE) | ((bArr[i17 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i17 + 2] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i17 + 3] & UnsignedBytes.MAX_VALUE) << 24);
                    int i19 = i17 + 7;
                    int i20 = ((bArr[i17 + 5] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[i17 + 4] & UnsignedBytes.MAX_VALUE) | ((bArr[i17 + 6] & UnsignedBytes.MAX_VALUE) << 16);
                    i17 += 8;
                    int i21 = i20 | ((bArr[i19] & UnsignedBytes.MAX_VALUE) << 24);
                    iArr2[i16] = i21;
                    iArr3[i15] = g(iArr[i16], i21);
                    i16++;
                    i15--;
                }
                int[] iArr4 = new int[40];
                int i22 = 0;
                int i23 = 0;
                while (i22 < 20) {
                    int a10 = a(i14, i23, iArr);
                    int a11 = a(i14, R.attr.cacheColorHint + i23, iArr2);
                    int i24 = (a11 >>> 24) | (a11 << 8);
                    int i25 = a10 + i24;
                    int i26 = i22 * 2;
                    iArr4[i26] = i25;
                    int i27 = i25 + i24;
                    iArr4[i26 + 1] = (i27 >>> 23) | (i27 << 9);
                    i22++;
                    i23 += 33686018;
                }
                int i28 = iArr3[0];
                int i29 = iArr3[1];
                int i30 = iArr3[2];
                int i31 = 3;
                int i32 = iArr3[3];
                int[] iArr5 = new int[1024];
                int i33 = 0;
                while (i33 < 256) {
                    int i34 = i14 & 3;
                    if (i34 != 0) {
                        if (i34 == 1) {
                            int i35 = i33 * 2;
                            int[][] iArr6 = f34719c;
                            int[] iArr7 = iArr6[0];
                            byte[][] bArr2 = f34718b;
                            iArr5[i35] = iArr7[(bArr2[0][i33] & UnsignedBytes.MAX_VALUE) ^ j(i28)];
                            iArr5[i35 + 1] = iArr6[1][(bArr2[0][i33] & UnsignedBytes.MAX_VALUE) ^ k(i28)];
                            iArr5[i35 + 512] = iArr6[2][(bArr2[1][i33] & UnsignedBytes.MAX_VALUE) ^ l(i28)];
                            iArr5[i35 + 513] = iArr6[3][(bArr2[1][i33] & UnsignedBytes.MAX_VALUE) ^ m(i28)];
                        } else if (i34 == 2) {
                            i13 = i33;
                            i12 = i13;
                            i11 = i12;
                            i10 = i11;
                            int i36 = i33 * 2;
                            int[][] iArr8 = f34719c;
                            int[] iArr9 = iArr8[0];
                            byte[][] bArr3 = f34718b;
                            byte[] bArr4 = bArr3[0];
                            iArr5[i36] = iArr9[(bArr4[(bArr4[i12] & UnsignedBytes.MAX_VALUE) ^ j(i29)] & UnsignedBytes.MAX_VALUE) ^ j(i28)];
                            iArr5[i36 + 1] = iArr8[1][(bArr3[0][(bArr3[1][i10] & UnsignedBytes.MAX_VALUE) ^ k(i29)] & UnsignedBytes.MAX_VALUE) ^ k(i28)];
                            iArr5[i36 + 512] = iArr8[2][(bArr3[1][(bArr3[0][i11] & UnsignedBytes.MAX_VALUE) ^ l(i29)] & UnsignedBytes.MAX_VALUE) ^ l(i28)];
                            int[] iArr10 = iArr8[3];
                            byte[] bArr5 = bArr3[1];
                            iArr5[i36 + 513] = iArr10[(bArr5[(bArr5[i13] & UnsignedBytes.MAX_VALUE) ^ m(i29)] & UnsignedBytes.MAX_VALUE) ^ m(i28)];
                            i33++;
                            i31 = 3;
                        } else if (i34 == i31) {
                            m10 = i33;
                            j10 = m10;
                            l10 = j10;
                            k10 = l10;
                        }
                        i33++;
                        i31 = 3;
                    } else {
                        byte[][] bArr6 = f34718b;
                        j10 = (bArr6[1][i33] & UnsignedBytes.MAX_VALUE) ^ j(i32);
                        k10 = (bArr6[0][i33] & UnsignedBytes.MAX_VALUE) ^ k(i32);
                        l10 = (bArr6[0][i33] & UnsignedBytes.MAX_VALUE) ^ l(i32);
                        m10 = (bArr6[1][i33] & UnsignedBytes.MAX_VALUE) ^ m(i32);
                    }
                    byte[][] bArr7 = f34718b;
                    i12 = (bArr7[1][j10] & UnsignedBytes.MAX_VALUE) ^ j(i30);
                    i10 = (bArr7[1][k10] & UnsignedBytes.MAX_VALUE) ^ k(i30);
                    i11 = (bArr7[0][l10] & UnsignedBytes.MAX_VALUE) ^ l(i30);
                    i13 = (bArr7[0][m10] & UnsignedBytes.MAX_VALUE) ^ m(i30);
                    int i362 = i33 * 2;
                    int[][] iArr82 = f34719c;
                    int[] iArr92 = iArr82[0];
                    byte[][] bArr32 = f34718b;
                    byte[] bArr42 = bArr32[0];
                    iArr5[i362] = iArr92[(bArr42[(bArr42[i12] & UnsignedBytes.MAX_VALUE) ^ j(i29)] & UnsignedBytes.MAX_VALUE) ^ j(i28)];
                    iArr5[i362 + 1] = iArr82[1][(bArr32[0][(bArr32[1][i10] & UnsignedBytes.MAX_VALUE) ^ k(i29)] & UnsignedBytes.MAX_VALUE) ^ k(i28)];
                    iArr5[i362 + 512] = iArr82[2][(bArr32[1][(bArr32[0][i11] & UnsignedBytes.MAX_VALUE) ^ l(i29)] & UnsignedBytes.MAX_VALUE) ^ l(i28)];
                    int[] iArr102 = iArr82[3];
                    byte[] bArr52 = bArr32[1];
                    iArr5[i362 + 513] = iArr102[(bArr52[(bArr52[i13] & UnsignedBytes.MAX_VALUE) ^ m(i29)] & UnsignedBytes.MAX_VALUE) ^ m(i28)];
                    i33++;
                    i31 = 3;
                }
                objArr = new Object[]{iArr5, iArr4};
            } catch (Throwable th) {
                throw th;
            }
        }
        return objArr;
    }
}
