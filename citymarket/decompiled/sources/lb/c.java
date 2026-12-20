package lb;

import aa.k;
import kb.a0;

/* loaded from: classes3.dex */
public abstract class c {
    public static final int a(int[] iArr, int i10, int i11, int i12) {
        k.f(iArr, "$this$binarySearch");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final int b(a0 a0Var, int i10) {
        k.f(a0Var, "$this$segment");
        int a10 = a(a0Var.B(), i10 + 1, 0, a0Var.D().length);
        return a10 >= 0 ? a10 : ~a10;
    }
}
