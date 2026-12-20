package c2;

import java.util.Date;
import java.util.UUID;
import m6.e;
import m6.k;
import m6.o;
import m6.p;
import m6.q;
import m6.w;

/* loaded from: classes.dex */
final class c extends e implements q {
    c() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new k("BC00012", "SELECT [PendingEventId], [PendingEventTimestamp], [PendingEventBC], [PendingEventAction], [PendingEventData], [PendingEventStatus], [PendingEventErrors], [PendingEventExtras], [PendingEventFiles] FROM [GxPendingEvent] WHERE [PendingEventId] = ? ", true, 0, false, this, 1, 0, false), new k("BC00013", "SELECT TM1.[PendingEventId], TM1.[PendingEventTimestamp], TM1.[PendingEventBC], TM1.[PendingEventAction], TM1.[PendingEventData], TM1.[PendingEventStatus], TM1.[PendingEventErrors], TM1.[PendingEventExtras], TM1.[PendingEventFiles] FROM [GxPendingEvent] TM1 WHERE TM1.[PendingEventId] = ? ORDER BY TM1.[PendingEventId] ", true, 0, false, this, 100, 0, false), new k("BC00014", "SELECT [PendingEventId] FROM [GxPendingEvent] WHERE [PendingEventId] = ? ", true, 0, false, this, 1, 0, false), new k("BC00015", "SELECT [PendingEventId], [PendingEventTimestamp], [PendingEventBC], [PendingEventAction], [PendingEventData], [PendingEventStatus], [PendingEventErrors], [PendingEventExtras], [PendingEventFiles] FROM [GxPendingEvent] WHERE [PendingEventId] = ? ", true, 0, false, this, 1, 0, false), new k("BC00016", "SELECT [PendingEventId], [PendingEventTimestamp], [PendingEventBC], [PendingEventAction], [PendingEventData], [PendingEventStatus], [PendingEventErrors], [PendingEventExtras], [PendingEventFiles] FROM [GxPendingEvent] WHERE [PendingEventId] = ? ", true, 0, false, this, 1, 0, false), new w("BC00017", "INSERT INTO [GxPendingEvent]([PendingEventId], [PendingEventTimestamp], [PendingEventBC], [PendingEventAction], [PendingEventData], [PendingEventStatus], [PendingEventErrors], [PendingEventExtras], [PendingEventFiles]) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)", 0), new w("BC00018", "UPDATE [GxPendingEvent] SET [PendingEventTimestamp]=?, [PendingEventBC]=?, [PendingEventAction]=?, [PendingEventData]=?, [PendingEventStatus]=?, [PendingEventErrors]=?, [PendingEventExtras]=?, [PendingEventFiles]=?  WHERE [PendingEventId] = ?", 0), new w("BC00019", "DELETE FROM [GxPendingEvent]  WHERE [PendingEventId] = ?", 0), new k("BC000110", "SELECT TM1.[PendingEventId], TM1.[PendingEventTimestamp], TM1.[PendingEventBC], TM1.[PendingEventAction], TM1.[PendingEventData], TM1.[PendingEventStatus], TM1.[PendingEventErrors], TM1.[PendingEventExtras], TM1.[PendingEventFiles] FROM [GxPendingEvent] TM1 WHERE TM1.[PendingEventId] = ? ORDER BY TM1.[PendingEventId] ", true, 0, false, this, 100, 0, false)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
        if (i10 == 0) {
            ((UUID[]) objArr[0])[0] = oVar.b(1);
            ((Date[]) objArr[1])[0] = oVar.k(2);
            ((String[]) objArr[2])[0] = oVar.g(3);
            ((short[]) objArr[3])[0] = oVar.getShort(4);
            ((String[]) objArr[4])[0] = oVar.j(5);
            ((short[]) objArr[5])[0] = oVar.getShort(6);
            ((String[]) objArr[6])[0] = oVar.j(7);
            ((String[]) objArr[7])[0] = oVar.j(8);
            ((String[]) objArr[8])[0] = oVar.j(9);
            return;
        }
        if (i10 == 1) {
            ((UUID[]) objArr[0])[0] = oVar.b(1);
            ((Date[]) objArr[1])[0] = oVar.k(2);
            ((String[]) objArr[2])[0] = oVar.g(3);
            ((short[]) objArr[3])[0] = oVar.getShort(4);
            ((String[]) objArr[4])[0] = oVar.j(5);
            ((short[]) objArr[5])[0] = oVar.getShort(6);
            ((String[]) objArr[6])[0] = oVar.j(7);
            ((String[]) objArr[7])[0] = oVar.j(8);
            ((String[]) objArr[8])[0] = oVar.j(9);
            return;
        }
        if (i10 == 2) {
            ((UUID[]) objArr[0])[0] = oVar.b(1);
            return;
        }
        if (i10 == 3) {
            ((UUID[]) objArr[0])[0] = oVar.b(1);
            ((Date[]) objArr[1])[0] = oVar.k(2);
            ((String[]) objArr[2])[0] = oVar.g(3);
            ((short[]) objArr[3])[0] = oVar.getShort(4);
            ((String[]) objArr[4])[0] = oVar.j(5);
            ((short[]) objArr[5])[0] = oVar.getShort(6);
            ((String[]) objArr[6])[0] = oVar.j(7);
            ((String[]) objArr[7])[0] = oVar.j(8);
            ((String[]) objArr[8])[0] = oVar.j(9);
            return;
        }
        if (i10 == 4) {
            ((UUID[]) objArr[0])[0] = oVar.b(1);
            ((Date[]) objArr[1])[0] = oVar.k(2);
            ((String[]) objArr[2])[0] = oVar.g(3);
            ((short[]) objArr[3])[0] = oVar.getShort(4);
            ((String[]) objArr[4])[0] = oVar.j(5);
            ((short[]) objArr[5])[0] = oVar.getShort(6);
            ((String[]) objArr[6])[0] = oVar.j(7);
            ((String[]) objArr[7])[0] = oVar.j(8);
            ((String[]) objArr[8])[0] = oVar.j(9);
            return;
        }
        if (i10 != 8) {
            return;
        }
        ((UUID[]) objArr[0])[0] = oVar.b(1);
        ((Date[]) objArr[1])[0] = oVar.k(2);
        ((String[]) objArr[2])[0] = oVar.g(3);
        ((short[]) objArr[3])[0] = oVar.getShort(4);
        ((String[]) objArr[4])[0] = oVar.j(5);
        ((short[]) objArr[5])[0] = oVar.getShort(6);
        ((String[]) objArr[6])[0] = oVar.j(7);
        ((String[]) objArr[7])[0] = oVar.j(8);
        ((String[]) objArr[8])[0] = oVar.j(9);
    }

    @Override // m6.q
    public void f(int i10, p pVar, Object[] objArr) {
        switch (i10) {
            case 0:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 1:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 2:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 3:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 4:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 5:
                pVar.p(1, (UUID) objArr[0]);
                pVar.e(2, (Date) objArr[1], false);
                pVar.i(3, (String) objArr[2], 128, false);
                pVar.setShort(4, ((Number) objArr[3]).shortValue());
                pVar.d(5, (String) objArr[4], false);
                pVar.setShort(6, ((Number) objArr[5]).shortValue());
                pVar.d(7, (String) objArr[6], false);
                pVar.d(8, (String) objArr[7], false);
                pVar.d(9, (String) objArr[8], false);
                break;
            case 6:
                pVar.e(1, (Date) objArr[0], false);
                pVar.i(2, (String) objArr[1], 128, false);
                pVar.setShort(3, ((Number) objArr[2]).shortValue());
                pVar.d(4, (String) objArr[3], false);
                pVar.setShort(5, ((Number) objArr[4]).shortValue());
                pVar.d(6, (String) objArr[5], false);
                pVar.d(7, (String) objArr[6], false);
                pVar.d(8, (String) objArr[7], false);
                pVar.p(9, (UUID) objArr[8]);
                break;
            case 7:
                pVar.p(1, (UUID) objArr[0]);
                break;
            case 8:
                pVar.p(1, (UUID) objArr[0]);
                break;
        }
    }
}
