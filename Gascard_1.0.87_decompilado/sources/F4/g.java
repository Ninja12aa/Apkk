package F4;

import O2.A0;
import java.util.EnumMap;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends A0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1006H;

    public /* synthetic */ g(int i6) {
        this.f1006H = i6;
    }

    @Override // O2.A0
    public final boolean[] b(String str) {
        switch (this.f1006H) {
            case 0:
                int length = str.length();
                if (length != 12) {
                    if (length == 13) {
                        try {
                            if (!i.a(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (y4.c unused) {
                            throw new IllegalArgumentException("Illegal contents");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                    }
                } else {
                    try {
                        str = str + i.b(str);
                    } catch (y4.c e5) {
                        throw new IllegalArgumentException(e5);
                    }
                }
                int i6 = f.f1004f[Character.digit(str.charAt(0), 10)];
                boolean[] zArr = new boolean[95];
                int a6 = A0.a(zArr, 0, i.f1011a, true);
                for (int i7 = 1; i7 <= 6; i7++) {
                    int digit = Character.digit(str.charAt(i7), 10);
                    if (((i6 >> (6 - i7)) & 1) == 1) {
                        digit += 10;
                    }
                    a6 += A0.a(zArr, a6, i.f1015e[digit], false);
                }
                int a7 = A0.a(zArr, a6, i.f1012b, false) + a6;
                for (int i8 = 7; i8 <= 12; i8++) {
                    a7 += A0.a(zArr, a7, i.f1014d[Character.digit(str.charAt(i8), 10)], true);
                }
                A0.a(zArr, a7, i.f1011a, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 != 7) {
                    if (length2 == 8) {
                        try {
                            if (!i.a(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (y4.c unused2) {
                            throw new IllegalArgumentException("Illegal contents");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                } else {
                    try {
                        str = str + i.b(str);
                    } catch (y4.c e6) {
                        throw new IllegalArgumentException(e6);
                    }
                }
                boolean[] zArr2 = new boolean[67];
                int a8 = A0.a(zArr2, 0, i.f1011a, true);
                for (int i9 = 0; i9 <= 3; i9++) {
                    a8 += A0.a(zArr2, a8, i.f1014d[Character.digit(str.charAt(i9), 10)], false);
                }
                int a9 = A0.a(zArr2, a8, i.f1012b, false) + a8;
                for (int i10 = 4; i10 <= 7; i10++) {
                    a9 += A0.a(zArr2, a9, i.f1014d[Character.digit(str.charAt(i10), 10)], true);
                }
                A0.a(zArr2, a9, i.f1011a, true);
                return zArr2;
            default:
                int length3 = str.length();
                if (length3 != 7) {
                    if (length3 == 8) {
                        try {
                            if (!i.a(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (y4.c unused3) {
                            throw new IllegalArgumentException("Illegal contents");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                    }
                } else {
                    try {
                        str = str + i.b(f.c(str));
                    } catch (y4.c e7) {
                        throw new IllegalArgumentException(e7);
                    }
                }
                int digit2 = Character.digit(str.charAt(0), 10);
                if (digit2 != 0 && digit2 != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i11 = f.f1005g[digit2][Character.digit(str.charAt(7), 10)];
                boolean[] zArr3 = new boolean[51];
                int a10 = A0.a(zArr3, 0, i.f1011a, true);
                for (int i12 = 1; i12 <= 6; i12++) {
                    int digit3 = Character.digit(str.charAt(i12), 10);
                    if (((i11 >> (6 - i12)) & 1) == 1) {
                        digit3 += 10;
                    }
                    a10 += A0.a(zArr3, a10, i.f1015e[digit3], false);
                }
                A0.a(zArr3, a10, i.f1013c, false);
                return zArr3;
        }
    }

    @Override // O2.A0
    public final int c() {
        return 9;
    }

    @Override // O2.A0, y4.f
    public final B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        switch (this.f1006H) {
            case 0:
                if (enumC1927a == EnumC1927a.EAN_13) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(enumC1927a)));
            case 1:
                if (enumC1927a == EnumC1927a.EAN_8) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(enumC1927a)));
            default:
                if (enumC1927a == EnumC1927a.UPC_E) {
                    return super.i(str, enumC1927a, enumMap);
                }
                throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(enumC1927a)));
        }
    }
}
