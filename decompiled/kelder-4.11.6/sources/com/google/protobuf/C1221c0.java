package com.google.protobuf;

import java.util.List;

/* renamed from: com.google.protobuf.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221c0 extends AbstractC1223d0 {
    @Override // com.google.protobuf.AbstractC1223d0
    public final void a(long j, Object obj) {
        AbstractC1222d abstractC1222d = (AbstractC1222d) ((U) R0.f8292c.k(j, obj));
        if (abstractC1222d.f8334S) {
            abstractC1222d.f8334S = false;
        }
    }

    @Override // com.google.protobuf.AbstractC1223d0
    public final void b(long j, Object obj, Object obj2) {
        Q0 q0 = R0.f8292c;
        U u3 = (U) q0.k(j, obj);
        U u5 = (U) q0.k(j, obj2);
        int size = u3.size();
        int size2 = u5.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC1222d) u3).f8334S) {
                u3 = u3.d(size2 + size);
            }
            u3.addAll(u5);
        }
        if (size > 0) {
            u5 = u3;
        }
        R0.p(j, obj, u5);
    }

    @Override // com.google.protobuf.AbstractC1223d0
    public final List c(long j, Object obj) {
        U u3 = (U) R0.f8292c.k(j, obj);
        if (((AbstractC1222d) u3).f8334S) {
            return u3;
        }
        int size = u3.size();
        U d4 = u3.d(size == 0 ? 10 : size * 2);
        R0.p(j, obj, d4);
        return d4;
    }
}
