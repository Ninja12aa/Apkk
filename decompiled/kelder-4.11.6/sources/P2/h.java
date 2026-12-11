package P2;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static ClassLoader f2872a;

    /* renamed from: b, reason: collision with root package name */
    public static Thread f2873b;

    public static double[] a(int i5, double d4) {
        double[] dArr = new double[(i5 * 2) + 1];
        int i6 = -i5;
        if (i6 <= i5) {
            while (true) {
                dArr[i6 + i5] = Math.exp(((-i6) * i6) / ((2 * d4) * d4));
                if (i6 == i5) {
                    break;
                }
                i6++;
            }
        }
        return dArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b0, code lost:
    
        if (r2 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader b() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P2.h.b():java.lang.ClassLoader");
    }
}
