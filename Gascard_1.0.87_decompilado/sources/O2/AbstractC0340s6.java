package O2;

import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.s6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0340s6 {
    public static int a(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i(bArr, i6, d6);
        int i8 = d6.f6554a;
        if (i8 >= 0) {
            if (i8 <= bArr.length - i7) {
                if (i8 == 0) {
                    d6.f6556c = AbstractC0880h.f7017L;
                    return i7;
                }
                d6.f6556c = AbstractC0880h.f(bArr, i7, i8);
                return i7 + i8;
            }
            throw com.google.crypto.tink.shaded.protobuf.G.g();
        }
        throw com.google.crypto.tink.shaded.protobuf.G.e();
    }

    public static int b(byte[] bArr, int i6) {
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public static long c(byte[] bArr, int i6) {
        return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
    }

    public static int d(com.google.crypto.tink.shaded.protobuf.h0 h0Var, int i6, byte[] bArr, int i7, int i8, com.google.crypto.tink.shaded.protobuf.E e5, com.google.android.gms.internal.auth.D d6) {
        Object d7 = h0Var.d();
        com.google.crypto.tink.shaded.protobuf.h0 h0Var2 = h0Var;
        byte[] bArr2 = bArr;
        int i9 = i8;
        com.google.android.gms.internal.auth.D d8 = d6;
        int l4 = l(d7, h0Var2, bArr2, i7, i9, d8);
        h0Var2.b(d7);
        d8.f6556c = d7;
        e5.add(d7);
        while (l4 < i9) {
            com.google.android.gms.internal.auth.D d9 = d8;
            int i10 = i9;
            int i11 = i(bArr2, l4, d9);
            if (i6 != d9.f6554a) {
                break;
            }
            byte[] bArr3 = bArr2;
            com.google.crypto.tink.shaded.protobuf.h0 h0Var3 = h0Var2;
            Object d10 = h0Var3.d();
            l4 = l(d10, h0Var3, bArr3, i11, i10, d9);
            h0Var2 = h0Var3;
            bArr2 = bArr3;
            i9 = i10;
            d8 = d9;
            h0Var2.b(d10);
            d8.f6556c = d10;
            e5.add(d10);
        }
        return l4;
    }

    public static int e(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i(bArr, i6, d6);
        int i8 = d6.f6554a;
        if (i8 >= 0) {
            if (i8 == 0) {
                d6.f6556c = "";
                return i7;
            }
            d6.f6556c = new String(bArr, i7, i8, com.google.crypto.tink.shaded.protobuf.F.f6965a);
            return i7 + i8;
        }
        throw com.google.crypto.tink.shaded.protobuf.G.e();
    }

    public static int f(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i(bArr, i6, d6);
        int i8 = d6.f6554a;
        if (i8 >= 0) {
            if (i8 == 0) {
                d6.f6556c = "";
                return i7;
            }
            d6.f6556c = com.google.crypto.tink.shaded.protobuf.x0.f7078a.a(bArr, i7, i8);
            return i7 + i8;
        }
        throw com.google.crypto.tink.shaded.protobuf.G.e();
    }

    public static int g(int i6, byte[] bArr, int i7, int i8, com.google.crypto.tink.shaded.protobuf.l0 l0Var, com.google.android.gms.internal.auth.D d6) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                l0Var.d(i6, Integer.valueOf(b(bArr, i7)));
                                return i7 + 4;
                            }
                            throw com.google.crypto.tink.shaded.protobuf.G.a();
                        }
                        com.google.crypto.tink.shaded.protobuf.l0 c6 = com.google.crypto.tink.shaded.protobuf.l0.c();
                        int i10 = (i6 & (-8)) | 4;
                        int i11 = 0;
                        while (true) {
                            if (i7 >= i8) {
                                break;
                            }
                            int i12 = i(bArr, i7, d6);
                            i11 = d6.f6554a;
                            if (i11 == i10) {
                                i7 = i12;
                                break;
                            }
                            i7 = g(i11, bArr, i12, i8, c6, d6);
                        }
                        if (i7 <= i8 && i11 == i10) {
                            l0Var.d(i6, c6);
                            return i7;
                        }
                        throw com.google.crypto.tink.shaded.protobuf.G.f();
                    }
                    int i13 = i(bArr, i7, d6);
                    int i14 = d6.f6554a;
                    if (i14 >= 0) {
                        if (i14 <= bArr.length - i13) {
                            if (i14 == 0) {
                                l0Var.d(i6, AbstractC0880h.f7017L);
                            } else {
                                l0Var.d(i6, AbstractC0880h.f(bArr, i13, i14));
                            }
                            return i13 + i14;
                        }
                        throw com.google.crypto.tink.shaded.protobuf.G.g();
                    }
                    throw com.google.crypto.tink.shaded.protobuf.G.e();
                }
                l0Var.d(i6, Long.valueOf(c(bArr, i7)));
                return i7 + 8;
            }
            int k6 = k(bArr, i7, d6);
            l0Var.d(i6, Long.valueOf(d6.f6555b));
            return k6;
        }
        throw com.google.crypto.tink.shaded.protobuf.G.a();
    }

    public static int h(int i6, byte[] bArr, int i7, com.google.android.gms.internal.auth.D d6) {
        int i8 = i6 & 127;
        int i9 = i7 + 1;
        byte b6 = bArr[i7];
        if (b6 >= 0) {
            d6.f6554a = i8 | (b6 << 7);
            return i9;
        }
        int i10 = i8 | ((b6 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b7 = bArr[i9];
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

    public static int i(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 >= 0) {
            d6.f6554a = b6;
            return i7;
        }
        return h(b6, bArr, i7, d6);
    }

    public static int j(int i6, byte[] bArr, int i7, int i8, com.google.crypto.tink.shaded.protobuf.E e5, com.google.android.gms.internal.auth.D d6) {
        com.google.crypto.tink.shaded.protobuf.B b6 = (com.google.crypto.tink.shaded.protobuf.B) e5;
        int i9 = i(bArr, i7, d6);
        b6.e(d6.f6554a);
        while (i9 < i8) {
            int i10 = i(bArr, i9, d6);
            if (i6 != d6.f6554a) {
                break;
            }
            i9 = i(bArr, i10, d6);
            b6.e(d6.f6554a);
        }
        return i9;
    }

    public static int k(byte[] bArr, int i6, com.google.android.gms.internal.auth.D d6) {
        int i7 = i6 + 1;
        long j = bArr[i6];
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

    public static int l(Object obj, com.google.crypto.tink.shaded.protobuf.h0 h0Var, byte[] bArr, int i6, int i7, com.google.android.gms.internal.auth.D d6) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = h(i9, bArr, i8, d6);
            i9 = d6.f6554a;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            int i11 = i10 + i9;
            h0Var.i(obj, bArr, i10, i11, d6);
            d6.f6556c = obj;
            return i11;
        }
        throw com.google.crypto.tink.shaded.protobuf.G.g();
    }
}
