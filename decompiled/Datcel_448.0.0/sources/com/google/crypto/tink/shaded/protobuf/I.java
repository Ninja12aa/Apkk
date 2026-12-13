package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* loaded from: classes.dex */
public final class I extends J {
    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void a(Object obj, long j9) {
        ((AbstractC0586b) ((A) p0.f10902c.i(obj, j9))).f10841a = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final void b(Object obj, long j9, Object obj2) {
        o0 o0Var = p0.f10902c;
        A a2 = (A) o0Var.i(obj, j9);
        A a4 = (A) o0Var.i(obj2, j9);
        int size = a2.size();
        int size2 = a4.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0586b) a2).f10841a) {
                a2 = a2.a(size2 + size);
            }
            a2.addAll(a4);
        }
        if (size > 0) {
            a4 = a2;
        }
        p0.p(obj, j9, a4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.J
    public final List c(Object obj, long j9) {
        A a2 = (A) p0.f10902c.i(obj, j9);
        if (((AbstractC0586b) a2).f10841a) {
            return a2;
        }
        int size = a2.size();
        A a4 = a2.a(size == 0 ? 10 : size * 2);
        p0.p(obj, j9, a4);
        return a4;
    }
}
