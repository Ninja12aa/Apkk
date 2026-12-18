package c6;

import okio.v0;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class f {
    public static final int a(int[] iArr, int i6, int i7, int i8) {
        s5.h.f(iArr, "<this>");
        int i9 = i8 - 1;
        while (i7 <= i9) {
            int i10 = (i7 + i9) >>> 1;
            int i11 = iArr[i10];
            if (i11 < i6) {
                i7 = i10 + 1;
            } else if (i11 > i6) {
                i9 = i10 - 1;
            } else {
                return i10;
            }
        }
        return (-i7) - 1;
    }

    public static final int b(v0 v0Var, int i6) {
        s5.h.f(v0Var, "<this>");
        int a7 = a(v0Var.H(), i6 + 1, 0, v0Var.I().length);
        if (a7 >= 0) {
            return a7;
        }
        return ~a7;
    }
}
