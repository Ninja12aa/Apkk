package a4;

import X2.I3;

/* loaded from: classes.dex */
public final class b extends I3 {

    /* renamed from: S, reason: collision with root package name */
    public static final char[] f5246S;

    /* renamed from: T, reason: collision with root package name */
    public static final char[] f5247T = {'T', 'N', '*', 'E'};

    /* renamed from: U, reason: collision with root package name */
    public static final char[] f5248U = {'/', ':', '+', '.'};

    /* renamed from: V, reason: collision with root package name */
    public static final char f5249V;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f5246S = cArr;
        f5249V = cArr[0];
    }

    @Override // X2.I3
    public final boolean[] b(String str) {
        int i5;
        int length = str.length();
        char c6 = f5249V;
        if (length < 2) {
            str = c6 + str + c6;
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f5246S;
            boolean a3 = AbstractC0616a.a(cArr, upperCase);
            boolean a6 = AbstractC0616a.a(cArr, upperCase2);
            char[] cArr2 = f5247T;
            boolean a7 = AbstractC0616a.a(cArr2, upperCase);
            boolean a8 = AbstractC0616a.a(cArr2, upperCase2);
            if (a3) {
                if (!a6) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
            } else if (!a7) {
                if (a6 || a8) {
                    throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
                }
                str = c6 + str + c6;
            } else if (!a8) {
                throw new IllegalArgumentException("Invalid start/end guards: ".concat(str));
            }
        }
        int i6 = 20;
        for (int i7 = 1; i7 < str.length() - 1; i7++) {
            if (Character.isDigit(str.charAt(i7)) || str.charAt(i7) == '-' || str.charAt(i7) == '$') {
                i6 += 9;
            } else {
                if (!AbstractC0616a.a(f5248U, str.charAt(i7))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i7) + '\'');
                }
                i6 += 10;
            }
        }
        boolean[] zArr = new boolean[(str.length() - 1) + i6];
        int i8 = 0;
        for (int i9 = 0; i9 < str.length(); i9++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i9));
            if (i9 == 0 || i9 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i10 = 0;
            while (true) {
                char[] cArr3 = AbstractC0616a.f5244a;
                if (i10 >= cArr3.length) {
                    i5 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i10]) {
                    i5 = AbstractC0616a.f5245b[i10];
                    break;
                }
                i10++;
            }
            int i11 = 0;
            int i12 = 0;
            boolean z2 = true;
            while (i11 < 7) {
                zArr[i8] = z2;
                i8++;
                if (((i5 >> (6 - i11)) & 1) == 0 || i12 == 1) {
                    z2 = !z2;
                    i11++;
                    i12 = 0;
                } else {
                    i12++;
                }
            }
            if (i9 < str.length() - 1) {
                zArr[i8] = false;
                i8++;
            }
        }
        return zArr;
    }
}
