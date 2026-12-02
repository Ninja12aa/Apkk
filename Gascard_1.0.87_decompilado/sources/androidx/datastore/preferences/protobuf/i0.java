package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i0 {
    public abstract j0 a(Object obj);

    public final boolean b(int i6, C0689l c0689l, Object obj) {
        int i7 = c0689l.f5938b;
        int i8 = i7 >>> 3;
        int i9 = i7 & 7;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4) {
                            return false;
                        }
                        if (i9 == 5) {
                            c0689l.w(5);
                            ((j0) obj).c(5 | (i8 << 3), Integer.valueOf(c0689l.f5937a.r()));
                            return true;
                        }
                        throw E.b();
                    }
                    j0 j0Var = new j0(0, new int[8], new Object[8], true);
                    int i10 = i8 << 3;
                    int i11 = i10 | 4;
                    int i12 = i6 + 1;
                    if (i12 >= 100) {
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    while (c0689l.a() != Integer.MAX_VALUE && b(i12, c0689l, j0Var)) {
                    }
                    if (i11 == c0689l.f5938b) {
                        if (j0Var.f5935e) {
                            j0Var.f5935e = false;
                        }
                        ((j0) obj).c(i10 | 3, j0Var);
                        return true;
                    }
                    throw new IOException("Protocol message end-group tag did not match expected tag.");
                }
                ((j0) obj).c((i8 << 3) | 2, c0689l.e());
                return true;
            }
            c0689l.w(1);
            ((j0) obj).c((i8 << 3) | 1, Long.valueOf(c0689l.f5937a.s()));
            return true;
        }
        c0689l.w(0);
        ((j0) obj).c(i8 << 3, Long.valueOf(c0689l.f5937a.v()));
        return true;
    }
}
