package com.google.crypto.tink.shaded.protobuf;

import androidx.datastore.preferences.protobuf.C0376l;

/* loaded from: classes.dex */
public final class h0 {
    public static g0 a(Object obj) {
        AbstractC0607x abstractC0607x = (AbstractC0607x) obj;
        g0 g0Var = abstractC0607x.unknownFields;
        if (g0Var != g0.f10861f) {
            return g0Var;
        }
        g0 c3 = g0.c();
        abstractC0607x.unknownFields = c3;
        return c3;
    }

    public static boolean b(Object obj, C0376l c0376l) {
        int i9 = c0376l.f8983b;
        int i10 = i9 >>> 3;
        int i11 = i9 & 7;
        E4.e eVar = (E4.e) c0376l.f8986e;
        if (i11 == 0) {
            c0376l.P(0);
            ((g0) obj).d(i10 << 3, Long.valueOf(eVar.v()));
            return true;
        }
        if (i11 == 1) {
            c0376l.P(1);
            ((g0) obj).d((i10 << 3) | 1, Long.valueOf(eVar.s()));
            return true;
        }
        if (i11 == 2) {
            ((g0) obj).d((i10 << 3) | 2, c0376l.i());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw D.c();
            }
            c0376l.P(5);
            ((g0) obj).d((i10 << 3) | 5, Integer.valueOf(eVar.r()));
            return true;
        }
        g0 c3 = g0.c();
        int i12 = i10 << 3;
        int i13 = i12 | 4;
        while (c0376l.a() != Integer.MAX_VALUE && b(c3, c0376l)) {
        }
        if (i13 != c0376l.f8983b) {
            throw new D("Protocol message end-group tag did not match expected tag.");
        }
        c3.f10866e = false;
        ((g0) obj).d(i12 | 3, c3);
        return true;
    }
}
