package y6;

import com.medallia.digital.mobilesdk.j3;
import m6.k;
import m6.o;
import m6.p;
import m6.q;
import m6.w;

/* loaded from: classes3.dex */
final class c extends m6.e implements q {
    c() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new k("BC00052", "SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD] WHERE [ID_PROPIEDAD] = ? ", true, 0, false, this, 1, 1, false), new k("BC00053", "SELECT TM1.[ID_PROPIEDAD] AS [ID_PROPIEDAD], TM1.[VALOR] AS [VALOR] FROM [BACK_TC_PROPIEDAD] TM1 WHERE TM1.[ID_PROPIEDAD] = ? ORDER BY TM1.[ID_PROPIEDAD] ", true, 0, false, this, 100, 1, false), new k("BC00054", "SELECT [ID_PROPIEDAD] FROM [BACK_TC_PROPIEDAD] WHERE [ID_PROPIEDAD] = ? ", true, 0, false, this, 1, 1, false), new k("BC00055", "SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD] WHERE [ID_PROPIEDAD] = ? ", true, 0, false, this, 1, 1, false), new k("BC00056", "SELECT [ID_PROPIEDAD], [VALOR] FROM [BACK_TC_PROPIEDAD] WHERE [ID_PROPIEDAD] = ? ", true, 0, false, this, 1, 1, false), new w("BC00057", "INSERT INTO [BACK_TC_PROPIEDAD]([ID_PROPIEDAD], [VALOR]) VALUES(?, ?)", 0), new w("BC00058", "UPDATE [BACK_TC_PROPIEDAD] SET [VALOR]=?  WHERE [ID_PROPIEDAD] = ?", 0), new w("BC00059", "DELETE FROM [BACK_TC_PROPIEDAD]  WHERE [ID_PROPIEDAD] = ?", 0), new k("BC000510", "SELECT TM1.[ID_PROPIEDAD] AS [ID_PROPIEDAD], TM1.[VALOR] AS [VALOR] FROM [BACK_TC_PROPIEDAD] TM1 WHERE TM1.[ID_PROPIEDAD] = ? ORDER BY TM1.[ID_PROPIEDAD] ", true, 0, false, this, 100, 1, false)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
        if (i10 == 0) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            ((String[]) objArr[1])[0] = oVar.g(2);
            return;
        }
        if (i10 == 1) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            ((String[]) objArr[1])[0] = oVar.g(2);
            return;
        }
        if (i10 == 2) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            return;
        }
        if (i10 == 3) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            ((String[]) objArr[1])[0] = oVar.g(2);
        } else if (i10 == 4) {
            ((String[]) objArr[0])[0] = oVar.g(1);
            ((String[]) objArr[1])[0] = oVar.g(2);
        } else {
            if (i10 != 8) {
                return;
            }
            ((String[]) objArr[0])[0] = oVar.g(1);
            ((String[]) objArr[1])[0] = oVar.g(2);
        }
    }

    @Override // m6.q
    public void f(int i10, p pVar, Object[] objArr) {
        switch (i10) {
            case 0:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 1:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 2:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 3:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 4:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 5:
                pVar.i(1, (String) objArr[0], 25, false);
                pVar.i(2, (String) objArr[1], j3.f23711c, false);
                break;
            case 6:
                pVar.i(1, (String) objArr[0], j3.f23711c, false);
                pVar.i(2, (String) objArr[1], 25, false);
                break;
            case 7:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
            case 8:
                pVar.i(1, (String) objArr[0], 25, false);
                break;
        }
    }
}
