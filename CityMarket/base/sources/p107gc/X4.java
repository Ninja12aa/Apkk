package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public final class X4 {
    public static int a(int i10, int i11) {
        int i12 = i10 ^ i11;
        return ((~i12) & (i12 - 1)) >>> 63;
    }

    public static int b(int i10, int i11, int i12) {
        return ((i10 - 1) & (i12 ^ i11)) ^ i11;
    }

    public static byte c(int i10) {
        int iE = e(i10, 26);
        int iD = d(i10, 25) & e(i10, 52);
        return (byte) (b(d(i10, 51) & e(i10, 62), i10 - 4, 0) | b(iE, i10 + 65, 0) | b(iD, i10 + 71, 0) | b(a(i10, 62), 45, 0) | b(a(i10, 63), 95, 0));
    }

    public static int d(int i10, int i11) {
        return (int) ((((long) i11) - ((long) i10)) >>> 63);
    }

    public static int e(int i10, int i11) {
        return (int) ((((long) i10) - ((long) i11)) >>> 63);
    }
}
