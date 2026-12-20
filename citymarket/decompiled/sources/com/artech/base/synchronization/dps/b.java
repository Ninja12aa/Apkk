package com.artech.base.synchronization.dps;

import h2.g;
import h2.p0;
import h2.u0;
import java.util.Date;
import java.util.UUID;
import m6.e;
import m6.k;
import m6.o;
import m6.p;
import m6.q;

/* loaded from: classes.dex */
final class b extends e implements q {
    b() {
    }

    @Override // m6.m
    public m6.b[] a() {
        return new m6.b[]{new k("P00022", "scmdbuf", false, 16, false, this, 100, 0, false)};
    }

    @Override // m6.q
    public void b(int i10, o oVar, Object[] objArr) {
        if (i10 != 0) {
            return;
        }
        ((short[]) objArr[0])[0] = oVar.getShort(1);
        ((UUID[]) objArr[1])[0] = oVar.b(2);
        ((String[]) objArr[2])[0] = oVar.g(3);
        ((short[]) objArr[3])[0] = oVar.getShort(4);
        ((String[]) objArr[4])[0] = oVar.j(5);
        ((String[]) objArr[5])[0] = oVar.j(6);
        ((String[]) objArr[6])[0] = oVar.j(7);
        ((Date[]) objArr[7])[0] = oVar.k(8);
    }

    @Override // m6.e, m6.m
    public Object[] d(int i10, u0 u0Var, int i11, p0 p0Var, Object[] objArr) {
        return i10 != 0 ? super.d(i10, u0Var, i11, p0Var, objArr) : j(u0Var, i11, p0Var, ((Number) objArr[0]).shortValue(), ((Number) objArr[1]).shortValue());
    }

    @Override // m6.q
    public void f(int i10, p pVar, Object[] objArr) {
        if (i10 == 0 && ((Number) objArr[0]).byteValue() == 0) {
            pVar.setShort((short) 1, ((Number) objArr[1]).shortValue());
        }
    }

    protected Object[] j(u0 u0Var, int i10, p0 p0Var, short s10, short s11) {
        String str;
        StringBuilder sb2;
        String str2;
        byte[] bArr = new byte[1];
        Object[] objArr = new Object[2];
        String str3 = ("SELECT [PendingEventStatus], [PendingEventId], [PendingEventBC], [PendingEventAction], [PendingEventData], [PendingEventErrors], [PendingEventFiles], [PendingEventTimestamp]") + " FROM [GxPendingEvent]";
        if (s10 != 0) {
            if (g.t2("", "") != 0) {
                sb2 = new StringBuilder();
                sb2.append("");
                str2 = " and ([PendingEventStatus] = ?)";
            } else {
                sb2 = new StringBuilder();
                sb2.append("");
                str2 = " ([PendingEventStatus] = ?)";
            }
            sb2.append(str2);
            str = sb2.toString() + " or ([PendingEventStatus] = 51)";
        } else {
            bArr[0] = 1;
            str = "";
        }
        if (g.t2("", str) != 0) {
            str3 = str3 + " WHERE " + str;
        }
        objArr[0] = str3 + " ORDER BY [PendingEventTimestamp]";
        objArr[1] = bArr;
        return objArr;
    }
}
