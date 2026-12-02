package Z;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f5300a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f5301b = new Object[0];

    public static final int a(int i6, int i7, int[] iArr) {
        i.f("array", iArr);
        int i8 = i6 - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i7) {
                i9 = i10 + 1;
            } else if (i11 > i7) {
                i8 = i10 - 1;
            } else {
                return i10;
            }
        }
        return ~i9;
    }

    public static final int b(long[] jArr, int i6, long j) {
        i.f("array", jArr);
        int i7 = i6 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            long j6 = jArr[i9];
            if (j6 < j) {
                i8 = i9 + 1;
            } else if (j6 > j) {
                i7 = i9 - 1;
            } else {
                return i9;
            }
        }
        return ~i8;
    }
}
