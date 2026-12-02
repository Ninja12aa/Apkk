package m0;

import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1394c {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f11704a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static char[] f11705b = new char[24];

    public static void a(String str, boolean z3) {
        if (z3) {
        } else {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void b(boolean z3) {
        if (z3) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    public static void c(String str, int i6, int i7, int i8) {
        if (i6 >= i7) {
            if (i6 <= i8) {
                return;
            }
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i7 + ", " + i8 + "] (too high)");
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i7 + ", " + i8 + "] (too low)");
    }

    public static void d(String str, long j) {
        if (j >= 0) {
            if (j <= Long.MAX_VALUE) {
                return;
            }
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too high)"));
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too low)"));
    }

    public static void e(String str, Object obj) {
        if (obj != null) {
        } else {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void f(String str, boolean z3) {
        if (z3) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static void g(long j, StringBuilder sb) {
        synchronized (f11704a) {
            sb.append(f11705b, 0, h(j));
        }
    }

    public static int h(long j) {
        char c6;
        int i6;
        int i7;
        int i8;
        boolean z3;
        boolean z4;
        boolean z6;
        if (f11705b.length < 0) {
            f11705b = new char[0];
        }
        char[] cArr = f11705b;
        if (j == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j > 0) {
            c6 = '+';
        } else {
            j = -j;
            c6 = '-';
        }
        int i9 = (int) (j % 1000);
        int floor = (int) Math.floor(j / 1000);
        if (floor > 86400) {
            i6 = floor / 86400;
            floor -= 86400 * i6;
        } else {
            i6 = 0;
        }
        if (floor > 3600) {
            i7 = floor / 3600;
            floor -= i7 * 3600;
        } else {
            i7 = 0;
        }
        if (floor > 60) {
            int i10 = floor / 60;
            floor -= i10 * 60;
            i8 = i10;
        } else {
            i8 = 0;
        }
        cArr[0] = c6;
        int i11 = i(cArr, i6, 'd', 1, false, 0);
        if (i11 != 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i12 = i(cArr, i7, 'h', i11, z3, 0);
        if (i12 != 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        int i13 = i(cArr, i8, 'm', i12, z4, 0);
        if (i13 != 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        int i14 = i(cArr, i9, 'm', i(cArr, floor, 's', i13, z6, 0), true, 0);
        cArr[i14] = 's';
        return i14 + 1;
    }

    public static int i(char[] cArr, int i6, char c6, int i7, boolean z3, int i8) {
        int i9;
        if (!z3 && i6 <= 0) {
            return i7;
        }
        if ((z3 && i8 >= 3) || i6 > 99) {
            int i10 = i6 / 100;
            cArr[i7] = (char) (i10 + 48);
            i9 = i7 + 1;
            i6 -= i10 * 100;
        } else {
            i9 = i7;
        }
        if ((z3 && i8 >= 2) || i6 > 9 || i7 != i9) {
            int i11 = i6 / 10;
            cArr[i9] = (char) (i11 + 48);
            i9++;
            i6 -= i11 * 10;
        }
        cArr[i9] = (char) (i6 + 48);
        cArr[i9 + 1] = c6;
        return i9 + 2;
    }
}
