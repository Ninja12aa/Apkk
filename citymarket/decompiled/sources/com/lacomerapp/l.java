package com.lacomerapp;

/* loaded from: classes3.dex */
final class l extends m6.e implements m6.q {
    l() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new m6.k("P00AA2", "SELECT [ServicioId], [ServicioDescripcion], [ServicioHost], [ServicioBaseURL], [ServicioPort], [ServicioSecure], [ServicioName], [ServicioTimeOut], [ServicioAuthentication], [ServicioAuthenticationMetod], [ServicioAuthenticationUser], [ServicioAuthenticationPassword] FROM [Servicios] WHERE [ServicioId] = ? ORDER BY [ServicioId] ", false, 16, false, this, 1, 1, true)};
    }

    @Override // m6.q
    public void b(int i10, m6.o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((String[]) objArr[0])[0] = oVar.g(1);
        ((String[]) objArr[1])[0] = oVar.g(2);
        ((boolean[]) objArr[2])[0] = oVar.wasNull();
        ((String[]) objArr[3])[0] = oVar.g(3);
        ((boolean[]) objArr[4])[0] = oVar.wasNull();
        ((String[]) objArr[5])[0] = oVar.g(4);
        ((boolean[]) objArr[6])[0] = oVar.wasNull();
        ((int[]) objArr[7])[0] = oVar.getInt(5);
        ((boolean[]) objArr[8])[0] = oVar.wasNull();
        ((byte[]) objArr[9])[0] = oVar.getByte(6);
        ((boolean[]) objArr[10])[0] = oVar.wasNull();
        ((String[]) objArr[11])[0] = oVar.g(7);
        ((boolean[]) objArr[12])[0] = oVar.wasNull();
        ((short[]) objArr[13])[0] = oVar.getShort(8);
        ((boolean[]) objArr[14])[0] = oVar.wasNull();
        ((byte[]) objArr[15])[0] = oVar.getByte(9);
        ((boolean[]) objArr[16])[0] = oVar.wasNull();
        ((byte[]) objArr[17])[0] = oVar.getByte(10);
        ((boolean[]) objArr[18])[0] = oVar.wasNull();
        ((String[]) objArr[19])[0] = oVar.g(11);
        ((boolean[]) objArr[20])[0] = oVar.wasNull();
        ((String[]) objArr[21])[0] = oVar.g(12);
        ((boolean[]) objArr[22])[0] = oVar.wasNull();
    }

    @Override // m6.q
    public void f(int i10, m6.p pVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        pVar.a(1, (String) objArr[0], 40);
    }
}
