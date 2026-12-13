package h6;

import V5.m;
import V5.o;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class f extends h {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f12371b = {6, 8, 10, 12, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12372c = {1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f12373d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f12374e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a, reason: collision with root package name */
    public int f12375a = -1;

    public static int h(int[] iArr) {
        float f9 = 0.38f;
        int i9 = -1;
        for (int i10 = 0; i10 < 20; i10++) {
            float e9 = h.e(iArr, f12374e[i10], 0.5f);
            if (e9 < f9) {
                i9 = i10;
                f9 = e9;
            } else if (e9 == f9) {
                i9 = -1;
            }
        }
        if (i9 >= 0) {
            return i9 % 10;
        }
        throw V5.i.f7080c;
    }

    public static int[] i(int i9, Z5.a aVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i10 = aVar.f8176b;
        int i11 = i9;
        boolean z8 = false;
        int i12 = 0;
        while (i9 < i10) {
            if (aVar.d(i9) != z8) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (h.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i11, i9};
                    }
                    i11 += iArr2[0] + iArr2[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z8 = !z8;
            }
            i9++;
        }
        throw V5.i.f7080c;
    }

    @Override // h6.h
    public final m c(int i9, Z5.a aVar, EnumMap enumMap) {
        int[] i10;
        boolean z8;
        int i11 = aVar.f8176b;
        int e9 = aVar.e(0);
        if (e9 == i11) {
            throw V5.i.f7080c;
        }
        int[] i12 = i(e9, aVar, f12372c);
        int i13 = i12[1];
        int i14 = i12[0];
        this.f12375a = (i13 - i14) / 4;
        j(aVar, i14);
        int[][] iArr = f12373d;
        aVar.i();
        try {
            int i15 = aVar.f8176b;
            int e10 = aVar.e(0);
            if (e10 == i15) {
                throw V5.i.f7080c;
            }
            try {
                i10 = i(e10, aVar, iArr[0]);
            } catch (V5.i unused) {
                i10 = i(e10, aVar, iArr[1]);
            }
            j(aVar, i10[0]);
            int i16 = i10[0];
            int i17 = aVar.f8176b;
            i10[0] = i17 - i10[1];
            i10[1] = i17 - i16;
            aVar.i();
            StringBuilder sb = new StringBuilder(20);
            int i18 = i12[1];
            int i19 = i10[0];
            int[] iArr2 = new int[10];
            int[] iArr3 = new int[5];
            int[] iArr4 = new int[5];
            while (i18 < i19) {
                h.f(i18, aVar, iArr2);
                for (int i20 = 0; i20 < 5; i20++) {
                    int i21 = i20 * 2;
                    iArr3[i20] = iArr2[i21];
                    iArr4[i20] = iArr2[i21 + 1];
                }
                sb.append((char) (h(iArr3) + 48));
                sb.append((char) (h(iArr4) + 48));
                for (int i22 = 0; i22 < 10; i22++) {
                    i18 += iArr2[i22];
                }
            }
            String sb2 = sb.toString();
            int[] iArr5 = enumMap != null ? (int[]) enumMap.get(V5.c.f7061e) : null;
            if (iArr5 == null) {
                iArr5 = f12371b;
            }
            int length = sb2.length();
            int length2 = iArr5.length;
            int i23 = 0;
            int i24 = 0;
            while (true) {
                if (i23 >= length2) {
                    z8 = false;
                    break;
                }
                int i25 = iArr5[i23];
                if (length == i25) {
                    z8 = true;
                    break;
                }
                if (i25 > i24) {
                    i24 = i25;
                }
                i23++;
            }
            if (!z8 && length > i24) {
                z8 = true;
            }
            if (!z8) {
                throw V5.e.a();
            }
            float f9 = i9;
            return new m(sb2, null, new o[]{new o(i12[1], f9), new o(i10[0], f9)}, V5.a.f7051v);
        } catch (Throwable th) {
            aVar.i();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Z5.a aVar, int i9) {
        int i10 = this.f12375a * 10;
        if (i10 >= i9) {
            i10 = i9;
        }
        for (int i11 = i9 - 1; i10 > 0 && i11 >= 0 && !aVar.d(i11); i11--) {
            i10--;
        }
        throw V5.i.f7080c;
    }
}
