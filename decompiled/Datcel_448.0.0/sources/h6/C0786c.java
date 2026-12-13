package h6;

import V5.m;
import V5.o;
import java.util.Arrays;
import java.util.EnumMap;

/* renamed from: h6.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786c extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f12358d = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12359a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f12360b = new StringBuilder(20);

    /* renamed from: c, reason: collision with root package name */
    public final int[] f12361c = new int[9];

    public C0786c(boolean z8) {
        this.f12359a = z8;
    }

    public static int h(int[] iArr) {
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            int i10 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            for (int i11 : iArr) {
                if (i11 < i10 && i11 > i9) {
                    i10 = i11;
                }
            }
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < length; i15++) {
                int i16 = iArr[i15];
                if (i16 > i10) {
                    i13 |= 1 << ((length - 1) - i15);
                    i12++;
                    i14 += i16;
                }
            }
            if (i12 == 3) {
                for (int i17 = 0; i17 < length && i12 > 0; i17++) {
                    int i18 = iArr[i17];
                    if (i18 > i10) {
                        i12--;
                        if ((i18 << 1) >= i14) {
                            return -1;
                        }
                    }
                }
                return i13;
            }
            if (i12 <= 3) {
                return -1;
            }
            i9 = i10;
        }
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        int i10;
        char c3;
        int[] iArr = this.f12361c;
        Arrays.fill(iArr, 0);
        StringBuilder sb = this.f12360b;
        sb.setLength(0);
        int i11 = aVar.f8176b;
        int e9 = aVar.e(0);
        int length = iArr.length;
        boolean z8 = false;
        int i12 = 0;
        int i13 = e9;
        while (e9 < i11) {
            boolean z9 = true;
            if (aVar.d(e9) != z8) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i10 = 1;
                    i12++;
                } else if (h(iArr) == 148 && aVar.h(Math.max(0, i13 - ((e9 - i13) / 2)), i13)) {
                    int e10 = aVar.e(new int[]{i13, e9}[1]);
                    int i14 = aVar.f8176b;
                    while (true) {
                        h.f(e10, aVar, iArr);
                        int h9 = h(iArr);
                        if (h9 < 0) {
                            throw V5.i.f7080c;
                        }
                        int i15 = 0;
                        while (true) {
                            if (i15 < 43) {
                                if (f12358d[i15] == h9) {
                                    c3 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i15);
                                    break;
                                }
                                i15++;
                            } else {
                                if (h9 != 148) {
                                    throw V5.i.f7080c;
                                }
                                c3 = '*';
                            }
                        }
                        sb.append(c3);
                        boolean z10 = z9;
                        int i16 = e10;
                        for (int i17 : iArr) {
                            i16 += i17;
                        }
                        int e11 = aVar.e(i16);
                        if (c3 == '*') {
                            sb.setLength(sb.length() - 1);
                            int i18 = 0;
                            for (int i19 : iArr) {
                                i18 += i19;
                            }
                            int i20 = (e11 - e10) - i18;
                            if (e11 != i14 && (i20 << 1) < i18) {
                                throw V5.i.f7080c;
                            }
                            if (this.f12359a) {
                                int length2 = sb.length() - 1;
                                int i21 = 0;
                                for (int i22 = 0; i22 < length2; i22++) {
                                    i21 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb.charAt(i22));
                                }
                                if (sb.charAt(length2) != "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i21 % 43)) {
                                    throw V5.b.a();
                                }
                                sb.setLength(length2);
                            }
                            if (sb.length() == 0) {
                                throw V5.i.f7080c;
                            }
                            float f9 = (r5[z10 ? 1 : 0] + r5[0]) / 2.0f;
                            float f10 = (i18 / 2.0f) + e10;
                            float f11 = i9;
                            return new m(sb.toString(), null, new o[]{new o(f9, f11), new o(f10, f11)}, V5.a.f7045c);
                        }
                        z9 = z10 ? 1 : 0;
                        e10 = e11;
                    }
                } else {
                    i10 = 1;
                    i13 += iArr[0] + iArr[1];
                    int i23 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i23);
                    iArr[i23] = 0;
                    iArr[i12] = 0;
                    i12--;
                }
                iArr[i12] = i10;
                z8 = !z8;
            }
            e9++;
        }
        throw V5.i.f7080c;
    }
}
