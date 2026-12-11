package a4;

import B.AbstractC0020i;
import X2.I3;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class g extends I3 {

    /* renamed from: T, reason: collision with root package name */
    public static final int[] f5256T = {1, 1, 1, 1};

    /* renamed from: U, reason: collision with root package name */
    public static final int[] f5257U = {3, 1, 1};

    /* renamed from: V, reason: collision with root package name */
    public static final int[][] f5258V = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5259S;

    public /* synthetic */ g(int i5) {
        this.f5259S = i5;
    }

    public static void d(boolean[] zArr, int i5, int[] iArr) {
        int length = iArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = i5 + 1;
            zArr[i5] = iArr[i6] != 0;
            i6++;
            i5 = i7;
        }
    }

    public static int e(int i5, String str) {
        int i6 = 0;
        int i7 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            i6 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i7;
            i7++;
            if (i7 > i5) {
                i7 = 1;
            }
        }
        return i6 % 47;
    }

    public static int f(int i5, String str) {
        char charAt;
        int length = str.length();
        if (i5 < length) {
            char charAt2 = str.charAt(i5);
            if (charAt2 == 241) {
                return 4;
            }
            if (charAt2 >= '0' && charAt2 <= '9') {
                int i6 = i5 + 1;
                return (i6 < length && (charAt = str.charAt(i6)) >= '0' && charAt <= '9') ? 3 : 2;
            }
        }
        return 1;
    }

    public static void g(int[] iArr, int i5) {
        for (int i6 = 0; i6 < 9; i6++) {
            int i7 = 1;
            if (((1 << (8 - i6)) & i5) != 0) {
                i7 = 2;
            }
            iArr[i6] = i7;
        }
    }

    public static void h(int[] iArr, int i5) {
        for (int i6 = 0; i6 < 9; i6++) {
            int i7 = 1;
            if (((1 << (8 - i6)) & i5) == 0) {
                i7 = 0;
            }
            iArr[i6] = i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:186:0x02a1, code lost:
    
        if (f(r6 + 3, r1) == 3) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x02a3, code lost:
    
        r13 = 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02b1, code lost:
    
        if (r15 == 2) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02bc, code lost:
    
        if (r12 == 3) goto L136;
     */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02fb  */
    @Override // X2.I3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean[] b(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1026
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a4.g.b(java.lang.String):boolean[]");
    }

    @Override // X2.I3, T3.d
    public final W3.b n(String str, int i5, EnumMap enumMap) {
        switch (this.f5259S) {
            case 0:
                if (i5 == 9) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode ITF, but got ".concat(AbstractC0020i.t(i5)));
            case 1:
                if (i5 == 5) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(AbstractC0020i.t(i5)));
            case 2:
                if (i5 == 3) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_39, but got ".concat(AbstractC0020i.t(i5)));
            default:
                if (i5 == 4) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode CODE_93, but got ".concat(AbstractC0020i.t(i5)));
        }
    }
}
