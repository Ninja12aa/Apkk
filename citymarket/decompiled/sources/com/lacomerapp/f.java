package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.p0;
import h2.u0;

/* loaded from: classes3.dex */
final class f extends m6.e implements m6.q {
    f() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00GN2", "scmdbuf", false, 16, false, this, 100, 1, false)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.g(1);
        ((String[]) objArr[1])[0] = oVar.g(2);
    }

    @Override // m6.e, m6.m
    public Object[] d(int i10, u0 u0Var, int i11, p0 p0Var, Object[] objArr) {
        return i10 != 0 ? super.d(i10, u0Var, i11, p0Var, objArr) : j(u0Var, i11, p0Var, (String) objArr[0], (b0) objArr[1], (String) objArr[2]);
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
    }

    protected Object[] j(u0 u0Var, int i10, p0 p0Var, String str, b0 b0Var, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        Object[] objArr = new Object[2];
        i(stringBuffer, "(" + d0.toValueList("sqlite", b0Var, "[ID_PROPIEDAD] IN (", ")") + ")");
        i(stringBuffer, "([VALOR] = '1' or UPPER([VALOR]) = 'TRUE')");
        objArr[0] = ("SELECT [VALOR], [ID_PROPIEDAD] FROM [BACK_TC_PROPIEDAD]" + ((Object) stringBuffer)) + " ORDER BY [ID_PROPIEDAD]";
        return objArr;
    }
}
