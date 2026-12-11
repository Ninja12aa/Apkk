package a4;

import X2.H3;

/* loaded from: classes.dex */
public abstract class h extends H3 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f5260a = {1, 1, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f5261b = {1, 1, 1, 1, 1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f5262c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f5263d;

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f5264e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f5263d = iArr;
        int[][] iArr2 = new int[20][];
        f5264e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i5 = 10; i5 < 20; i5++) {
            int[] iArr3 = f5263d[i5 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i6 = 0; i6 < iArr3.length; i6++) {
                iArr4[i6] = iArr3[(iArr3.length - i6) - 1];
            }
            f5264e[i5] = iArr4;
        }
    }

    public static boolean a(String str) {
        int length = str.length();
        if (length != 0) {
            int i5 = length - 1;
            if (b(str.subSequence(0, i5)) == Character.digit(str.charAt(i5), 10)) {
                return true;
            }
        }
        return false;
    }

    public static int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i5 = 0;
        for (int i6 = length - 1; i6 >= 0; i6 -= 2) {
            int charAt = charSequence.charAt(i6) - '0';
            if (charAt < 0 || charAt > 9) {
                T3.b bVar = T3.b.f3105U;
                if (T3.c.f3106S) {
                    throw new T3.b();
                }
                throw T3.b.f3105U;
            }
            i5 += charAt;
        }
        int i7 = i5 * 3;
        for (int i8 = length - 2; i8 >= 0; i8 -= 2) {
            int charAt2 = charSequence.charAt(i8) - '0';
            if (charAt2 < 0 || charAt2 > 9) {
                T3.b bVar2 = T3.b.f3105U;
                if (T3.c.f3106S) {
                    throw new T3.b();
                }
                throw T3.b.f3105U;
            }
            i7 += charAt2;
        }
        return (1000 - i7) % 10;
    }
}
