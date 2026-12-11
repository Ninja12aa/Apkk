package com.google.protobuf;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class F0 {

    /* renamed from: a, reason: collision with root package name */
    public static final D0 f8262a = new D0();

    /* renamed from: b, reason: collision with root package name */
    public static final E0 f8263b = new E0();

    public static void a(byte b2, byte b4, byte b6, byte b7, char[] cArr, int i5) {
        if (!s(b4)) {
            if ((((b4 + 112) + (b2 << 28)) >> 30) == 0 && !s(b6) && !s(b7)) {
                int i6 = ((b2 & 7) << 18) | ((b4 & 63) << 12) | ((b6 & 63) << 6) | (b7 & 63);
                cArr[i5] = (char) ((i6 >>> 10) + 55232);
                cArr[i5 + 1] = (char) ((i6 & 1023) + 56320);
                return;
            }
        }
        throw X.b();
    }

    public static void b(byte b2, byte b4, char[] cArr, int i5) {
        if (b2 < -62 || s(b4)) {
            throw X.b();
        }
        cArr[i5] = (char) (((b2 & 31) << 6) | (b4 & 63));
    }

    public static void c(byte b2, byte b4, byte b6, char[] cArr, int i5) {
        if (s(b4) || ((b2 == -32 && b4 < -96) || ((b2 == -19 && b4 >= -96) || s(b6)))) {
            throw X.b();
        }
        cArr[i5] = (char) (((b2 & 15) << 12) | ((b4 & 63) << 6) | (b6 & 63));
    }

    public static int d(byte[] bArr, int i5, com.google.android.gms.internal.measurement.P p6) {
        int n4 = n(bArr, i5, p6);
        int i6 = p6.f7061a;
        if (i6 < 0) {
            throw X.e();
        }
        if (i6 > bArr.length - n4) {
            throw X.g();
        }
        if (i6 == 0) {
            p6.f7063c = AbstractC1236k.f8359T;
            return n4;
        }
        p6.f7063c = AbstractC1236k.c(bArr, n4, i6);
        return n4 + i6;
    }

    public static int e(byte[] bArr, int i5) {
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public static long f(byte[] bArr, int i5) {
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public static int g(A0 a02, byte[] bArr, int i5, int i6, int i7, com.google.android.gms.internal.measurement.P p6) {
        Object d4 = a02.d();
        int u3 = u(d4, a02, bArr, i5, i6, i7, p6);
        a02.b(d4);
        p6.f7063c = d4;
        return u3;
    }

    public static int h(A0 a02, int i5, byte[] bArr, int i6, int i7, U u3, com.google.android.gms.internal.measurement.P p6) {
        Object d4 = a02.d();
        A0 a03 = a02;
        byte[] bArr2 = bArr;
        int i8 = i7;
        com.google.android.gms.internal.measurement.P p7 = p6;
        int v3 = v(d4, a03, bArr2, i6, i8, p7);
        a03.b(d4);
        p7.f7063c = d4;
        u3.add(d4);
        while (v3 < i8) {
            com.google.android.gms.internal.measurement.P p8 = p7;
            int i9 = i8;
            int n4 = n(bArr2, v3, p8);
            if (i5 != p8.f7061a) {
                break;
            }
            byte[] bArr3 = bArr2;
            A0 a04 = a03;
            Object d6 = a04.d();
            v3 = v(d6, a04, bArr3, n4, i9, p8);
            a03 = a04;
            bArr2 = bArr3;
            i8 = i9;
            p7 = p8;
            a03.b(d6);
            p7.f7063c = d6;
            u3.add(d6);
        }
        return v3;
    }

    public static int i(int i5, byte[] bArr, int i6, int i7, I0 i02, com.google.android.gms.internal.measurement.P p6) {
        if ((i5 >>> 3) == 0) {
            throw X.a();
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            int p7 = p(bArr, i6, p6);
            i02.f(i5, Long.valueOf(p6.f7062b));
            return p7;
        }
        if (i8 == 1) {
            i02.f(i5, Long.valueOf(f(bArr, i6)));
            return i6 + 8;
        }
        if (i8 == 2) {
            int n4 = n(bArr, i6, p6);
            int i9 = p6.f7061a;
            if (i9 < 0) {
                throw X.e();
            }
            if (i9 > bArr.length - n4) {
                throw X.g();
            }
            if (i9 == 0) {
                i02.f(i5, AbstractC1236k.f8359T);
            } else {
                i02.f(i5, AbstractC1236k.c(bArr, n4, i9));
            }
            return n4 + i9;
        }
        if (i8 != 3) {
            if (i8 != 5) {
                throw X.a();
            }
            i02.f(i5, Integer.valueOf(e(bArr, i6)));
            return i6 + 4;
        }
        I0 i03 = new I0();
        int i10 = (i5 & (-8)) | 4;
        int i11 = p6.f7064d + 1;
        p6.f7064d = i11;
        if (i11 >= 100) {
            throw new X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i12 = 0;
        while (true) {
            if (i6 >= i7) {
                break;
            }
            int n5 = n(bArr, i6, p6);
            i12 = p6.f7061a;
            if (i12 == i10) {
                i6 = n5;
                break;
            }
            i6 = i(i12, bArr, n5, i7, i03, p6);
        }
        p6.f7064d--;
        if (i6 > i7 || i12 != i10) {
            throw X.f();
        }
        i02.f(i5, i03);
        return i6;
    }

    public static String k(int i5, ByteBuffer byteBuffer, int i6) {
        if ((i5 | i6 | ((byteBuffer.limit() - i5) - i6)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        int i7 = i5 + i6;
        char[] cArr = new char[i6];
        int i8 = 0;
        while (i5 < i7) {
            byte b2 = byteBuffer.get(i5);
            if (b2 < 0) {
                break;
            }
            i5++;
            cArr[i8] = (char) b2;
            i8++;
        }
        int i9 = i8;
        while (i5 < i7) {
            int i10 = i5 + 1;
            byte b4 = byteBuffer.get(i5);
            if (b4 >= 0) {
                int i11 = i9 + 1;
                cArr[i9] = (char) b4;
                int i12 = i10;
                while (i12 < i7) {
                    byte b6 = byteBuffer.get(i12);
                    if (b6 < 0) {
                        break;
                    }
                    i12++;
                    cArr[i11] = (char) b6;
                    i11++;
                }
                i9 = i11;
                i5 = i12;
            } else if (b4 < -32) {
                if (i10 >= i7) {
                    throw X.b();
                }
                i5 += 2;
                b(b4, byteBuffer.get(i10), cArr, i9);
                i9++;
            } else if (b4 < -16) {
                if (i10 >= i7 - 1) {
                    throw X.b();
                }
                int i13 = i5 + 2;
                i5 += 3;
                c(b4, byteBuffer.get(i10), byteBuffer.get(i13), cArr, i9);
                i9++;
            } else {
                if (i10 >= i7 - 2) {
                    throw X.b();
                }
                byte b7 = byteBuffer.get(i10);
                int i14 = i5 + 3;
                byte b8 = byteBuffer.get(i5 + 2);
                i5 += 4;
                a(b4, b7, b8, byteBuffer.get(i14), cArr, i9);
                i9 += 2;
            }
        }
        return new String(cArr, 0, i9);
    }

    public static int m(int i5, byte[] bArr, int i6, com.google.android.gms.internal.measurement.P p6) {
        int i7 = i5 & 127;
        int i8 = i6 + 1;
        byte b2 = bArr[i6];
        if (b2 >= 0) {
            p6.f7061a = i7 | (b2 << 7);
            return i8;
        }
        int i9 = i7 | ((b2 & Byte.MAX_VALUE) << 7);
        int i10 = i6 + 2;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            p6.f7061a = i9 | (b4 << 14);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 14);
        int i12 = i6 + 3;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            p6.f7061a = i11 | (b6 << 21);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 21);
        int i14 = i6 + 4;
        byte b7 = bArr[i12];
        if (b7 >= 0) {
            p6.f7061a = i13 | (b7 << 28);
            return i14;
        }
        int i15 = i13 | ((b7 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                p6.f7061a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    public static int n(byte[] bArr, int i5, com.google.android.gms.internal.measurement.P p6) {
        int i6 = i5 + 1;
        byte b2 = bArr[i5];
        if (b2 < 0) {
            return m(b2, bArr, i6, p6);
        }
        p6.f7061a = b2;
        return i6;
    }

    public static int o(int i5, byte[] bArr, int i6, int i7, U u3, com.google.android.gms.internal.measurement.P p6) {
        J j = (J) u3;
        int n4 = n(bArr, i6, p6);
        j.b(p6.f7061a);
        while (n4 < i7) {
            int n5 = n(bArr, n4, p6);
            if (i5 != p6.f7061a) {
                break;
            }
            n4 = n(bArr, n5, p6);
            j.b(p6.f7061a);
        }
        return n4;
    }

    public static int p(byte[] bArr, int i5, com.google.android.gms.internal.measurement.P p6) {
        int i6 = i5 + 1;
        long j = bArr[i5];
        if (j >= 0) {
            p6.f7062b = j;
            return i6;
        }
        int i7 = i5 + 2;
        byte b2 = bArr[i6];
        long j6 = (j & 127) | ((b2 & Byte.MAX_VALUE) << 7);
        int i8 = 7;
        while (b2 < 0) {
            int i9 = i7 + 1;
            i8 += 7;
            j6 |= (r10 & Byte.MAX_VALUE) << i8;
            b2 = bArr[i7];
            i7 = i9;
        }
        p6.f7062b = j6;
        return i7;
    }

    public static String r(AbstractC1236k abstractC1236k) {
        StringBuilder sb = new StringBuilder(abstractC1236k.size());
        for (int i5 = 0; i5 < abstractC1236k.size(); i5++) {
            byte a3 = abstractC1236k.a(i5);
            if (a3 == 34) {
                sb.append("\\\"");
            } else if (a3 == 39) {
                sb.append("\\'");
            } else if (a3 != 92) {
                switch (a3) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (a3 < 32 || a3 > 126) {
                            sb.append('\\');
                            sb.append((char) (((a3 >>> 6) & 3) + 48));
                            sb.append((char) (((a3 >>> 3) & 7) + 48));
                            sb.append((char) ((a3 & 7) + 48));
                            break;
                        } else {
                            sb.append((char) a3);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static boolean s(byte b2) {
        return b2 > -65;
    }

    public static int u(Object obj, A0 a02, byte[] bArr, int i5, int i6, int i7, com.google.android.gms.internal.measurement.P p6) {
        C1250r0 c1250r0 = (C1250r0) a02;
        int i8 = p6.f7064d + 1;
        p6.f7064d = i8;
        if (i8 >= 100) {
            throw new X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int I5 = c1250r0.I(obj, bArr, i5, i6, i7, p6);
        p6.f7064d--;
        p6.f7063c = obj;
        return I5;
    }

    public static int v(Object obj, A0 a02, byte[] bArr, int i5, int i6, com.google.android.gms.internal.measurement.P p6) {
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 < 0) {
            i7 = m(i8, bArr, i7, p6);
            i8 = p6.f7061a;
        }
        int i9 = i7;
        if (i8 < 0 || i8 > i6 - i9) {
            throw X.g();
        }
        int i10 = p6.f7064d + 1;
        p6.f7064d = i10;
        if (i10 >= 100) {
            throw new X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i11 = i9 + i8;
        a02.h(obj, bArr, i9, i11, p6);
        p6.f7064d--;
        p6.f7063c = obj;
        return i11;
    }

    public static int x(int i5, byte[] bArr, int i6, int i7, com.google.android.gms.internal.measurement.P p6) {
        if ((i5 >>> 3) == 0) {
            throw X.a();
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            return p(bArr, i6, p6);
        }
        if (i8 == 1) {
            return i6 + 8;
        }
        if (i8 == 2) {
            return n(bArr, i6, p6) + p6.f7061a;
        }
        if (i8 != 3) {
            if (i8 == 5) {
                return i6 + 4;
            }
            throw X.a();
        }
        int i9 = (i5 & (-8)) | 4;
        int i10 = 0;
        while (i6 < i7) {
            i6 = n(bArr, i6, p6);
            i10 = p6.f7061a;
            if (i10 == i9) {
                break;
            }
            i6 = x(i10, bArr, i6, i7, p6);
        }
        if (i6 > i7 || i10 != i9) {
            throw X.f();
        }
        return i6;
    }

    public abstract String j(byte[] bArr, int i5, int i6);

    public abstract String l(int i5, ByteBuffer byteBuffer, int i6);

    public abstract int q(String str, byte[] bArr, int i5, int i6);

    public boolean t(byte[] bArr, int i5, int i6) {
        return w(bArr, i5, i6) == 0;
    }

    public abstract int w(byte[] bArr, int i5, int i6);

    public abstract void y(byte[] bArr, int i5, int i6);
}
