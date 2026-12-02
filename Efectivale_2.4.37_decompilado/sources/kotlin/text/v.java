package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class v extends u {
    public static Integer j(String str) {
        s5.h.f(str, "<this>");
        return k(str, 10);
    }

    public static final Integer k(String str, int i6) {
        boolean z6;
        int i7;
        int i8;
        s5.h.f(str, "<this>");
        b.a(i6);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i9 = 0;
        char charAt = str.charAt(0);
        int i10 = -2147483647;
        if (s5.h.h(charAt, 48) < 0) {
            i7 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt != '+') {
                if (charAt != '-') {
                    return null;
                }
                i10 = Integer.MIN_VALUE;
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
            i7 = 0;
        }
        int i11 = -59652323;
        while (i7 < length) {
            int b7 = b.b(str.charAt(i7), i6);
            if (b7 < 0) {
                return null;
            }
            if ((i9 < i11 && (i11 != -59652323 || i9 < (i11 = i10 / i6))) || (i8 = i9 * i6) < i10 + b7) {
                return null;
            }
            i9 = i8 - b7;
            i7++;
        }
        if (z6) {
            return Integer.valueOf(i9);
        }
        return Integer.valueOf(-i9);
    }

    public static Long l(String str) {
        s5.h.f(str, "<this>");
        return m(str, 10);
    }

    public static final Long m(String str, int i6) {
        boolean z6;
        s5.h.f(str, "<this>");
        b.a(i6);
        int length = str.length();
        Long l6 = null;
        if (length == 0) {
            return null;
        }
        int i7 = 0;
        char charAt = str.charAt(0);
        long j6 = -9223372036854775807L;
        if (s5.h.h(charAt, 48) < 0) {
            z6 = true;
            if (length == 1) {
                return null;
            }
            if (charAt != '+') {
                if (charAt != '-') {
                    return null;
                }
                j6 = Long.MIN_VALUE;
                i7 = 1;
            } else {
                z6 = false;
                i7 = 1;
            }
        } else {
            z6 = false;
        }
        long j7 = 0;
        long j8 = -256204778801521550L;
        while (i7 < length) {
            int b7 = b.b(str.charAt(i7), i6);
            if (b7 < 0) {
                return l6;
            }
            if (j7 < j8) {
                if (j8 == -256204778801521550L) {
                    j8 = j6 / i6;
                    if (j7 < j8) {
                        return l6;
                    }
                } else {
                    return l6;
                }
            }
            Long l7 = l6;
            int i8 = i7;
            long j9 = j7 * i6;
            long j10 = b7;
            if (j9 < j6 + j10) {
                return l7;
            }
            j7 = j9 - j10;
            i7 = i8 + 1;
            l6 = l7;
        }
        if (z6) {
            return Long.valueOf(j7);
        }
        return Long.valueOf(-j7);
    }
}
