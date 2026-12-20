package com.lacomerapp;

/* loaded from: classes3.dex */
final class t extends m6.e implements m6.q {
    t() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00GB2", "SELECT [StoreId], [StoreVal], [StoreSucId] FROM [Store] WHERE [StoreId] = ? ORDER BY [StoreId] ", false, 16, false, this, 100, 0, false)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.f(1, 150);
        ((String[]) objArr[1])[0] = oVar.j(2);
        ((boolean[]) objArr[2])[0] = oVar.wasNull();
        ((int[]) objArr[3])[0] = oVar.getInt(3);
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        pVar.c(1, (String) objArr[0], 150);
    }
}
