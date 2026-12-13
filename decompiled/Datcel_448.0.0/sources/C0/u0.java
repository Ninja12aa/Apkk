package C0;

import v0.C1372o;

/* loaded from: classes.dex */
public interface u0 {
    static int A(int i9, int i10, int i11, int i12) {
        return i9 | i10 | i11 | 128 | i12;
    }

    static boolean p(int i9, boolean z8) {
        int i10 = i9 & 7;
        if (i10 != 4) {
            return z8 && i10 == 3;
        }
        return true;
    }

    int e(C1372o c1372o);

    int g();

    String getName();

    int o();

    default void h() {
    }

    default void j(V0.p pVar) {
    }
}
