package F4;

import O2.A0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends A0 {

    /* renamed from: H, reason: collision with root package name */
    public static final char[] f997H;

    /* renamed from: L, reason: collision with root package name */
    public static final char[] f998L = {'T', 'N', '*', 'E'};

    /* renamed from: M, reason: collision with root package name */
    public static final char[] f999M = {'/', ':', '+', '.'};

    /* renamed from: Q, reason: collision with root package name */
    public static final char f1000Q;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f997H = cArr;
        f1000Q = cArr[0];
    }

    @Override // O2.A0
    public final boolean[] b(String str) {
        int i6;
        int length = str.length();
        char c6 = f1000Q;
        if (length < 2) {
            str = c6 + str + c6;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f997H;
            boolean a6 = a.a(cArr, upperCase);
            boolean a7 = a.a(cArr, upperCase2);
            char[] cArr2 = f998L;
            boolean a8 = a.a(cArr2, upperCase);
            boolean a9 = a.a(cArr2, upperCase2);
            if (a6) {
                if (!a7) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (a8) {
                if (!a9) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!a7 && !a9) {
                str = c6 + str + c6;
            } else {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i7 = 20;
        for (int i8 = 1; i8 < str.length() - 1; i8++) {
            if (!Character.isDigit(str.charAt(i8)) && str.charAt(i8) != '-' && str.charAt(i8) != '$') {
                if (a.a(f999M, str.charAt(i8))) {
                    i7 += 10;
                } else {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i8) + '\'');
                }
            } else {
                i7 += 9;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i7];
        int i9 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i10));
            if (i10 == 0 || i10 == str.length() - 1) {
                if (upperCase3 != '*') {
                    if (upperCase3 != 'E') {
                        if (upperCase3 != 'N') {
                            if (upperCase3 == 'T') {
                                upperCase3 = 'A';
                            }
                        } else {
                            upperCase3 = 'B';
                        }
                    } else {
                        upperCase3 = 'D';
                    }
                } else {
                    upperCase3 = 'C';
                }
            }
            int i11 = 0;
            while (true) {
                char[] cArr3 = a.f995a;
                if (i11 < cArr3.length) {
                    if (upperCase3 == cArr3[i11]) {
                        i6 = a.f996b[i11];
                        break;
                    }
                    i11++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            int i12 = 0;
            int i13 = 0;
            boolean z3 = true;
            while (i12 < 7) {
                zArr[i9] = z3;
                i9++;
                if (((i6 >> (6 - i12)) & 1) != 0 && i13 != 1) {
                    i13++;
                } else {
                    z3 = !z3;
                    i12++;
                    i13 = 0;
                }
            }
            if (i10 < str.length() - 1) {
                zArr[i9] = false;
                i9++;
            }
        }
        return zArr;
    }
}
