package com.google.protobuf;

/* loaded from: classes.dex */
public final class K extends L {
    @Override // com.google.protobuf.L
    public final void a(Object obj, long j9) {
        AbstractC0615b abstractC0615b = (AbstractC0615b) ((C) v0.f11403c.i(obj, j9));
        if (abstractC0615b.f11335a) {
            abstractC0615b.f11335a = false;
        }
    }

    @Override // com.google.protobuf.L
    public final void b(Object obj, long j9, Object obj2) {
        u0 u0Var = v0.f11403c;
        C c3 = (C) u0Var.i(obj, j9);
        C c9 = (C) u0Var.i(obj2, j9);
        int size = c3.size();
        int size2 = c9.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0615b) c3).f11335a) {
                c3 = c3.a(size2 + size);
            }
            c3.addAll(c9);
        }
        if (size > 0) {
            c9 = c3;
        }
        v0.o(obj, j9, c9);
    }
}
