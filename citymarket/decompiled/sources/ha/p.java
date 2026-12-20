package ha;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class p extends o {
    public static Integer h(String str) {
        aa.k.f(str, "<this>");
        return i(str, 10);
    }

    public static final Integer i(String str, int i10) {
        boolean z10;
        int i11;
        int i12;
        aa.k.f(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char charAt = str.charAt(0);
        int i14 = -2147483647;
        if (aa.k.h(charAt, 48) < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (charAt == '-') {
                i14 = Integer.MIN_VALUE;
                z10 = true;
            } else {
                if (charAt != '+') {
                    return null;
                }
                z10 = false;
            }
        } else {
            z10 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int b10 = b.b(str.charAt(i11), i10);
            if (b10 < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / i10))) || (i12 = i13 * i10) < i14 + b10) {
                return null;
            }
            i13 = i12 - b10;
            i11++;
        }
        return z10 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    public static Long j(String str) {
        aa.k.f(str, "<this>");
        return k(str, 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long k(String str, int i10) {
        boolean z10;
        aa.k.f(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char charAt = str.charAt(0);
        long j10 = -9223372036854775807L;
        if (aa.k.h(charAt, 48) < 0) {
            z10 = true;
            if (length == 1) {
                return null;
            }
            if (charAt == '-') {
                j10 = Long.MIN_VALUE;
                i11 = 1;
                long j11 = -256204778801521550L;
                long j12 = 0;
                long j13 = -256204778801521550L;
                while (i11 < length) {
                    int b10 = b.b(str.charAt(i11), i10);
                    if (b10 < 0) {
                        return null;
                    }
                    if (j12 < j13) {
                        if (j13 == j11) {
                            j13 = j10 / i10;
                            if (j12 < j13) {
                            }
                        }
                        return null;
                    }
                    long j14 = j12 * i10;
                    long j15 = b10;
                    if (j14 < j10 + j15) {
                        return null;
                    }
                    j12 = j14 - j15;
                    i11++;
                    j11 = -256204778801521550L;
                }
                return !z10 ? Long.valueOf(j12) : Long.valueOf(-j12);
            }
            if (charAt != '+') {
                return null;
            }
            i11 = 1;
        }
        z10 = false;
        long j112 = -256204778801521550L;
        long j122 = 0;
        long j132 = -256204778801521550L;
        while (i11 < length) {
        }
        if (!z10) {
        }
    }
}
