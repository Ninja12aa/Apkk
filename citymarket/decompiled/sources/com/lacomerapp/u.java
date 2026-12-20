package com.lacomerapp;

import m6.w;

/* loaded from: classes3.dex */
final class u extends m6.e implements m6.q {
    u() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new w("P00GA2", "UPDATE [Store] SET [StoreVal]=?  WHERE [StoreId] = ?", 16), new w("P00GA3", "INSERT INTO [Store]([StoreId], [StoreSucId], [StoreVal], [StoreNow], [StoreVN]) VALUES(?, ?, ?, '0001-01-01 00:00:00.0', '')", 16)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
        if (i10 == 0) {
            if (((Boolean) objArr[0]).booleanValue()) {
                pVar.setNull(1, -1);
            } else {
                pVar.h(1, (String) objArr[1]);
            }
            pVar.c(2, (String) objArr[2], 150);
            return;
        }
        if (i10 != 1) {
            return;
        }
        pVar.c(1, (String) objArr[0], 150);
        pVar.setInt(2, ((Number) objArr[1]).intValue());
        if (((Boolean) objArr[2]).booleanValue()) {
            pVar.setNull(3, -1);
        } else {
            pVar.h(3, (String) objArr[3]);
        }
    }
}
