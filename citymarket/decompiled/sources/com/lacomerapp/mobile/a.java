package com.lacomerapp.mobile;

import m6.e;
import m6.k;
import m6.o;
import m6.p;
import m6.q;

/* loaded from: classes3.dex */
final class a extends e implements q {
    a() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new k("P00HQ2", "SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD] WHERE ([ID_PROPIEDAD] = ?) AND ([VALOR] = '1' or [VALOR] = '1.0' or UPPER([VALOR]) = 'TRUE' or UPPER([VALOR]) = 'S') ORDER BY [ID_PROPIEDAD] ", false, 16, false, this, 1, 1, true)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.g(1);
        ((String[]) objArr[1])[0] = oVar.g(2);
    }

    @Override // m6.q
    public void f(int i10, p pVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        pVar.i(1, (String) objArr[0], 25, false);
    }
}
