package a4;

import B.AbstractC0020i;
import X2.I3;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class f extends I3 {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5255S;

    public /* synthetic */ f(int i5) {
        this.f5255S = i5;
    }

    @Override // X2.I3
    public final boolean[] b(String str) {
        switch (this.f5255S) {
            case 0:
                int length = str.length();
                if (length == 12) {
                    try {
                        str = str + h.b(str);
                    } catch (T3.b e6) {
                        throw new IllegalArgumentException(e6);
                    }
                } else {
                    if (length != 13) {
                        throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                    }
                    try {
                        if (!h.a(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (T3.b unused) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int i5 = e.f5253f[Character.digit(str.charAt(0), 10)];
                boolean[] zArr = new boolean[95];
                int a3 = I3.a(zArr, 0, h.f5260a, true);
                for (int i6 = 1; i6 <= 6; i6++) {
                    int digit = Character.digit(str.charAt(i6), 10);
                    if (((i5 >> (6 - i6)) & 1) == 1) {
                        digit += 10;
                    }
                    a3 += I3.a(zArr, a3, h.f5264e[digit], false);
                }
                int a6 = I3.a(zArr, a3, h.f5261b, false) + a3;
                for (int i7 = 7; i7 <= 12; i7++) {
                    a6 += I3.a(zArr, a6, h.f5263d[Character.digit(str.charAt(i7), 10)], true);
                }
                I3.a(zArr, a6, h.f5260a, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 == 7) {
                    try {
                        str = str + h.b(str);
                    } catch (T3.b e7) {
                        throw new IllegalArgumentException(e7);
                    }
                } else {
                    if (length2 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                    try {
                        if (!h.a(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (T3.b unused2) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                boolean[] zArr2 = new boolean[67];
                int a7 = I3.a(zArr2, 0, h.f5260a, true);
                for (int i8 = 0; i8 <= 3; i8++) {
                    a7 += I3.a(zArr2, a7, h.f5263d[Character.digit(str.charAt(i8), 10)], false);
                }
                int a8 = I3.a(zArr2, a7, h.f5261b, false) + a7;
                for (int i9 = 4; i9 <= 7; i9++) {
                    a8 += I3.a(zArr2, a8, h.f5263d[Character.digit(str.charAt(i9), 10)], true);
                }
                I3.a(zArr2, a8, h.f5260a, true);
                return zArr2;
            default:
                int length3 = str.length();
                if (length3 == 7) {
                    try {
                        str = str + h.b(e.c(str));
                    } catch (T3.b e8) {
                        throw new IllegalArgumentException(e8);
                    }
                } else {
                    if (length3 != 8) {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                    }
                    try {
                        if (!h.a(str)) {
                            throw new IllegalArgumentException("Contents do not pass checksum");
                        }
                    } catch (T3.b unused3) {
                        throw new IllegalArgumentException("Illegal contents");
                    }
                }
                int digit2 = Character.digit(str.charAt(0), 10);
                if (digit2 != 0 && digit2 != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i10 = e.f5254g[digit2][Character.digit(str.charAt(7), 10)];
                boolean[] zArr3 = new boolean[51];
                int a9 = I3.a(zArr3, 0, h.f5260a, true);
                for (int i11 = 1; i11 <= 6; i11++) {
                    int digit3 = Character.digit(str.charAt(i11), 10);
                    if (((i10 >> (6 - i11)) & 1) == 1) {
                        digit3 += 10;
                    }
                    a9 += I3.a(zArr3, a9, h.f5264e[digit3], false);
                }
                I3.a(zArr3, a9, h.f5262c, false);
                return zArr3;
        }
    }

    @Override // X2.I3
    public final int c() {
        return 9;
    }

    @Override // X2.I3, T3.d
    public final W3.b n(String str, int i5, EnumMap enumMap) {
        switch (this.f5255S) {
            case 0:
                if (i5 == 8) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(AbstractC0020i.t(i5)));
            case 1:
                if (i5 == 7) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(AbstractC0020i.t(i5)));
            default:
                if (i5 == 16) {
                    return super.n(str, i5, enumMap);
                }
                throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(AbstractC0020i.t(i5)));
        }
    }
}
