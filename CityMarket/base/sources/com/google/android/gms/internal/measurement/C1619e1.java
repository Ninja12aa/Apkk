package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1619e1 {
    public static int a(byte[] bArr, int i10, C1602d1 c1602d1) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return b(b10, i11, c1602d1, bArr);
        }
        c1602d1.f17950a = b10;
        return i11;
    }

    public static int b(int i10, int i11, C1602d1 c1602d1, byte[] bArr) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            c1602d1.f17950a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c1602d1.f17950a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c1602d1.f17950a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c1602d1.f17950a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c1602d1.f17950a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int c(int i10, int i11, C1602d1 c1602d1, byte[] bArr) throws C1603d2 {
        int iA = a(bArr, i10, c1602d1);
        int i12 = c1602d1.f17950a;
        if (i12 < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i12 <= i11 - iA) {
            return iA;
        }
        throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int d(byte[] bArr, int i10, C1602d1 c1602d1) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c1602d1.f17951b = j10;
            return i11;
        }
        int i12 = i10 + 2;
        byte b10 = bArr[i11];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i13 = 7;
        while (b10 < 0) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            i13 += 7;
            j11 |= ((long) (b11 & 127)) << i13;
            b10 = b11;
            i12 = i14;
        }
        c1602d1.f17951b = j11;
        return i12;
    }

    public static int e(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static long f(int i10, byte[] bArr) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }

    public static int g(byte[] bArr, int i10, C1602d1 c1602d1) throws C1603d2 {
        int iC = c(i10, bArr.length, c1602d1, bArr);
        int i11 = c1602d1.f17950a;
        if (i11 == 0) {
            c1602d1.f17952c = "";
            return iC;
        }
        c1602d1.f17952c = V2.d(iC, i11, bArr);
        return iC + i11;
    }

    public static int h(byte[] bArr, int i10, C1602d1 c1602d1) throws C1603d2 {
        int iC = c(i10, bArr.length, c1602d1, bArr);
        int i11 = c1602d1.f17950a;
        if (i11 == 0) {
            c1602d1.f17952c = AbstractC1754m1.f18152b;
            return iC;
        }
        c1602d1.f17952c = AbstractC1754m1.i(iC, i11, bArr);
        return iC + i11;
    }

    public static int i(C2 c10, byte[] bArr, int i10, int i11, int i12, C1602d1 c1602d1) throws C1603d2 {
        O1 o1Zza = c10.zza();
        int iK = k(o1Zza, c10, bArr, i10, i11, i12, c1602d1);
        c10.a(o1Zza);
        c1602d1.f17952c = o1Zza;
        return iK;
    }

    public static int j(Object obj, C2 c10, byte[] bArr, int i10, int i11, C1602d1 c1602d1) throws C1603d2 {
        int iC = c(i10, i11, c1602d1, bArr);
        int i12 = c1602d1.f17950a;
        int i13 = c1602d1.f17954e + 1;
        c1602d1.f17954e = i13;
        q(i13);
        int i14 = i12 + iC;
        c10.d(obj, bArr, iC, i14, c1602d1);
        c1602d1.f17954e--;
        c1602d1.f17952c = obj;
        return i14;
    }

    public static int k(Object obj, C2 c10, byte[] bArr, int i10, int i11, int i12, C1602d1 c1602d1) throws C1603d2 {
        C1873t2 c1873t2 = (C1873t2) c10;
        int i13 = c1602d1.f17954e + 1;
        c1602d1.f17954e = i13;
        q(i13);
        int iX = c1873t2.x(obj, bArr, i10, i11, i12, c1602d1);
        c1602d1.f17954e--;
        c1602d1.f17952c = obj;
        return iX;
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, Y1 y10, C1602d1 c1602d1) {
        P1 p10 = (P1) y10;
        int iA = a(bArr, i11, c1602d1);
        p10.e(c1602d1.f17950a);
        while (iA < i12) {
            int iA2 = a(bArr, iA, c1602d1);
            if (i10 != c1602d1.f17950a) {
                break;
            }
            iA = a(bArr, iA2, c1602d1);
            p10.e(c1602d1.f17950a);
        }
        return iA;
    }

    public static int m(byte[] bArr, int i10, Y1 y10, C1602d1 c1602d1) throws C1603d2 {
        P1 p10 = (P1) y10;
        int iC = c(i10, bArr.length, c1602d1, bArr);
        int i11 = c1602d1.f17950a + iC;
        while (iC < i11) {
            iC = a(bArr, iC, c1602d1);
            p10.e(c1602d1.f17950a);
        }
        if (iC == i11) {
            return iC;
        }
        throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int n(C2 c10, int i10, byte[] bArr, int i11, int i12, Y1 y10, C1602d1 c1602d1) throws C1603d2 {
        O1 o1Zza = c10.zza();
        int iJ = j(o1Zza, c10, bArr, i11, i12, c1602d1);
        c10.a(o1Zza);
        c1602d1.f17952c = o1Zza;
        y10.add(o1Zza);
        while (iJ < i12) {
            int iA = a(bArr, iJ, c1602d1);
            if (i10 != c1602d1.f17950a) {
                break;
            }
            O1 o1Zza2 = c10.zza();
            int iJ2 = j(o1Zza2, c10, bArr, iA, i12, c1602d1);
            c10.a(o1Zza2);
            c1602d1.f17952c = o1Zza2;
            y10.add(o1Zza2);
            iJ = iJ2;
        }
        return iJ;
    }

    public static int o(int i10, byte[] bArr, int i11, int i12, M2 m10, C1602d1 c1602d1) throws C1603d2 {
        if ((i10 >>> 3) == 0) {
            throw new C1603d2("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iD = d(bArr, i11, c1602d1);
            m10.f(i10, Long.valueOf(c1602d1.f17951b));
            return iD;
        }
        if (i13 == 1) {
            m10.f(i10, Long.valueOf(f(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iC = c(i11, bArr.length, c1602d1, bArr);
            int i14 = c1602d1.f17950a;
            if (i14 == 0) {
                m10.f(i10, AbstractC1754m1.f18152b);
            } else {
                m10.f(i10, AbstractC1754m1.i(iC, i14, bArr));
            }
            return iC + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C1603d2("Protocol message contained an invalid tag (zero).");
            }
            m10.f(i10, Integer.valueOf(e(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        M2 m2A = M2.a();
        int i16 = c1602d1.f17954e + 1;
        c1602d1.f17954e = i16;
        q(i16);
        int i17 = 0;
        while (i11 < i12) {
            int iA = a(bArr, i11, c1602d1);
            i17 = c1602d1.f17950a;
            if (i17 == i15) {
                i11 = iA;
                break;
            }
            i11 = o(i17, bArr, iA, i12, m2A, c1602d1);
        }
        c1602d1.f17954e--;
        if (i11 > i12 || i17 != i15) {
            throw new C1603d2("Failed to parse the message.");
        }
        m10.f(i10, m2A);
        return i11;
    }

    public static int p(int i10, byte[] bArr, int i11, int i12, C1602d1 c1602d1) throws C1603d2 {
        if ((i10 >>> 3) == 0) {
            throw new C1603d2("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return d(bArr, i11, c1602d1);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return c(i11, bArr.length, c1602d1, bArr) + c1602d1.f17950a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C1603d2("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = c1602d1.f17954e + 1;
        c1602d1.f17954e = i15;
        q(i15);
        int i16 = 0;
        while (i11 < i12) {
            i11 = a(bArr, i11, c1602d1);
            i16 = c1602d1.f17950a;
            if (i16 == i14) {
                break;
            }
            i11 = p(i16, bArr, i11, i12, c1602d1);
        }
        c1602d1.f17954e--;
        if (i11 > i12 || i16 != i14) {
            throw new C1603d2("Failed to parse the message.");
        }
        return i11;
    }

    public static void q(int i10) throws C1603d2 {
        if (i10 >= 100) {
            throw new C1603d2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
