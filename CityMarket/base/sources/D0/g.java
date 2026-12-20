package D0;

/* JADX INFO: compiled from: TimeUtils.java */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f1132a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static char[] f1133b = new char[24];

    private g() {
    }

    public static void a(long j10, StringBuilder sb2) {
        synchronized (f1132a) {
            sb2.append(f1133b, 0, b(j10));
        }
    }

    public static int b(long j10) {
        char c10;
        int i10;
        int i11;
        int i12;
        int i13;
        if (f1133b.length < 0) {
            f1133b = new char[0];
        }
        char[] cArr = f1133b;
        if (j10 == 0) {
            cArr[0] = '0';
            return 1;
        }
        if (j10 > 0) {
            c10 = '+';
        } else {
            j10 = -j10;
            c10 = '-';
        }
        int i14 = (int) (j10 % 1000);
        int iFloor = (int) Math.floor(j10 / 1000);
        if (iFloor > 86400) {
            i10 = iFloor / 86400;
            iFloor -= 86400 * i10;
        } else {
            i10 = 0;
        }
        if (iFloor > 3600) {
            i11 = iFloor / 3600;
            iFloor -= i11 * 3600;
        } else {
            i11 = 0;
        }
        if (iFloor > 60) {
            int i15 = iFloor / 60;
            i12 = iFloor - (i15 * 60);
            i13 = i15;
        } else {
            i12 = iFloor;
            i13 = 0;
        }
        cArr[0] = c10;
        int iC = c(cArr, i10, 'd', 1, false, 0);
        int iC2 = c(cArr, i11, 'h', iC, iC != 1, 0);
        int iC3 = c(cArr, i13, 'm', iC2, iC2 != 1, 0);
        int iC4 = c(cArr, i14, 'm', c(cArr, i12, 's', iC3, iC3 != 1, 0), true, 0);
        cArr[iC4] = 's';
        return iC4 + 1;
    }

    public static int c(char[] cArr, int i10, char c10, int i11, boolean z10, int i12) {
        int i13;
        if (!z10 && i10 <= 0) {
            return i11;
        }
        if ((!z10 || i12 < 3) && i10 <= 99) {
            i13 = i11;
        } else {
            int i14 = i10 / 100;
            cArr[i11] = (char) (i14 + 48);
            i13 = i11 + 1;
            i10 -= i14 * 100;
        }
        if ((z10 && i12 >= 2) || i10 > 9 || i11 != i13) {
            int i15 = i10 / 10;
            cArr[i13] = (char) (i15 + 48);
            i13++;
            i10 -= i15 * 10;
        }
        cArr[i13] = (char) (i10 + 48);
        cArr[i13 + 1] = c10;
        return i13 + 2;
    }
}
