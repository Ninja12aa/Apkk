package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;

/* loaded from: classes.dex */
public final class J0 {
    public static I0 a(Object obj) {
        I i5 = (I) obj;
        I0 i02 = i5.unknownFields;
        if (i02 != I0.f8276f) {
            return i02;
        }
        I0 i03 = new I0();
        i5.unknownFields = i03;
        return i03;
    }

    public static boolean b(int i5, C0630m c0630m, Object obj) {
        int i6 = c0630m.f5766b;
        int i7 = i6 >>> 3;
        int i8 = i6 & 7;
        AbstractC1244o abstractC1244o = (AbstractC1244o) c0630m.f5769e;
        if (i8 == 0) {
            c0630m.S(0);
            ((I0) obj).f(i7 << 3, Long.valueOf(abstractC1244o.r()));
            return true;
        }
        if (i8 == 1) {
            c0630m.S(1);
            ((I0) obj).f((i7 << 3) | 1, Long.valueOf(abstractC1244o.o()));
            return true;
        }
        if (i8 == 2) {
            ((I0) obj).f((i7 << 3) | 2, c0630m.k());
            return true;
        }
        if (i8 != 3) {
            if (i8 == 4) {
                return false;
            }
            if (i8 != 5) {
                throw X.c();
            }
            c0630m.S(5);
            ((I0) obj).f(5 | (i7 << 3), Integer.valueOf(abstractC1244o.n()));
            return true;
        }
        I0 i02 = new I0();
        int i9 = i7 << 3;
        int i10 = i9 | 4;
        int i11 = i5 + 1;
        if (i11 >= 100) {
            throw new X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (c0630m.b() != Integer.MAX_VALUE && b(i11, c0630m, i02)) {
        }
        if (i10 != c0630m.f5766b) {
            throw new X("Protocol message end-group tag did not match expected tag.");
        }
        if (i02.f8281e) {
            i02.f8281e = false;
        }
        ((I0) obj).f(i9 | 3, i02);
        return true;
    }
}
