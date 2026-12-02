package O5;

import O2.AbstractC0349t5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class o extends n {
    public static Integer b(String str) {
        boolean z3;
        int i6;
        int i7;
        G5.i.f("<this>", str);
        AbstractC0349t5.a(10);
        int length = str.length();
        if (length != 0) {
            int i8 = 0;
            char charAt = str.charAt(0);
            int i9 = -2147483647;
            if (G5.i.g(charAt, 48) < 0) {
                i6 = 1;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            i9 = Integer.MIN_VALUE;
                            z3 = true;
                        } else {
                            return null;
                        }
                    } else {
                        z3 = false;
                    }
                } else {
                    return null;
                }
            } else {
                z3 = false;
                i6 = 0;
            }
            int i10 = -59652323;
            while (i6 < length) {
                int digit = Character.digit((int) str.charAt(i6), 10);
                if (digit >= 0) {
                    if ((i8 < i10 && (i10 != -59652323 || i8 < (i10 = i9 / 10))) || (i7 = i8 * 10) < i9 + digit) {
                        return null;
                    }
                    i8 = i7 - digit;
                    i6++;
                } else {
                    return null;
                }
            }
            if (z3) {
                return Integer.valueOf(i8);
            }
            return Integer.valueOf(-i8);
        }
        return null;
    }

    public static Long c(String str) {
        boolean z3;
        AbstractC0349t5.a(10);
        int length = str.length();
        if (length != 0) {
            int i6 = 0;
            char charAt = str.charAt(0);
            long j = -9223372036854775807L;
            if (G5.i.g(charAt, 48) < 0) {
                z3 = true;
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            j = Long.MIN_VALUE;
                            i6 = 1;
                        } else {
                            return null;
                        }
                    } else {
                        z3 = false;
                        i6 = 1;
                    }
                } else {
                    return null;
                }
            } else {
                z3 = false;
            }
            long j6 = 0;
            long j7 = -256204778801521550L;
            while (i6 < length) {
                int digit = Character.digit((int) str.charAt(i6), 10);
                if (digit >= 0) {
                    if (j6 < j7) {
                        if (j7 == -256204778801521550L) {
                            j7 = j / 10;
                            if (j6 < j7) {
                                return null;
                            }
                        } else {
                            return null;
                        }
                    }
                    long j8 = j6 * 10;
                    long j9 = digit;
                    if (j8 < j + j9) {
                        return null;
                    }
                    j6 = j8 - j9;
                    i6++;
                } else {
                    return null;
                }
            }
            if (z3) {
                return Long.valueOf(j6);
            }
            return Long.valueOf(-j6);
        }
        return null;
    }
}
