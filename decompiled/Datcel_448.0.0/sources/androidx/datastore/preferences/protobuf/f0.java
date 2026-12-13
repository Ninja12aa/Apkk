package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class f0 {
    public static e0 a(Object obj) {
        AbstractC0387x abstractC0387x = (AbstractC0387x) obj;
        e0 e0Var = abstractC0387x.unknownFields;
        if (e0Var != e0.f8946f) {
            return e0Var;
        }
        e0 e0Var2 = new e0(0, new int[8], new Object[8], true);
        abstractC0387x.unknownFields = e0Var2;
        return e0Var2;
    }

    public static boolean b(int i9, C0376l c0376l, Object obj) {
        int i10 = c0376l.f8983b;
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        E4.e eVar = (E4.e) c0376l.f8986e;
        if (i12 == 0) {
            c0376l.P(0);
            ((e0) obj).c(i11 << 3, Long.valueOf(eVar.v()));
            return true;
        }
        if (i12 == 1) {
            c0376l.P(1);
            ((e0) obj).c((i11 << 3) | 1, Long.valueOf(eVar.s()));
            return true;
        }
        if (i12 == 2) {
            ((e0) obj).c((i11 << 3) | 2, c0376l.h());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw B.b();
            }
            c0376l.P(5);
            ((e0) obj).c(5 | (i11 << 3), Integer.valueOf(eVar.r()));
            return true;
        }
        e0 e0Var = new e0(0, new int[8], new Object[8], true);
        int i13 = i11 << 3;
        int i14 = i13 | 4;
        int i15 = i9 + 1;
        if (i15 >= 100) {
            throw new B("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0376l.a() != Integer.MAX_VALUE && b(i15, c0376l, e0Var)) {
        }
        if (i14 != c0376l.f8983b) {
            throw new B("Protocol message end-group tag did not match expected tag.");
        }
        if (e0Var.f8951e) {
            e0Var.f8951e = false;
        }
        ((e0) obj).c(i13 | 3, e0Var);
        return true;
    }
}
