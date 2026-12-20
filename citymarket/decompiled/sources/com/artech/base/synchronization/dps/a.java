package com.artech.base.synchronization.dps;

import java.util.UUID;
import m6.e;
import m6.o;
import m6.p;
import m6.q;
import m6.w;

/* loaded from: classes.dex */
final class a extends e implements q {
    a() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new w("P00082", "DELETE FROM [GxPendingEvent]  WHERE [PendingEventId] = ?", 16)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
    }

    @Override // m6.q
    public void f(int i10, p pVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        pVar.p(1, (UUID) objArr[0]);
    }
}
