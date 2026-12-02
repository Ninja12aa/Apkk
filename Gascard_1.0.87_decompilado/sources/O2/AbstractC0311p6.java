package O2;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.p6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0311p6 {
    public static int a(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int e5 = e(bArr, i6, d6);
        int i7 = d6.f6554a;
        if (i7 >= 0) {
            if (i7 <= bArr.length - e5) {
                if (i7 == 0) {
                    d6.f6556c = com.google.android.gms.internal.auth.G.f6563M;
                    return e5;
                }
                d6.f6556c = com.google.android.gms.internal.auth.G.h(bArr, e5, i7);
                return e5 + i7;
            }
            throw com.google.android.gms.internal.auth.P.c();
        }
        throw com.google.android.gms.internal.auth.P.b();
    }

    public static int b(byte[] bArr, int i6) {
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
    }

    public static int c(com.google.android.gms.internal.auth.k0 k0Var, int i6, byte[] bArr, int i7, int i8, com.google.android.gms.internal.auth.M m6, com.google.android.gms.internal.auth.D d6) {
        com.google.android.gms.internal.auth.L c6 = k0Var.c();
        com.google.android.gms.internal.auth.k0 k0Var2 = k0Var;
        byte[] bArr2 = bArr;
        int i9 = i8;
        com.google.android.gms.internal.auth.D d7 = d6;
        int h6 = h(c6, k0Var2, bArr2, i7, i9, d7);
        k0Var2.d(c6);
        d7.f6556c = c6;
        m6.add(c6);
        while (h6 < i9) {
            com.google.android.gms.internal.auth.D d8 = d7;
            int i10 = i9;
            int e5 = e(bArr2, h6, d8);
            if (i6 != d8.f6554a) {
                break;
            }
            byte[] bArr3 = bArr2;
            com.google.android.gms.internal.auth.k0 k0Var3 = k0Var2;
            com.google.android.gms.internal.auth.L c7 = k0Var3.c();
            h6 = h(c7, k0Var3, bArr3, e5, i10, d8);
            k0Var2 = k0Var3;
            bArr2 = bArr3;
            i9 = i10;
            d7 = d8;
            k0Var2.d(c7);
            d7.f6556c = c7;
            m6.add(c7);
        }
        return h6;
    }

    public static int d(int i6, byte[] bArr, int i7, int i8, com.google.android.gms.internal.auth.n0 n0Var, com.google.android.gms.internal.auth.D d6) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                n0Var.b(i6, Integer.valueOf(b(bArr, i7)));
                                return i7 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        int i10 = (i6 & (-8)) | 4;
                        com.google.android.gms.internal.auth.n0 a6 = com.google.android.gms.internal.auth.n0.a();
                        int i11 = 0;
                        while (true) {
                            if (i7 >= i8) {
                                break;
                            }
                            int e5 = e(bArr, i7, d6);
                            i11 = d6.f6554a;
                            if (i11 != i10) {
                                i7 = d(i11, bArr, e5, i8, a6, d6);
                            } else {
                                i7 = e5;
                                break;
                            }
                        }
                        if (i7 <= i8 && i11 == i10) {
                            n0Var.b(i6, a6);
                            return i7;
                        }
                        throw new IOException("Failed to parse the message.");
                    }
                    int e6 = e(bArr, i7, d6);
                    int i12 = d6.f6554a;
                    if (i12 >= 0) {
                        if (i12 <= bArr.length - e6) {
                            if (i12 == 0) {
                                n0Var.b(i6, com.google.android.gms.internal.auth.G.f6563M);
                            } else {
                                n0Var.b(i6, com.google.android.gms.internal.auth.G.h(bArr, e6, i12));
                            }
                            return e6 + i12;
                        }
                        throw com.google.android.gms.internal.auth.P.c();
                    }
                    throw com.google.android.gms.internal.auth.P.b();
                }
                n0Var.b(i6, Long.valueOf(i(bArr, i7)));
                return i7 + 8;
            }
            int g6 = g(bArr, i7, d6);
            n0Var.b(i6, Long.valueOf(d6.f6555b));
            return g6;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static int e(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 >= 0) {
            d6.f6554a = b6;
            return i7;
        }
        return f(b6, bArr, i7, d6);
    }

    public static int f(int i6, byte[] bArr, int i7, com.google.android.gms.internal.auth.D d6) {
        byte b6 = bArr[i7];
        int i8 = i7 + 1;
        int i9 = i6 & 127;
        if (b6 >= 0) {
            d6.f6554a = i9 | (b6 << 7);
            return i8;
        }
        int i10 = i9 | ((b6 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b7 = bArr[i8];
        if (b7 >= 0) {
            d6.f6554a = i10 | (b7 << 14);
            return i11;
        }
        int i12 = i10 | ((b7 & Byte.MAX_VALUE) << 14);
        int i13 = i7 + 3;
        byte b8 = bArr[i11];
        if (b8 >= 0) {
            d6.f6554a = i12 | (b8 << 21);
            return i13;
        }
        int i14 = i12 | ((b8 & Byte.MAX_VALUE) << 21);
        int i15 = i7 + 4;
        byte b9 = bArr[i13];
        if (b9 >= 0) {
            d6.f6554a = i14 | (b9 << 28);
            return i15;
        }
        int i16 = i14 | ((b9 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] < 0) {
                i15 = i17;
            } else {
                d6.f6554a = i16;
                return i17;
            }
        }
    }

    public static int g(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        long j = bArr[i6];
        int i7 = i6 + 1;
        if (j >= 0) {
            d6.f6555b = j;
            return i7;
        }
        int i8 = i6 + 2;
        byte b6 = bArr[i7];
        long j6 = (j & 127) | ((b6 & Byte.MAX_VALUE) << 7);
        int i9 = 7;
        while (b6 < 0) {
            int i10 = i8 + 1;
            i9 += 7;
            j6 |= (r10 & Byte.MAX_VALUE) << i9;
            b6 = bArr[i8];
            i8 = i10;
        }
        d6.f6555b = j6;
        return i8;
    }

    public static int h(Object obj, com.google.android.gms.internal.auth.k0 k0Var, byte[] bArr, int i6, int i7, com.google.android.gms.internal.auth.D d6) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = f(i9, bArr, i8, d6);
            i9 = d6.f6554a;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            int i11 = i10 + i9;
            k0Var.e(obj, bArr, i10, i11, d6);
            d6.f6556c = obj;
            return i11;
        }
        throw com.google.android.gms.internal.auth.P.c();
    }

    public static long i(byte[] bArr, int i6) {
        return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48) | ((bArr[i6 + 7] & 255) << 56);
    }
}
