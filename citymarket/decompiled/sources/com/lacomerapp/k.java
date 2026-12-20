package com.lacomerapp;

/* loaded from: classes3.dex */
final class k extends m6.e implements m6.q {
    k() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00I42", "SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD] WHERE [ID_PROPIEDAD] IN ('FP_MSG_AGREGARTARJETA','MSG_SALIRFP_ELIMINA_CUPON','ACT_MSG_ELIMCUPON_SALIR','MSG_ALTA_BBVA','MSG_PAGAR_BBVA','IMG_AYUDA_MONE','PREFIJO_MONEDERO') ORDER BY [ID_PROPIEDAD] ", false, 16, false, this, 100, 1, false)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.g(1);
        ((String[]) objArr[1])[0] = oVar.g(2);
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
    }
}
