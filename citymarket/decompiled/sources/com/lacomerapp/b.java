package com.lacomerapp;

import java.util.Date;

/* loaded from: classes3.dex */
final class b extends m6.e implements m6.q {
    b() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00N82", "SELECT [StoreId], [StoreSucId], [StoreVN], [StoreNow], [StoreVal] FROM [Store] WHERE [StoreId] = ? and [StoreSucId] = ? ORDER BY [StoreId], [StoreSucId] ", false, 16, false, this, 1, 0, true)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.f(1, 150);
        ((int[]) objArr[1])[0] = oVar.getInt(2);
        ((String[]) objArr[2])[0] = oVar.g(3);
        ((boolean[]) objArr[3])[0] = oVar.wasNull();
        ((Date[]) objArr[4])[0] = oVar.k(4);
        ((boolean[]) objArr[5])[0] = oVar.wasNull();
        ((String[]) objArr[6])[0] = oVar.j(5);
        ((boolean[]) objArr[7])[0] = oVar.wasNull();
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        pVar.c(1, (String) objArr[0], 150);
        pVar.setLong(2, ((Number) objArr[1]).longValue());
    }
}
