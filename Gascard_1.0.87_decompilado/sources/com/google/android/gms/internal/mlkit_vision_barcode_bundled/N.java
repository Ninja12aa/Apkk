package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class N {
    public static int a(byte[] bArr, int i6, M m6) {
        int j = j(bArr, i6, m6);
        int i7 = m6.f6747a;
        if (i7 >= 0) {
            if (i7 <= bArr.length - j) {
                if (i7 == 0) {
                    m6.f6749c = T.f6768L;
                    return j;
                }
                m6.f6749c = T.v(bArr, j, i7);
                return j + i7;
            }
            throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static String b(T t6) {
        StringBuilder sb = new StringBuilder(t6.g());
        for (int i6 = 0; i6 < t6.g(); i6++) {
            byte d6 = t6.d(i6);
            if (d6 != 34) {
                if (d6 != 39) {
                    if (d6 != 92) {
                        switch (d6) {
                            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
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
                                if (d6 >= 32 && d6 <= 126) {
                                    sb.append((char) d6);
                                    break;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((d6 >>> 6) & 3) + 48));
                                    sb.append((char) (((d6 >>> 3) & 7) + 48));
                                    sb.append((char) ((d6 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static int c(int i6) {
        return (i6 >>> 1) ^ (-(i6 & 1));
    }

    public static int d(byte[] bArr, int i6) {
        int i7 = bArr[i6] & 255;
        int i8 = bArr[i6 + 1] & 255;
        int i9 = bArr[i6 + 2] & 255;
        return ((bArr[i6 + 3] & 255) << 24) | (i8 << 8) | i7 | (i9 << 16);
    }

    public static int e(J0 j02, byte[] bArr, int i6, int i7, M m6) {
        Object a6 = j02.a();
        int o6 = o(a6, j02, bArr, i6, i7, m6);
        j02.b(a6);
        m6.f6749c = a6;
        return o6;
    }

    public static boolean f(byte b6) {
        if (b6 > -65) {
            return true;
        }
        return false;
    }

    public static int g(J0 j02, int i6, byte[] bArr, int i7, int i8, InterfaceC0849n0 interfaceC0849n0, M m6) {
        int e5 = e(j02, bArr, i7, i8, m6);
        interfaceC0849n0.add(m6.f6749c);
        while (e5 < i8) {
            int j = j(bArr, e5, m6);
            if (i6 != m6.f6747a) {
                break;
            }
            e5 = e(j02, bArr, j, i8, m6);
            interfaceC0849n0.add(m6.f6749c);
        }
        return e5;
    }

    public static int h(byte[] bArr, int i6, InterfaceC0849n0 interfaceC0849n0, M m6) {
        C0839i0 c0839i0 = (C0839i0) interfaceC0849n0;
        int j = j(bArr, i6, m6);
        int i7 = m6.f6747a + j;
        while (j < i7) {
            j = j(bArr, j, m6);
            c0839i0.f(m6.f6747a);
        }
        if (j == i7) {
            return j;
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int i(int i6, byte[] bArr, int i7, int i8, O0 o02, M m6) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                o02.c(i6, Integer.valueOf(d(bArr, i7)));
                                return i7 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        int i10 = (i6 & (-8)) | 4;
                        O0 b6 = O0.b();
                        int i11 = m6.f6751e + 1;
                        m6.f6751e = i11;
                        if (i11 < 100) {
                            int i12 = 0;
                            while (true) {
                                if (i7 >= i8) {
                                    break;
                                }
                                int j = j(bArr, i7, m6);
                                int i13 = m6.f6747a;
                                if (i13 == i10) {
                                    i12 = i13;
                                    i7 = j;
                                    break;
                                }
                                i7 = i(i13, bArr, j, i8, b6, m6);
                                i12 = i13;
                            }
                            m6.f6751e--;
                            if (i7 <= i8 && i12 == i10) {
                                o02.c(i6, b6);
                                return i7;
                            }
                            throw new IOException("Failed to parse the message.");
                        }
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int j6 = j(bArr, i7, m6);
                    int i14 = m6.f6747a;
                    if (i14 >= 0) {
                        if (i14 <= bArr.length - j6) {
                            if (i14 == 0) {
                                o02.c(i6, T.f6768L);
                            } else {
                                o02.c(i6, T.v(bArr, j6, i14));
                            }
                            return j6 + i14;
                        }
                        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    throw new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                }
                o02.c(i6, Long.valueOf(q(bArr, i7)));
                return i7 + 8;
            }
            int m7 = m(bArr, i7, m6);
            o02.c(i6, Long.valueOf(m6.f6748b));
            return m7;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static int j(byte[] bArr, int i6, M m6) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 >= 0) {
            m6.f6747a = b6;
            return i7;
        }
        return k(b6, bArr, i7, m6);
    }

    public static int k(int i6, byte[] bArr, int i7, M m6) {
        byte b6 = bArr[i7];
        int i8 = i7 + 1;
        int i9 = i6 & 127;
        if (b6 >= 0) {
            m6.f6747a = i9 | (b6 << 7);
            return i8;
        }
        int i10 = i9 | ((b6 & Byte.MAX_VALUE) << 7);
        int i11 = i7 + 2;
        byte b7 = bArr[i8];
        if (b7 >= 0) {
            m6.f6747a = i10 | (b7 << 14);
            return i11;
        }
        int i12 = i10 | ((b7 & Byte.MAX_VALUE) << 14);
        int i13 = i7 + 3;
        byte b8 = bArr[i11];
        if (b8 >= 0) {
            m6.f6747a = i12 | (b8 << 21);
            return i13;
        }
        int i14 = i12 | ((b8 & Byte.MAX_VALUE) << 21);
        int i15 = i7 + 4;
        byte b9 = bArr[i13];
        if (b9 >= 0) {
            m6.f6747a = i14 | (b9 << 28);
            return i15;
        }
        int i16 = i14 | ((b9 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] < 0) {
                i15 = i17;
            } else {
                m6.f6747a = i16;
                return i17;
            }
        }
    }

    public static int l(int i6, byte[] bArr, int i7, int i8, InterfaceC0849n0 interfaceC0849n0, M m6) {
        C0839i0 c0839i0 = (C0839i0) interfaceC0849n0;
        int j = j(bArr, i7, m6);
        c0839i0.f(m6.f6747a);
        while (j < i8) {
            int j6 = j(bArr, j, m6);
            if (i6 != m6.f6747a) {
                break;
            }
            j = j(bArr, j6, m6);
            c0839i0.f(m6.f6747a);
        }
        return j;
    }

    public static int m(byte[] bArr, int i6, M m6) {
        long j = bArr[i6];
        int i7 = i6 + 1;
        if (j >= 0) {
            m6.f6748b = j;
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
        m6.f6748b = j6;
        return i8;
    }

    public static int n(Object obj, J0 j02, byte[] bArr, int i6, int i7, int i8, M m6) {
        A0 a02 = (A0) j02;
        int i9 = m6.f6751e + 1;
        m6.f6751e = i9;
        if (i9 < 100) {
            int t6 = a02.t(obj, bArr, i6, i7, i8, m6);
            m6.f6751e--;
            m6.f6749c = obj;
            return t6;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int o(Object obj, J0 j02, byte[] bArr, int i6, int i7, M m6) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = k(i9, bArr, i8, m6);
            i9 = m6.f6747a;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            int i11 = m6.f6751e + 1;
            m6.f6751e = i11;
            if (i11 < 100) {
                int i12 = i10 + i9;
                j02.d(obj, bArr, i10, i12, m6);
                m6.f6751e--;
                m6.f6749c = obj;
                return i12;
            }
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        throw new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int p(int i6, byte[] bArr, int i7, int i8, M m6) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                return i7 + 4;
                            }
                            throw new IOException("Protocol message contained an invalid tag (zero).");
                        }
                        int i10 = (i6 & (-8)) | 4;
                        int i11 = 0;
                        while (i7 < i8) {
                            i7 = j(bArr, i7, m6);
                            i11 = m6.f6747a;
                            if (i11 == i10) {
                                break;
                            }
                            i7 = p(i11, bArr, i7, i8, m6);
                        }
                        if (i7 <= i8 && i11 == i10) {
                            return i7;
                        }
                        throw new IOException("Failed to parse the message.");
                    }
                    return j(bArr, i7, m6) + m6.f6747a;
                }
                return i7 + 8;
            }
            return m(bArr, i7, m6);
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    public static long q(byte[] bArr, int i6) {
        return (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48) | ((bArr[i6 + 7] & 255) << 56);
    }
}
