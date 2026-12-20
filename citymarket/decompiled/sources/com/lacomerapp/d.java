package com.lacomerapp;

import java.util.Date;
import m6.w;

/* loaded from: classes3.dex */
final class d extends m6.e implements m6.q {
    d() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00N92", "SELECT [StoreId], [StoreSucId], [StoreVal], [StoreVN], [StoreNow] FROM [Store] WHERE [StoreId] = ? and [StoreSucId] = ? ORDER BY [StoreId], [StoreSucId] ", true, 16, false, this, 1, 0, true), new w("P00N93", "UPDATE [Store] SET [StoreVal]=?, [StoreVN]=?, [StoreNow]=?  WHERE [StoreId] = ? AND [StoreSucId] = ?", 16), new w("P00N94", "INSERT INTO [Store]([StoreId], [StoreSucId], [StoreVal], [StoreNow], [StoreVN]) VALUES(?, ?, ?, ?, ?)", 16)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.f(1, 150);
        ((int[]) objArr[1])[0] = oVar.getInt(2);
        ((String[]) objArr[2])[0] = oVar.j(3);
        ((boolean[]) objArr[3])[0] = oVar.wasNull();
        ((String[]) objArr[4])[0] = oVar.g(4);
        ((boolean[]) objArr[5])[0] = oVar.wasNull();
        ((Date[]) objArr[6])[0] = oVar.k(5);
        ((boolean[]) objArr[7])[0] = oVar.wasNull();
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
        if (i10 == 0) {
            pVar.c(1, (String) objArr[0], 150);
            pVar.setLong(2, ((Number) objArr[1]).longValue());
            return;
        }
        if (i10 == 1) {
            if (((Boolean) objArr[0]).booleanValue()) {
                pVar.setNull(1, -1);
            } else {
                pVar.h(1, (String) objArr[1]);
            }
            if (((Boolean) objArr[2]).booleanValue()) {
                pVar.setNull(2, 12);
            } else {
                pVar.a(2, (String) objArr[3], 40);
            }
            if (((Boolean) objArr[4]).booleanValue()) {
                pVar.setNull(3, 93);
            } else {
                pVar.e(3, (Date) objArr[5], false);
            }
            pVar.c(4, (String) objArr[6], 150);
            pVar.setInt(5, ((Number) objArr[7]).intValue());
            return;
        }
        if (i10 != 2) {
            return;
        }
        pVar.c(1, (String) objArr[0], 150);
        pVar.setInt(2, ((Number) objArr[1]).intValue());
        if (((Boolean) objArr[2]).booleanValue()) {
            pVar.setNull(3, -1);
        } else {
            pVar.h(3, (String) objArr[3]);
        }
        if (((Boolean) objArr[4]).booleanValue()) {
            pVar.setNull(4, 93);
        } else {
            pVar.e(4, (Date) objArr[5], false);
        }
        if (((Boolean) objArr[6]).booleanValue()) {
            pVar.setNull(5, 12);
        } else {
            pVar.a(5, (String) objArr[7], 40);
        }
    }
}
