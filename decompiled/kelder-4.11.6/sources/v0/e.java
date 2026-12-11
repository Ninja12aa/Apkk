package v0;

import java.util.Locale;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f12240a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static char[] f12241b = new char[24];

    public static void a(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void b(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void c(String str, float f6) {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException(str.concat(" must not be NaN"));
        }
        if (Float.isInfinite(f6)) {
            throw new IllegalArgumentException(str.concat(" must not be infinite"));
        }
    }

    public static void d(int i5, int i6, int i7, String str) {
        if (i5 < i6) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str + " is out of range of [" + i6 + ", " + i7 + "] (too low)");
        }
        if (i5 <= i7) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str + " is out of range of [" + i6 + ", " + i7 + "] (too high)");
    }

    public static void e(long j, String str) {
        if (j < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too low)"));
        }
        if (j <= Long.MAX_VALUE) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too high)"));
    }

    public static void f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void g(boolean z2, String str) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    public static void h(long j, StringBuilder sb) {
        synchronized (f12240a) {
            sb.append(f12241b, 0, i(j));
        }
    }

    public static int i(long j) {
        char c6;
        int i5;
        int i6;
        int i7;
        if (f12241b.length < 0) {
            f12241b = new char[0];
        }
        char[] cArr = f12241b;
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
        int i8 = (int) (j % 1000);
        int floor = (int) Math.floor(j / 1000);
        if (floor > 86400) {
            i5 = floor / 86400;
            floor -= 86400 * i5;
        } else {
            i5 = 0;
        }
        if (floor > 3600) {
            i6 = floor / 3600;
            floor -= i6 * 3600;
        } else {
            i6 = 0;
        }
        if (floor > 60) {
            int i9 = floor / 60;
            floor -= i9 * 60;
            i7 = i9;
        } else {
            i7 = 0;
        }
        cArr[0] = c6;
        int j6 = j(cArr, i5, 'd', 1, false, 0);
        int j7 = j(cArr, i6, 'h', j6, j6 != 1, 0);
        int j8 = j(cArr, i7, 'm', j7, j7 != 1, 0);
        int j9 = j(cArr, i8, 'm', j(cArr, floor, 's', j8, j8 != 1, 0), true, 0);
        cArr[j9] = 's';
        return j9 + 1;
    }

    public static int j(char[] cArr, int i5, char c6, int i6, boolean z2, int i7) {
        int i8;
        if (!z2 && i5 <= 0) {
            return i6;
        }
        if ((!z2 || i7 < 3) && i5 <= 99) {
            i8 = i6;
        } else {
            int i9 = i5 / 100;
            cArr[i6] = (char) (i9 + 48);
            i8 = i6 + 1;
            i5 -= i9 * 100;
        }
        if ((z2 && i7 >= 2) || i5 > 9 || i6 != i8) {
            int i10 = i5 / 10;
            cArr[i8] = (char) (i10 + 48);
            i8++;
            i5 -= i10 * 10;
        }
        cArr[i8] = (char) (i5 + 48);
        cArr[i8 + 1] = c6;
        return i8 + 2;
    }
}
