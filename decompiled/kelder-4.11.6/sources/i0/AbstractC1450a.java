package i0;

import kotlin.jvm.internal.l;

/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1450a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f9978a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f9979b = new Object[0];

    public static final int a(int i5, int i6, int[] array) {
        l.f(array, "array");
        int i7 = i5 - 1;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            int i10 = array[i9];
            if (i10 < i6) {
                i8 = i9 + 1;
            } else {
                if (i10 <= i6) {
                    return i9;
                }
                i7 = i9 - 1;
            }
        }
        return ~i8;
    }

    public static final int b(long[] array, int i5, long j) {
        l.f(array, "array");
        int i6 = i5 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            long j6 = array[i8];
            if (j6 < j) {
                i7 = i8 + 1;
            } else {
                if (j6 <= j) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return ~i7;
    }
}
