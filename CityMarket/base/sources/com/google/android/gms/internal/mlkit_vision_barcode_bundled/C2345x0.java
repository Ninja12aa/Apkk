package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2345x0 {
    public static int a(byte[] bArr, int i10, C2340w0 c2340w0) {
        int iJ = j(bArr, i10, c2340w0);
        int i11 = c2340w0.f19345a;
        if (i11 < 0) {
            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 > bArr.length - iJ) {
            throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i11 == 0) {
            c2340w0.f19347c = H0.f19146b;
            return iJ;
        }
        c2340w0.f19347c = H0.y(iJ, i11, bArr);
        return iJ + i11;
    }

    public static int b(int i10, byte[] bArr, int i11, int i12, AbstractC2257f1 abstractC2257f1, C2267h1 c2267h1, C2340w0 c2340w0) {
        int iM;
        Z0 z10 = abstractC2257f1.zzb;
        C2262g1 c2262g1 = c2267h1.f19249b;
        zzhf zzhfVar = c2262g1.f19245b;
        Object objValueOf = null;
        if (zzhfVar == zzhf.zzn) {
            j(bArr, i11, c2340w0);
            throw null;
        }
        int iOrdinal = zzhfVar.ordinal();
        N1 n10 = c2267h1.f19248a;
        switch (iOrdinal) {
            case 0:
                iM = i11 + 8;
                objValueOf = Double.valueOf(Double.longBitsToDouble(q(i11, bArr)));
                break;
            case 1:
                iM = i11 + 4;
                objValueOf = Float.valueOf(Float.intBitsToFloat(c(i11, bArr)));
                break;
            case 2:
            case 3:
                iM = m(bArr, i11, c2340w0);
                objValueOf = Long.valueOf(c2340w0.f19346b);
                break;
            case 4:
            case 12:
                iM = j(bArr, i11, c2340w0);
                objValueOf = Integer.valueOf(c2340w0.f19345a);
                break;
            case 5:
            case 15:
                iM = i11 + 8;
                objValueOf = Long.valueOf(q(i11, bArr));
                break;
            case 6:
            case 14:
                iM = i11 + 4;
                objValueOf = Integer.valueOf(c(i11, bArr));
                break;
            case 7:
                iM = m(bArr, i11, c2340w0);
                objValueOf = Boolean.valueOf(c2340w0.f19346b != 0);
                break;
            case 8:
                iM = h(bArr, i11, c2340w0);
                objValueOf = c2340w0.f19347c;
                break;
            case 9:
                int i13 = ((i10 >>> 3) << 3) | 4;
                InterfaceC2263g2 interfaceC2263g2A = V1.f19195c.a(n10.getClass());
                Object objZze = z10.f19216a.get(c2262g1);
                if (objZze instanceof C2341w1) {
                    throw null;
                }
                if (objZze == null) {
                    objZze = interfaceC2263g2A.zze();
                    z10.e(c2262g1, objZze);
                }
                return n(objZze, interfaceC2263g2A, bArr, i11, i12, i13, c2340w0);
            case 10:
                InterfaceC2263g2 interfaceC2263g2A2 = V1.f19195c.a(n10.getClass());
                Object objZze2 = z10.f19216a.get(c2262g1);
                if (objZze2 instanceof C2341w1) {
                    throw null;
                }
                if (objZze2 == null) {
                    objZze2 = interfaceC2263g2A2.zze();
                    z10.e(c2262g1, objZze2);
                }
                return o(objZze2, interfaceC2263g2A2, bArr, i11, i12, c2340w0);
            case 11:
                iM = a(bArr, i11, c2340w0);
                objValueOf = c2340w0.f19347c;
                break;
            case 13:
                throw new IllegalStateException("Shouldn't reach here.");
            case 16:
                iM = j(bArr, i11, c2340w0);
                objValueOf = Integer.valueOf(L0.a(c2340w0.f19345a));
                break;
            case 17:
                iM = m(bArr, i11, c2340w0);
                objValueOf = Long.valueOf(L0.b(c2340w0.f19346b));
                break;
            default:
                iM = i11;
                break;
        }
        z10.e(c2262g1, objValueOf);
        return iM;
    }

    public static int c(int i10, byte[] bArr) {
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public static int d(InterfaceC2263g2 interfaceC2263g2, byte[] bArr, int i10, int i11, int i12, C2340w0 c2340w0) {
        Object objZze = interfaceC2263g2.zze();
        int iN = n(objZze, interfaceC2263g2, bArr, i10, i11, i12, c2340w0);
        interfaceC2263g2.b(objZze);
        c2340w0.f19347c = objZze;
        return iN;
    }

    public static int e(InterfaceC2263g2 interfaceC2263g2, byte[] bArr, int i10, int i11, C2340w0 c2340w0) {
        Object objZze = interfaceC2263g2.zze();
        int iO = o(objZze, interfaceC2263g2, bArr, i10, i11, c2340w0);
        interfaceC2263g2.b(objZze);
        c2340w0.f19347c = objZze;
        return iO;
    }

    public static int f(InterfaceC2263g2 interfaceC2263g2, int i10, byte[] bArr, int i11, int i12, InterfaceC2307p1 interfaceC2307p1, C2340w0 c2340w0) {
        int iE = e(interfaceC2263g2, bArr, i11, i12, c2340w0);
        interfaceC2307p1.add(c2340w0.f19347c);
        while (iE < i12) {
            int iJ = j(bArr, iE, c2340w0);
            if (i10 != c2340w0.f19345a) {
                break;
            }
            iE = e(interfaceC2263g2, bArr, iJ, i12, c2340w0);
            interfaceC2307p1.add(c2340w0.f19347c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i10, InterfaceC2307p1 interfaceC2307p1, C2340w0 c2340w0) {
        C2277j1 c2277j1 = (C2277j1) interfaceC2307p1;
        int iJ = j(bArr, i10, c2340w0);
        int i11 = c2340w0.f19345a + iJ;
        while (iJ < i11) {
            iJ = j(bArr, iJ, c2340w0);
            c2277j1.d(c2340w0.f19345a);
        }
        if (iJ == i11) {
            return iJ;
        }
        throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int h(byte[] bArr, int i10, C2340w0 c2340w0) {
        int iJ = j(bArr, i10, c2340w0);
        int i11 = c2340w0.f19345a;
        if (i11 < 0) {
            throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i11 == 0) {
            c2340w0.f19347c = "";
            return iJ;
        }
        c2340w0.f19347c = new String(bArr, iJ, i11, C2312q1.f19299a);
        return iJ + i11;
    }

    public static int i(int i10, byte[] bArr, int i11, int i12, C2327t2 c2327t2, C2340w0 c2340w0) {
        if ((i10 >>> 3) == 0) {
            throw new C2321s1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iM = m(bArr, i11, c2340w0);
            c2327t2.d(i10, Long.valueOf(c2340w0.f19346b));
            return iM;
        }
        if (i13 == 1) {
            c2327t2.d(i10, Long.valueOf(q(i11, bArr)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int iJ = j(bArr, i11, c2340w0);
            int i14 = c2340w0.f19345a;
            if (i14 < 0) {
                throw new C2321s1("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i14 > bArr.length - iJ) {
                throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i14 == 0) {
                c2327t2.d(i10, H0.f19146b);
            } else {
                c2327t2.d(i10, H0.y(iJ, i14, bArr));
            }
            return iJ + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw new C2321s1("Protocol message contained an invalid tag (zero).");
            }
            c2327t2.d(i10, Integer.valueOf(c(i11, bArr)));
            return i11 + 4;
        }
        int i15 = (i10 & (-8)) | 4;
        C2327t2 c2327t2C = C2327t2.c();
        int i16 = c2340w0.f19349e + 1;
        c2340w0.f19349e = i16;
        if (i16 >= 100) {
            throw new C2321s1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i17 = 0;
        while (i11 < i12) {
            int iJ2 = j(bArr, i11, c2340w0);
            i17 = c2340w0.f19345a;
            if (i17 == i15) {
                i11 = iJ2;
                break;
            }
            i11 = i(i17, bArr, iJ2, i12, c2327t2C, c2340w0);
        }
        c2340w0.f19349e--;
        if (i11 > i12 || i17 != i15) {
            throw new C2321s1("Failed to parse the message.");
        }
        c2327t2.d(i10, c2327t2C);
        return i11;
    }

    public static int j(byte[] bArr, int i10, C2340w0 c2340w0) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return k(b10, bArr, i11, c2340w0);
        }
        c2340w0.f19345a = b10;
        return i11;
    }

    public static int k(int i10, byte[] bArr, int i11, C2340w0 c2340w0) {
        byte b10 = bArr[i11];
        int i12 = i11 + 1;
        int i13 = i10 & 127;
        if (b10 >= 0) {
            c2340w0.f19345a = i13 | (b10 << 7);
            return i12;
        }
        int i14 = i13 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            c2340w0.f19345a = i14 | (b11 << 14);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            c2340w0.f19345a = i16 | (b12 << 21);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            c2340w0.f19345a = i18 | (b13 << 28);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                c2340w0.f19345a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    public static int l(int i10, byte[] bArr, int i11, int i12, InterfaceC2307p1 interfaceC2307p1, C2340w0 c2340w0) {
        C2277j1 c2277j1 = (C2277j1) interfaceC2307p1;
        int iJ = j(bArr, i11, c2340w0);
        c2277j1.d(c2340w0.f19345a);
        while (iJ < i12) {
            int iJ2 = j(bArr, iJ, c2340w0);
            if (i10 != c2340w0.f19345a) {
                break;
            }
            iJ = j(bArr, iJ2, c2340w0);
            c2277j1.d(c2340w0.f19345a);
        }
        return iJ;
    }

    public static int m(byte[] bArr, int i10, C2340w0 c2340w0) {
        long j10 = bArr[i10];
        int i11 = i10 + 1;
        if (j10 >= 0) {
            c2340w0.f19346b = j10;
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
        c2340w0.f19346b = j11;
        return i12;
    }

    public static int n(Object obj, InterfaceC2263g2 interfaceC2263g2, byte[] bArr, int i10, int i11, int i12, C2340w0 c2340w0) {
        Q1 q10 = (Q1) interfaceC2263g2;
        int i13 = c2340w0.f19349e + 1;
        c2340w0.f19349e = i13;
        if (i13 >= 100) {
            throw new C2321s1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iS = q10.s(obj, bArr, i10, i11, i12, c2340w0);
        c2340w0.f19349e--;
        c2340w0.f19347c = obj;
        return iS;
    }

    public static int o(Object obj, InterfaceC2263g2 interfaceC2263g2, byte[] bArr, int i10, int i11, C2340w0 c2340w0) {
        int iK = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iK = k(i12, bArr, iK, c2340w0);
            i12 = c2340w0.f19345a;
        }
        int i13 = iK;
        if (i12 < 0 || i12 > i11 - i13) {
            throw new C2321s1("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i14 = c2340w0.f19349e + 1;
        c2340w0.f19349e = i14;
        if (i14 >= 100) {
            throw new C2321s1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i15 = i12 + i13;
        interfaceC2263g2.c(obj, bArr, i13, i15, c2340w0);
        c2340w0.f19349e--;
        c2340w0.f19347c = obj;
        return i15;
    }

    public static int p(int i10, byte[] bArr, int i11, int i12, C2340w0 c2340w0) {
        if ((i10 >>> 3) == 0) {
            throw new C2321s1("Protocol message contained an invalid tag (zero).");
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return m(bArr, i11, c2340w0);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return j(bArr, i11, c2340w0) + c2340w0.f19345a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw new C2321s1("Protocol message contained an invalid tag (zero).");
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = j(bArr, i11, c2340w0);
            i15 = c2340w0.f19345a;
            if (i15 == i14) {
                break;
            }
            i11 = p(i15, bArr, i11, i12, c2340w0);
        }
        if (i11 > i12 || i15 != i14) {
            throw new C2321s1("Failed to parse the message.");
        }
        return i11;
    }

    public static long q(int i10, byte[] bArr) {
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48) | ((((long) bArr[i10 + 7]) & 255) << 56);
    }
}
