package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class g0 {
    public static f0 a(Object obj) {
        AbstractC0641y abstractC0641y = (AbstractC0641y) obj;
        f0 f0Var = abstractC0641y.unknownFields;
        if (f0Var != f0.f5730f) {
            return f0Var;
        }
        f0 f0Var2 = new f0(0, new int[8], new Object[8], true);
        abstractC0641y.unknownFields = f0Var2;
        return f0Var2;
    }

    public static boolean b(int i5, C0630m c0630m, Object obj) {
        int i6 = c0630m.f5766b;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        AbstractC0629l abstractC0629l = (AbstractC0629l) c0630m.f5769e;
        if (i8 == 0) {
            c0630m.S(0);
            ((f0) obj).c(i7 << 3, Long.valueOf(abstractC0629l.n()));
            return true;
        }
        if (i8 == 1) {
            c0630m.S(1);
            ((f0) obj).c((i7 << 3) | 1, Long.valueOf(abstractC0629l.k()));
            return true;
        }
        if (i8 == 2) {
            ((f0) obj).c((i7 << 3) | 2, c0630m.j());
            return true;
        }
        if (i8 != 3) {
            if (i8 == 4) {
                return false;
            }
            if (i8 != 5) {
                throw C.b();
            }
            c0630m.S(5);
            ((f0) obj).c(5 | (i7 << 3), Integer.valueOf(abstractC0629l.j()));
            return true;
        }
        f0 f0Var = new f0(0, new int[8], new Object[8], true);
        int i9 = i7 << 3;
        int i10 = i9 | 4;
        int i11 = i5 + 1;
        if (i11 >= 100) {
            throw new C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0630m.b() != Integer.MAX_VALUE && b(i11, c0630m, f0Var)) {
        }
        if (i10 != c0630m.f5766b) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
        if (f0Var.f5735e) {
            f0Var.f5735e = false;
        }
        ((f0) obj).c(i9 | 3, f0Var);
        return true;
    }
}
