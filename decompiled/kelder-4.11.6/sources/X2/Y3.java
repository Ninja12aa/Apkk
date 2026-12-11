package X2;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1096j5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1105k6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1049d6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1064f5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1215z5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.H5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.R5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.X5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public abstract class Y3 {
    public static int a(byte[] bArr, int i5, C1064f5 c1064f5) {
        int h6 = h(bArr, i5, c1064f5);
        int i6 = c1064f5.f7872a;
        if (i6 < 0) {
            throw new H5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i6 > bArr.length - h6) {
            throw new H5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i6 == 0) {
            c1064f5.f7874c = AbstractC1096j5.f7893T;
            return h6;
        }
        c1064f5.f7874c = AbstractC1096j5.i(bArr, h6, i6);
        return h6 + i6;
    }

    public static int b(byte[] bArr, int i5) {
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    public static int c(X5 x52, byte[] bArr, int i5, int i6, C1064f5 c1064f5) {
        Object i7 = x52.i();
        int m6 = m(i7, x52, bArr, i5, i6, c1064f5);
        x52.f(i7);
        c1064f5.f7874c = i7;
        return m6;
    }

    public static int d(X5 x52, int i5, byte[] bArr, int i6, int i7, E5 e52, C1064f5 c1064f5) {
        int c6 = c(x52, bArr, i6, i7, c1064f5);
        e52.add(c1064f5.f7874c);
        while (c6 < i7) {
            int h6 = h(bArr, c6, c1064f5);
            if (i5 != c1064f5.f7872a) {
                break;
            }
            c6 = c(x52, bArr, h6, i7, c1064f5);
            e52.add(c1064f5.f7874c);
        }
        return c6;
    }

    public static int e(byte[] bArr, int i5, E5 e52, C1064f5 c1064f5) {
        C1215z5 c1215z5 = (C1215z5) e52;
        int h6 = h(bArr, i5, c1064f5);
        int i6 = c1064f5.f7872a + h6;
        while (h6 < i6) {
            h6 = h(bArr, h6, c1064f5);
            c1215z5.c(c1064f5.f7872a);
        }
        if (h6 == i6) {
            return h6;
        }
        throw new H5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int f(byte[] bArr, int i5, C1064f5 c1064f5) {
        int h6 = h(bArr, i5, c1064f5);
        int i6 = c1064f5.f7872a;
        if (i6 < 0) {
            throw new H5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i6 == 0) {
            c1064f5.f7874c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            return h6;
        }
        int i7 = AbstractC1105k6.f7901a;
        int length = bArr.length;
        if ((((length - h6) - i6) | h6 | i6) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(h6), Integer.valueOf(i6)));
        }
        int i8 = h6 + i6;
        char[] cArr = new char[i6];
        int i9 = 0;
        while (h6 < i8) {
            byte b2 = bArr[h6];
            if (b2 < 0) {
                break;
            }
            h6++;
            cArr[i9] = (char) b2;
            i9++;
        }
        while (h6 < i8) {
            int i10 = h6 + 1;
            byte b4 = bArr[h6];
            if (b4 >= 0) {
                cArr[i9] = (char) b4;
                i9++;
                h6 = i10;
                while (h6 < i8) {
                    byte b6 = bArr[h6];
                    if (b6 >= 0) {
                        h6++;
                        cArr[i9] = (char) b6;
                        i9++;
                    }
                }
            } else {
                if (b4 >= -32) {
                    if (b4 >= -16) {
                        if (i10 >= i8 - 2) {
                            throw new H5("Protocol message had invalid UTF-8.");
                        }
                        byte b7 = bArr[i10];
                        int i11 = h6 + 3;
                        byte b8 = bArr[h6 + 2];
                        h6 += 4;
                        byte b9 = bArr[i11];
                        if (!AbstractC0227c4.a(b7)) {
                            if ((((b7 + 112) + (b4 << 28)) >> 30) == 0 && !AbstractC0227c4.a(b8) && !AbstractC0227c4.a(b9)) {
                                int i12 = ((b7 & 63) << 12) | ((b4 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                                cArr[i9] = (char) ((i12 >>> 10) + 55232);
                                cArr[i9 + 1] = (char) ((i12 & 1023) + 56320);
                                i9 += 2;
                            }
                        }
                        throw new H5("Protocol message had invalid UTF-8.");
                    }
                    if (i10 >= i8 - 1) {
                        throw new H5("Protocol message had invalid UTF-8.");
                    }
                    int i13 = i9 + 1;
                    int i14 = h6 + 2;
                    byte b10 = bArr[i10];
                    h6 += 3;
                    byte b11 = bArr[i14];
                    if (!AbstractC0227c4.a(b10)) {
                        if (b4 == -32) {
                            if (b10 >= -96) {
                                b4 = -32;
                            }
                        }
                        if (b4 == -19) {
                            if (b10 < -96) {
                                b4 = -19;
                            }
                        }
                        if (!AbstractC0227c4.a(b11)) {
                            cArr[i9] = (char) (((b10 & 63) << 6) | ((b4 & 15) << 12) | (b11 & 63));
                            i9 = i13;
                        }
                    }
                    throw new H5("Protocol message had invalid UTF-8.");
                }
                if (i10 >= i8) {
                    throw new H5("Protocol message had invalid UTF-8.");
                }
                int i15 = i9 + 1;
                h6 += 2;
                byte b12 = bArr[i10];
                if (b4 < -62 || AbstractC0227c4.a(b12)) {
                    throw new H5("Protocol message had invalid UTF-8.");
                }
                cArr[i9] = (char) ((b12 & 63) | ((b4 & 31) << 6));
                i9 = i15;
            }
        }
        c1064f5.f7874c = new String(cArr, 0, i9);
        return i8;
    }

    public static int g(int i5, byte[] bArr, int i6, int i7, C1049d6 c1049d6, C1064f5 c1064f5) {
        if ((i5 >>> 3) == 0) {
            throw new H5("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            int k6 = k(bArr, i6, c1064f5);
            c1049d6.c(i5, Long.valueOf(c1064f5.f7873b));
            return k6;
        }
        if (i8 == 1) {
            c1049d6.c(i5, Long.valueOf(o(bArr, i6)));
            return i6 + 8;
        }
        if (i8 == 2) {
            int h6 = h(bArr, i6, c1064f5);
            int i9 = c1064f5.f7872a;
            if (i9 < 0) {
                throw new H5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i9 > bArr.length - h6) {
                throw new H5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i9 == 0) {
                c1049d6.c(i5, AbstractC1096j5.f7893T);
            } else {
                c1049d6.c(i5, AbstractC1096j5.i(bArr, h6, i9));
            }
            return h6 + i9;
        }
        if (i8 != 3) {
            if (i8 != 5) {
                throw new H5("Protocol message contained an invalid tag (zero).");
            }
            c1049d6.c(i5, Integer.valueOf(b(bArr, i6)));
            return i6 + 4;
        }
        int i10 = (i5 & (-8)) | 4;
        C1049d6 b2 = C1049d6.b();
        int i11 = c1064f5.f7876e + 1;
        c1064f5.f7876e = i11;
        if (i11 >= 100) {
            throw new H5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i12 = 0;
        while (true) {
            if (i6 >= i7) {
                break;
            }
            int h7 = h(bArr, i6, c1064f5);
            int i13 = c1064f5.f7872a;
            if (i13 == i10) {
                i12 = i13;
                i6 = h7;
                break;
            }
            i6 = g(i13, bArr, h7, i7, b2, c1064f5);
            i12 = i13;
        }
        c1064f5.f7876e--;
        if (i6 > i7 || i12 != i10) {
            throw new H5("Failed to parse the message.");
        }
        c1049d6.c(i5, b2);
        return i6;
    }

    public static int h(byte[] bArr, int i5, C1064f5 c1064f5) {
        int i6 = i5 + 1;
        byte b2 = bArr[i5];
        if (b2 < 0) {
            return i(b2, bArr, i6, c1064f5);
        }
        c1064f5.f7872a = b2;
        return i6;
    }

    public static int i(int i5, byte[] bArr, int i6, C1064f5 c1064f5) {
        byte b2 = bArr[i6];
        int i7 = i6 + 1;
        int i8 = i5 & 127;
        if (b2 >= 0) {
            c1064f5.f7872a = i8 | (b2 << 7);
            return i7;
        }
        int i9 = i8 | ((b2 & Byte.MAX_VALUE) << 7);
        int i10 = i6 + 2;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            c1064f5.f7872a = i9 | (b4 << 14);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 14);
        int i12 = i6 + 3;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            c1064f5.f7872a = i11 | (b6 << 21);
            return i12;
        }
        int i13 = i11 | ((b6 & Byte.MAX_VALUE) << 21);
        int i14 = i6 + 4;
        byte b7 = bArr[i12];
        if (b7 >= 0) {
            c1064f5.f7872a = i13 | (b7 << 28);
            return i14;
        }
        int i15 = i13 | ((b7 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i16 = i14 + 1;
            if (bArr[i14] >= 0) {
                c1064f5.f7872a = i15;
                return i16;
            }
            i14 = i16;
        }
    }

    public static int j(int i5, byte[] bArr, int i6, int i7, E5 e52, C1064f5 c1064f5) {
        C1215z5 c1215z5 = (C1215z5) e52;
        int h6 = h(bArr, i6, c1064f5);
        c1215z5.c(c1064f5.f7872a);
        while (h6 < i7) {
            int h7 = h(bArr, h6, c1064f5);
            if (i5 != c1064f5.f7872a) {
                break;
            }
            h6 = h(bArr, h7, c1064f5);
            c1215z5.c(c1064f5.f7872a);
        }
        return h6;
    }

    public static int k(byte[] bArr, int i5, C1064f5 c1064f5) {
        long j = bArr[i5];
        int i6 = i5 + 1;
        if (j >= 0) {
            c1064f5.f7873b = j;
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
        c1064f5.f7873b = j6;
        return i7;
    }

    public static int l(Object obj, X5 x52, byte[] bArr, int i5, int i6, int i7, C1064f5 c1064f5) {
        R5 r52 = (R5) x52;
        int i8 = c1064f5.f7876e + 1;
        c1064f5.f7876e = i8;
        if (i8 >= 100) {
            throw new H5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int u3 = r52.u(obj, bArr, i5, i6, i7, c1064f5);
        c1064f5.f7876e--;
        c1064f5.f7874c = obj;
        return u3;
    }

    public static int m(Object obj, X5 x52, byte[] bArr, int i5, int i6, C1064f5 c1064f5) {
        int i7 = i5 + 1;
        int i8 = bArr[i5];
        if (i8 < 0) {
            i7 = i(i8, bArr, i7, c1064f5);
            i8 = c1064f5.f7872a;
        }
        int i9 = i7;
        if (i8 < 0 || i8 > i6 - i9) {
            throw new H5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i10 = c1064f5.f7876e + 1;
        c1064f5.f7876e = i10;
        if (i10 >= 100) {
            throw new H5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i11 = i9 + i8;
        x52.d(obj, bArr, i9, i11, c1064f5);
        c1064f5.f7876e--;
        c1064f5.f7874c = obj;
        return i11;
    }

    public static int n(int i5, byte[] bArr, int i6, int i7, C1064f5 c1064f5) {
        if ((i5 >>> 3) == 0) {
            throw new H5("Protocol message contained an invalid tag (zero).");
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            return k(bArr, i6, c1064f5);
        }
        if (i8 == 1) {
            return i6 + 8;
        }
        if (i8 == 2) {
            return h(bArr, i6, c1064f5) + c1064f5.f7872a;
        }
        if (i8 != 3) {
            if (i8 == 5) {
                return i6 + 4;
            }
            throw new H5("Protocol message contained an invalid tag (zero).");
        }
        int i9 = (i5 & (-8)) | 4;
        int i10 = 0;
        while (i6 < i7) {
            i6 = h(bArr, i6, c1064f5);
            i10 = c1064f5.f7872a;
            if (i10 == i9) {
                break;
            }
            i6 = n(i10, bArr, i6, i7, c1064f5);
        }
        if (i6 > i7 || i10 != i9) {
            throw new H5("Failed to parse the message.");
        }
        return i6;
    }

    public static long o(byte[] bArr, int i5) {
        return (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48) | ((bArr[i5 + 7] & 255) << 56);
    }
}
