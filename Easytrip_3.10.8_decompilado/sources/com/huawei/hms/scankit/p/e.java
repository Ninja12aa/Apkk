package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.List;

/* compiled from: AlignmentPatternFinder.java */
/* loaded from: classes5.dex */
final class e {
    private final s a;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final float g;
    private final v6 i;
    private final List<d> b = new ArrayList(5);
    private final int[] h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(s sVar, int i, int i2, int i3, int i4, float f, v6 v6Var) {
        this.a = sVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = f;
        this.i = v6Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d a() throws a {
        d a;
        int i = this.c;
        int i2 = this.f;
        int i3 = this.e + i;
        int i4 = this.d + (i2 / 2);
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            int[] iArr = {0, 0, 0};
            int i7 = i;
            while (i7 < i3 && !this.a.b(i7, i6)) {
                i7++;
            }
            d a2 = a(i6, i7, i3, iArr);
            if (a2 != null) {
                return a2;
            }
            if (a(iArr) && (a = a(iArr, i6, i3)) != null) {
                return a;
            }
        }
        if (!this.b.isEmpty()) {
            return this.b.get(0);
        }
        throw a.a();
    }

    private d a(int i, int i2, int i3, int[] iArr) {
        d a;
        int i4 = 0;
        while (i2 < i3) {
            if (!this.a.b(i2, i)) {
                if (i4 == 1) {
                    i4++;
                }
                iArr[i4] = iArr[i4] + 1;
            } else if (i4 == 1) {
                iArr[1] = iArr[1] + 1;
            } else if (i4 == 2) {
                if (a(iArr) && (a = a(iArr, i, i2)) != null) {
                    return a;
                }
                iArr[0] = iArr[2];
                iArr[1] = 1;
                iArr[2] = 0;
                i4 = 1;
            } else {
                i4++;
                iArr[i4] = iArr[i4] + 1;
            }
            i2++;
        }
        return null;
    }

    private static float a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    private boolean a(int[] iArr) {
        float f = this.g;
        float f2 = (3.0f * f) / 4.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    private float a(int i, int i2, int i3, int i4) {
        int i5;
        s sVar = this.a;
        int c = sVar.c();
        int[] iArr = this.h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i6 = i;
        while (i6 >= 0 && sVar.b(i2, i6)) {
            int i7 = iArr[1];
            if (i7 > i3) {
                break;
            }
            iArr[1] = i7 + 1;
            i6--;
        }
        if (i6 < 0 || iArr[1] > i3) {
            return Float.NaN;
        }
        while (i6 >= 0 && !sVar.b(i2, i6)) {
            int i8 = iArr[0];
            if (i8 > i3) {
                break;
            }
            iArr[0] = i8 + 1;
            i6--;
        }
        if (iArr[0] > i3) {
            return Float.NaN;
        }
        int i9 = i + 1;
        while (i9 < c && sVar.b(i2, i9)) {
            int i10 = iArr[1];
            if (i10 > i3) {
                break;
            }
            iArr[1] = i10 + 1;
            i9++;
        }
        if (i9 == c || iArr[1] > i3) {
            return Float.NaN;
        }
        while (i9 < c && !sVar.b(i2, i9)) {
            int i11 = iArr[2];
            if (i11 > i3) {
                break;
            }
            iArr[2] = i11 + 1;
            i9++;
        }
        int i12 = iArr[2];
        if (i12 <= i3 && (i5 = iArr[0] + iArr[1] + i12) < i4 * 3 && i5 * 3 > i4 && a(iArr)) {
            return a(iArr, i9);
        }
        return Float.NaN;
    }

    private d a(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float a = a(iArr, i2);
        float a2 = a(i, (int) a, iArr[1] * 3, i3);
        if (Float.isNaN(a2)) {
            return null;
        }
        float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (d dVar : this.b) {
            if (dVar.b(f, a2, a)) {
                return dVar.c(a2, a, f);
            }
        }
        d dVar2 = new d(a, a2, f);
        this.b.add(dVar2);
        v6 v6Var = this.i;
        if (v6Var == null) {
            return null;
        }
        v6Var.a(dVar2);
        return null;
    }
}
