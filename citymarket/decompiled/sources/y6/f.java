package y6;

import m6.k;
import m6.o;
import m6.p;
import m6.q;
import m6.w;

/* loaded from: classes3.dex */
final class f extends m6.e implements q {
    f() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new k("BC00012", "SELECT [ServicioId], [ServicioDescripcion], [ServicioHost], [ServicioBaseURL], [ServicioPort], [ServicioSecure], [ServicioName], [ServicioTimeOut], [ServicioAuthentication], [ServicioAuthenticationMetod], [ServicioAuthenticationUser], [ServicioAuthenticationPassword] FROM [Servicios] WHERE [ServicioId] = ? ", true, 0, false, this, 1, 1, false), new k("BC00013", "SELECT TM1.[ServicioId] AS [ServicioId], TM1.[ServicioDescripcion] AS [ServicioDescripcion], TM1.[ServicioHost] AS [ServicioHost], TM1.[ServicioBaseURL] AS [ServicioBaseURL], TM1.[ServicioPort] AS [ServicioPort], TM1.[ServicioSecure] AS [ServicioSecure], TM1.[ServicioName] AS [ServicioName], TM1.[ServicioTimeOut] AS [ServicioTimeOut], TM1.[ServicioAuthentication] AS [ServicioAuthentication], TM1.[ServicioAuthenticationMetod] AS [ServicioAuthenticationMetod], TM1.[ServicioAuthenticationUser] AS [ServicioAuthenticationUser], TM1.[ServicioAuthenticationPassword] AS [ServicioAuthenticationPassword] FROM [Servicios] TM1 WHERE TM1.[ServicioId] = ? ORDER BY TM1.[ServicioId] ", true, 0, false, this, 100, 1, false), new k("BC00014", "SELECT [ServicioId] FROM [Servicios] WHERE [ServicioId] = ? ", true, 0, false, this, 1, 1, false), new k("BC00015", "SELECT [ServicioId], [ServicioDescripcion], [ServicioHost], [ServicioBaseURL], [ServicioPort], [ServicioSecure], [ServicioName], [ServicioTimeOut], [ServicioAuthentication], [ServicioAuthenticationMetod], [ServicioAuthenticationUser], [ServicioAuthenticationPassword] FROM [Servicios] WHERE [ServicioId] = ? ", true, 0, false, this, 1, 1, false), new k("BC00016", "SELECT [ServicioId], [ServicioDescripcion], [ServicioHost], [ServicioBaseURL], [ServicioPort], [ServicioSecure], [ServicioName], [ServicioTimeOut], [ServicioAuthentication], [ServicioAuthenticationMetod], [ServicioAuthenticationUser], [ServicioAuthenticationPassword] FROM [Servicios] WHERE [ServicioId] = ? ", true, 0, false, this, 1, 1, false), new w("BC00017", "INSERT INTO [Servicios]([ServicioId], [ServicioDescripcion], [ServicioHost], [ServicioBaseURL], [ServicioPort], [ServicioSecure], [ServicioName], [ServicioTimeOut], [ServicioAuthentication], [ServicioAuthenticationMetod], [ServicioAuthenticationUser], [ServicioAuthenticationPassword]) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", 0), new w("BC00018", "UPDATE [Servicios] SET [ServicioDescripcion]=?, [ServicioHost]=?, [ServicioBaseURL]=?, [ServicioPort]=?, [ServicioSecure]=?, [ServicioName]=?, [ServicioTimeOut]=?, [ServicioAuthentication]=?, [ServicioAuthenticationMetod]=?, [ServicioAuthenticationUser]=?, [ServicioAuthenticationPassword]=?  WHERE [ServicioId] = ?", 0), new w("BC00019", "DELETE FROM [Servicios]  WHERE [ServicioId] = ?", 0), new k("BC000110", "SELECT TM1.[ServicioId] AS [ServicioId], TM1.[ServicioDescripcion] AS [ServicioDescripcion], TM1.[ServicioHost] AS [ServicioHost], TM1.[ServicioBaseURL] AS [ServicioBaseURL], TM1.[ServicioPort] AS [ServicioPort], TM1.[ServicioSecure] AS [ServicioSecure], TM1.[ServicioName] AS [ServicioName], TM1.[ServicioTimeOut] AS [ServicioTimeOut], TM1.[ServicioAuthentication] AS [ServicioAuthentication], TM1.[ServicioAuthenticationMetod] AS [ServicioAuthenticationMetod], TM1.[ServicioAuthenticationUser] AS [ServicioAuthenticationUser], TM1.[ServicioAuthenticationPassword] AS [ServicioAuthenticationPassword] FROM [Servicios] TM1 WHERE TM1.[ServicioId] = ? ORDER BY TM1.[ServicioId] ", true, 0, false, this, 100, 1, false)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
        if (i10 == 0) {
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
            return;
        }
        if (i10 == 1) {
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
            return;
        }
        if (i10 == 2) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            return;
        }
        if (i10 == 3) {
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
            return;
        }
        if (i10 == 4) {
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
            return;
        }
        if (i10 != 8) {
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
    public void f(int i10, p pVar, Object[] objArr) {
        switch (i10) {
            case 0:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 1:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 2:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 3:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 4:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 5:
                pVar.i(1, (String) objArr[0], 40, false);
                if (((Boolean) objArr[1]).booleanValue()) {
                    pVar.setNull(2, 12);
                } else {
                    pVar.a(2, (String) objArr[2], 100);
                }
                if (((Boolean) objArr[3]).booleanValue()) {
                    pVar.setNull(3, 12);
                } else {
                    pVar.a(3, (String) objArr[4], 100);
                }
                if (((Boolean) objArr[5]).booleanValue()) {
                    pVar.setNull(4, 12);
                } else {
                    pVar.a(4, (String) objArr[6], 1000);
                }
                if (((Boolean) objArr[7]).booleanValue()) {
                    pVar.setNull(5, 2);
                } else {
                    pVar.setInt(5, ((Number) objArr[8]).intValue());
                }
                if (((Boolean) objArr[9]).booleanValue()) {
                    pVar.setNull(6, 2);
                } else {
                    pVar.setByte(6, ((Number) objArr[10]).byteValue());
                }
                if (((Boolean) objArr[11]).booleanValue()) {
                    pVar.setNull(7, 12);
                } else {
                    pVar.a(7, (String) objArr[12], 100);
                }
                if (((Boolean) objArr[13]).booleanValue()) {
                    pVar.setNull(8, 2);
                } else {
                    pVar.setShort(8, ((Number) objArr[14]).shortValue());
                }
                if (((Boolean) objArr[15]).booleanValue()) {
                    pVar.setNull(9, 2);
                } else {
                    pVar.setByte(9, ((Number) objArr[16]).byteValue());
                }
                if (((Boolean) objArr[17]).booleanValue()) {
                    pVar.setNull(10, 2);
                } else {
                    pVar.setByte(10, ((Number) objArr[18]).byteValue());
                }
                if (((Boolean) objArr[19]).booleanValue()) {
                    pVar.setNull(11, 12);
                } else {
                    pVar.a(11, (String) objArr[20], 40);
                }
                if (!((Boolean) objArr[21]).booleanValue()) {
                    pVar.a(12, (String) objArr[22], 40);
                    break;
                } else {
                    pVar.setNull(12, 12);
                    break;
                }
            case 6:
                if (((Boolean) objArr[0]).booleanValue()) {
                    pVar.setNull(1, 12);
                } else {
                    pVar.a(1, (String) objArr[1], 100);
                }
                if (((Boolean) objArr[2]).booleanValue()) {
                    pVar.setNull(2, 12);
                } else {
                    pVar.a(2, (String) objArr[3], 100);
                }
                if (((Boolean) objArr[4]).booleanValue()) {
                    pVar.setNull(3, 12);
                } else {
                    pVar.a(3, (String) objArr[5], 1000);
                }
                if (((Boolean) objArr[6]).booleanValue()) {
                    pVar.setNull(4, 2);
                } else {
                    pVar.setInt(4, ((Number) objArr[7]).intValue());
                }
                if (((Boolean) objArr[8]).booleanValue()) {
                    pVar.setNull(5, 2);
                } else {
                    pVar.setByte(5, ((Number) objArr[9]).byteValue());
                }
                if (((Boolean) objArr[10]).booleanValue()) {
                    pVar.setNull(6, 12);
                } else {
                    pVar.a(6, (String) objArr[11], 100);
                }
                if (((Boolean) objArr[12]).booleanValue()) {
                    pVar.setNull(7, 2);
                } else {
                    pVar.setShort(7, ((Number) objArr[13]).shortValue());
                }
                if (((Boolean) objArr[14]).booleanValue()) {
                    pVar.setNull(8, 2);
                } else {
                    pVar.setByte(8, ((Number) objArr[15]).byteValue());
                }
                if (((Boolean) objArr[16]).booleanValue()) {
                    pVar.setNull(9, 2);
                } else {
                    pVar.setByte(9, ((Number) objArr[17]).byteValue());
                }
                if (((Boolean) objArr[18]).booleanValue()) {
                    pVar.setNull(10, 12);
                } else {
                    pVar.a(10, (String) objArr[19], 40);
                }
                if (((Boolean) objArr[20]).booleanValue()) {
                    pVar.setNull(11, 12);
                } else {
                    pVar.a(11, (String) objArr[21], 40);
                }
                pVar.i(12, (String) objArr[22], 40, false);
                break;
            case 7:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
            case 8:
                pVar.i(1, (String) objArr[0], 40, false);
                break;
        }
    }
}
