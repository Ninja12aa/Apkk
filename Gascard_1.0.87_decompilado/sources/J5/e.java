package J5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: H, reason: collision with root package name */
    public static final d f1592H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public static final a f1593L;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [J5.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [J5.a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        ?? r02;
        Integer num = B5.a.f669a;
        if (num != null && num.intValue() < 34) {
            r02 = new b();
        } else {
            r02 = new Object();
        }
        f1593L = r02;
    }

    public abstract int a(int i6);

    public abstract int b();

    public abstract int c(int i6);

    public int d(int i6, int i7) {
        int b6;
        int i8;
        int i9;
        if (i7 > i6) {
            int i10 = i7 - i6;
            if (i10 > 0 || i10 == Integer.MIN_VALUE) {
                if (((-i10) & i10) == i10) {
                    i9 = a(31 - Integer.numberOfLeadingZeros(i10));
                    return i6 + i9;
                }
                do {
                    b6 = b() >>> 1;
                    i8 = b6 % i10;
                } while ((i10 - 1) + (b6 - i8) < 0);
                i9 = i8;
                return i6 + i9;
            }
            while (true) {
                int b7 = b();
                if (i6 <= b7 && b7 < i7) {
                    return b7;
                }
            }
        } else {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i6) + ", " + Integer.valueOf(i7) + ").").toString());
        }
    }
}
