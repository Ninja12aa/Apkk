package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.p0;
import h2.u0;

/* loaded from: classes3.dex */
final class g extends m6.e implements m6.q {
    g() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P000I2", "scmdbuf", false, 16, false, this, 100, 1, false)};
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
        return i10 != 0 ? super.d(i10, u0Var, i11, p0Var, objArr) : j(u0Var, i11, p0Var, (String) objArr[0], (b0) objArr[1]);
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
    }

    protected Object[] j(u0 u0Var, int i10, p0 p0Var, String str, b0 b0Var) {
        StringBuffer stringBuffer = new StringBuffer();
        Object[] objArr = new Object[2];
        i(stringBuffer, "(" + d0.toValueList("sqlite", b0Var, "[ID_PROPIEDAD] IN (", ")") + ")");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD]");
        sb2.append((Object) stringBuffer);
        objArr[0] = sb2.toString() + " ORDER BY [ID_PROPIEDAD]";
        return objArr;
    }
}
