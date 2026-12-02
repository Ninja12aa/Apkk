package io.sentry.vendor;

import java.util.GregorianCalendar;
import java.util.SimpleTimeZone;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f10428a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    public static boolean a(String str, int i6, char c6) {
        if (i6 < str.length() && str.charAt(i6) == c6) {
            return true;
        }
        return false;
    }

    public static byte[] b(byte[] bArr) {
        byte[] bArr2;
        int length = bArr.length;
        int i6 = (length / 3) * 4;
        int i7 = length % 3;
        if (i7 != 1) {
            if (i7 == 2) {
                i6 += 3;
            }
        } else {
            i6 += 2;
        }
        byte[] bArr3 = new byte[i6];
        int i8 = 0;
        int i9 = 0;
        int i10 = -1;
        while (true) {
            int i11 = i8 + 3;
            bArr2 = f10428a;
            if (i11 > length) {
                break;
            }
            int i12 = (bArr[i8 + 2] & 255) | ((bArr[i8] & 255) << 16) | ((bArr[i8 + 1] & 255) << 8);
            bArr3[i9] = bArr2[(i12 >> 18) & 63];
            bArr3[i9 + 1] = bArr2[(i12 >> 12) & 63];
            bArr3[i9 + 2] = bArr2[(i12 >> 6) & 63];
            bArr3[i9 + 3] = bArr2[i12 & 63];
            int i13 = i9 + 4;
            i10--;
            if (i10 == 0) {
                i9 += 5;
                bArr3[i13] = 10;
                i10 = 19;
            } else {
                i9 = i13;
            }
            i8 = i11;
        }
        if (i8 == length - 1) {
            int i14 = (bArr[i8] & 255) << 4;
            bArr3[i9] = bArr2[(i14 >> 6) & 63];
            bArr3[i9 + 1] = bArr2[i14 & 63];
            return bArr3;
        }
        if (i8 == length - 2) {
            int i15 = ((bArr[i8 + 1] & 255) << 2) | ((bArr[i8] & 255) << 10);
            bArr3[i9] = bArr2[(i15 >> 12) & 63];
            bArr3[i9 + 1] = bArr2[(i15 >> 6) & 63];
            bArr3[i9 + 2] = bArr2[i15 & 63];
        }
        return bArr3;
    }

    public static long c(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        if (i7 <= 2) {
            i14 = 1;
        } else {
            i14 = 0;
        }
        long j = i6 - i14;
        long e5 = e(j, 400L);
        int i16 = (int) (j - (400 * e5));
        if (i7 > 2) {
            i15 = -3;
        } else {
            i15 = 9;
        }
        return (((i11 * 1000) + ((i10 * 60000) + ((i9 * 3600000) + ((((e5 * 146097) + ((((i16 / 4) + (i16 * 365)) - (i16 / 100)) + ((((((i7 + i15) * 153) + 2) / 5) + i8) - 1))) - 719468) * 86400000)))) + i12) - i13;
    }

    public static long d(int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i13, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, i7 - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i9);
        gregorianCalendar.set(12, i10);
        gregorianCalendar.set(13, i11);
        gregorianCalendar.set(14, i12);
        return gregorianCalendar.getTimeInMillis();
    }

    public static long e(long j, long j6) {
        int i6;
        long j7 = j / j6;
        if (j - (j6 * j7) != 0 && (i6 = ((int) ((j ^ j6) >> 63)) | 1) < 0) {
            return j7 + i6;
        }
        return j7;
    }

    public static void f(StringBuilder sb, int i6, int i7) {
        if (i6 < 0) {
            sb.append('-');
            f(sb, -i6, i7);
            return;
        }
        String num = Integer.toString(i6);
        for (int length = i7 - num.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(num);
    }

    public static int g(String str, int i6, int i7) {
        if (i6 >= 0 && i7 <= str.length() && i6 < i7) {
            int i8 = 0;
            for (int i9 = i6; i9 < i7; i9++) {
                char charAt = str.charAt(i9);
                if (charAt >= '0' && charAt <= '9') {
                    i8 = ((i8 * 10) + charAt) - 48;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i6, i7));
                }
            }
            return i8;
        }
        throw new NumberFormatException(str);
    }

    public static long h(String str) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        int i15;
        int i16;
        int i17;
        char charAt;
        int i18;
        int i19;
        int i20;
        int length = str.length();
        int g6 = g(str, 0, 4);
        if (a(str, 4, '-')) {
            i6 = 5;
        } else {
            i6 = 4;
        }
        int i21 = i6 + 2;
        int g7 = g(str, i6, i21);
        if (a(str, i21, '-')) {
            i21 = i6 + 3;
        }
        int i22 = i21 + 2;
        int g8 = g(str, i21, i22);
        int i23 = -1;
        boolean z4 = true;
        if (!a(str, i22, 'T')) {
            if (i22 == length) {
                return new GregorianCalendar(g6, g7 - 1, g8).getTimeInMillis();
            }
            char charAt2 = str.charAt(i22);
            if (charAt2 != 'Z' && charAt2 != '+' && charAt2 != '-') {
                throw new IllegalArgumentException("Invalid date separator");
            }
            char charAt3 = str.charAt(i22);
            if (charAt3 == 'Z') {
                i18 = i21 + 3;
                i20 = 0;
            } else {
                if (charAt3 != '+' && charAt3 != '-') {
                    throw new IllegalArgumentException("Invalid time zone indicator");
                }
                if (charAt3 == '+') {
                    i23 = 1;
                }
                int i24 = i21 + 5;
                int g9 = g(str, i21 + 3, i24);
                if (a(str, i24, ':')) {
                    i24 = i21 + 6;
                }
                int i25 = i24 + 2;
                if (length >= i25) {
                    i19 = g(str, i24, i25);
                    i18 = i25;
                } else {
                    i18 = i24;
                    i19 = 0;
                }
                if (g9 >= 0 && g9 <= 23 && i19 >= 0 && i19 <= 59) {
                    i20 = i23 * ((int) ((i19 * 60000) + (g9 * 3600000)));
                    z4 = false;
                } else {
                    throw new IllegalArgumentException("Invalid time zone");
                }
            }
            if (!z4 && i18 != length) {
                throw new IllegalArgumentException("Invalid trailing characters");
            }
            if (g6 >= 1582 && (g6 != 1582 || (g7 >= 10 && (g7 != 10 || g8 >= 15)))) {
                i(g6, g7, g8);
                return c(g6, g7, g8, 0, 0, 0, 0, i20);
            }
            return d(g6, g7, g8, 0, 0, 0, 0, i20);
        }
        i(g6, g7, g8);
        int i26 = i21 + 5;
        int g10 = g(str, i21 + 3, i26);
        if (a(str, i26, ':')) {
            i26 = i21 + 6;
        }
        int i27 = i26 + 2;
        int g11 = g(str, i26, i27);
        if (a(str, i27, ':')) {
            i27 = i26 + 3;
        }
        if (length > i27 && (charAt = str.charAt(i27)) != 'Z' && charAt != '+' && charAt != '-') {
            int i28 = i27 + 2;
            i8 = g(str, i27, i28);
            if (i8 > 59 && i8 < 63) {
                i8 = 59;
            }
            if (a(str, i28, '.')) {
                int i29 = i27 + 3;
                int i30 = i29;
                while (true) {
                    if (i30 < str.length()) {
                        char charAt4 = str.charAt(i30);
                        if (charAt4 < '0' || charAt4 > '9') {
                            break;
                        }
                        i30++;
                    } else {
                        i30 = str.length();
                        break;
                    }
                }
                if (i30 != i29) {
                    int min = Math.min(i30, i27 + 6);
                    int g12 = g(str, i29, min);
                    int i31 = min - i29;
                    if (i31 != 1) {
                        if (i31 == 2) {
                            g12 *= 10;
                        }
                    } else {
                        g12 *= 100;
                    }
                    i27 = i30;
                    i7 = g12;
                } else {
                    throw new IllegalArgumentException("Missing millisecond digits");
                }
            } else {
                i27 = i28;
                i7 = 0;
            }
        } else {
            i7 = 0;
            i8 = 0;
        }
        if (g10 >= 0 && g10 <= 23 && g11 >= 0 && g11 <= 59 && i8 >= 0 && i8 <= 59 && i7 >= 0 && i7 <= 999) {
            if (length > i27) {
                char charAt5 = str.charAt(i27);
                if (charAt5 == 'Z') {
                    i9 = i27 + 1;
                    i11 = g10;
                    i12 = i7;
                    z3 = true;
                    i13 = 0;
                } else {
                    if (charAt5 != '+' && charAt5 != '-') {
                        throw new IllegalArgumentException("Invalid time zone indicator");
                    }
                    if (charAt5 == '+') {
                        i23 = 1;
                    }
                    int i32 = i27 + 3;
                    int g13 = g(str, i27 + 1, i32);
                    if (a(str, i32, ':')) {
                        i32 = i27 + 4;
                    }
                    i9 = i32 + 2;
                    if (length >= i9) {
                        i10 = g(str, i32, i9);
                    } else {
                        i9 = i32;
                        i10 = 0;
                    }
                    if (g13 >= 0 && g13 <= 23 && i10 >= 0 && i10 <= 59) {
                        long j = g13 * 3600000;
                        i11 = g10;
                        i12 = i7;
                        i13 = i23 * ((int) ((i10 * 60000) + j));
                        z3 = false;
                    } else {
                        throw new IllegalArgumentException("Invalid time zone");
                    }
                }
                if (!z3 && i9 != length) {
                    throw new IllegalArgumentException("Invalid trailing characters");
                }
                if (g6 >= 1582) {
                    if (g6 == 1582 && (g7 < 10 || (g7 == 10 && g8 < 15))) {
                        i17 = i11;
                        i14 = i12;
                        i15 = g7;
                        i16 = g8;
                    } else {
                        return c(g6, g7, g8, i11, g11, i8, i12, i13);
                    }
                } else {
                    i14 = i12;
                    i15 = g7;
                    i16 = g8;
                    i17 = i11;
                }
                return d(g6, i15, i16, i17, g11, i8, i14, i13);
            }
            throw new IllegalArgumentException("No time zone indicator");
        }
        throw new IllegalArgumentException("Invalid time");
    }

    public static void i(int i6, int i7, int i8) {
        int i9;
        if (i6 >= 1 && i7 >= 1 && i7 <= 12 && i8 >= 1) {
            if (i7 != 2) {
                if (i7 != 4 && i7 != 6 && i7 != 9 && i7 != 11) {
                    i9 = 31;
                } else {
                    i9 = 30;
                }
            } else if (i6 % 4 == 0 && (i6 % 100 != 0 || i6 % 400 == 0)) {
                i9 = 29;
            } else {
                i9 = 28;
            }
            if (i8 <= i9) {
                return;
            }
        }
        throw new IllegalArgumentException("Invalid date");
    }
}
