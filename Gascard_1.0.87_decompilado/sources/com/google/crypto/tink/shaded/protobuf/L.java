package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L extends M {
    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final void a(long j, Object obj) {
        ((AbstractC0874b) ((E) u0.f7068c.i(j, obj))).f7000H = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final void b(long j, Object obj, Object obj2) {
        t0 t0Var = u0.f7068c;
        E e5 = (E) t0Var.i(j, obj);
        E e6 = (E) t0Var.i(j, obj2);
        int size = e5.size();
        int size2 = e6.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0874b) e5).f7000H) {
                e5 = e5.o(size2 + size);
            }
            e5.addAll(e6);
        }
        if (size > 0) {
            e6 = e5;
        }
        u0.p(j, obj, e6);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public final List c(long j, Object obj) {
        int i6;
        E e5 = (E) u0.f7068c.i(j, obj);
        if (!((AbstractC0874b) e5).f7000H) {
            int size = e5.size();
            if (size == 0) {
                i6 = 10;
            } else {
                i6 = size * 2;
            }
            E o6 = e5.o(i6);
            u0.p(j, obj, o6);
            return o6;
        }
        return e5;
    }
}
