package F4;

import O2.AbstractC0404z0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i extends AbstractC0404z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f1011a = {1, 1, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f1012b = {1, 1, 1, 1, 1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f1013c = {1, 1, 1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f1014d;

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f1015e;

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f1014d = iArr;
        int[][] iArr2 = new int[20];
        f1015e = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i6 = 10; i6 < 20; i6++) {
            int[] iArr3 = f1014d[i6 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i7 = 0; i7 < iArr3.length; i7++) {
                iArr4[i7] = iArr3[(iArr3.length - i7) - 1];
            }
            f1015e[i6] = iArr4;
        }
    }

    public static boolean a(String str) {
        int length = str.length();
        if (length != 0) {
            int i6 = length - 1;
            if (b(str.subSequence(0, i6)) == Character.digit(str.charAt(i6), 10)) {
                return true;
            }
        }
        return false;
    }

    public static int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i6 = 0;
        for (int i7 = length - 1; i7 >= 0; i7 -= 2) {
            int charAt = charSequence.charAt(i7) - '0';
            if (charAt >= 0 && charAt <= 9) {
                i6 += charAt;
            } else {
                throw y4.c.a();
            }
        }
        int i8 = i6 * 3;
        for (int i9 = length - 2; i9 >= 0; i9 -= 2) {
            int charAt2 = charSequence.charAt(i9) - '0';
            if (charAt2 >= 0 && charAt2 <= 9) {
                i8 += charAt2;
            } else {
                throw y4.c.a();
            }
        }
        return (1000 - i8) % 10;
    }
}
