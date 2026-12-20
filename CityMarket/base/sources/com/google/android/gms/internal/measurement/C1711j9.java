package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1711j9 extends C1808p4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f18093b;

    public C1711j9(B b10) {
        this.f18093b = b10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0058  */
    @Override // com.google.android.gms.internal.measurement.C1808p4, com.google.android.gms.internal.measurement.InterfaceC1858s4
    public final InterfaceC1858s4 d(String str, P6 p10, ArrayList arrayList) {
        byte b10;
        switch (str) {
            case "getEventName":
                b10 = 0;
            case "getTimestamp":
                b10 = 3;
                break;
            case "getParamValue":
                b10 = 1;
                break;
            case "getParams":
                b10 = 2;
                break;
            case "setParamValue":
                b10 = 5;
            case "setEventName":
                b10 = 4;
                break;
            default:
                b10 = -1;
        }
        B b11 = this.f18093b;
        if (b10 == 0) {
            C1828q7.a("getEventName", 0, arrayList);
            return new C1926w4(b11.f17284b.f17888a);
        }
        if (b10 == 1) {
            C1828q7.a("getParamValue", 1, arrayList);
            String strZzc = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
            HashMap map = b11.f17284b.f17890c;
            return N7.a(map.containsKey(strZzc) ? map.get(strZzc) : null);
        }
        if (b10 == 2) {
            C1828q7.a("getParams", 0, arrayList);
            HashMap map2 = b11.f17284b.f17890c;
            C1808p4 c1808p4 = new C1808p4();
            for (String str2 : map2.keySet()) {
                c1808p4.c(str2, N7.a(map2.get(str2)));
            }
            return c1808p4;
        }
        if (b10 == 3) {
            C1828q7.a("getTimestamp", 0, arrayList);
            return new C1839r2(Double.valueOf(b11.f17284b.f17889b));
        }
        if (b10 == 4) {
            C1828q7.a("setEventName", 1, arrayList);
            InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
            if (InterfaceC1858s4.f18327X2.equals(interfaceC1858s4B) || InterfaceC1858s4.f18328Y2.equals(interfaceC1858s4B)) {
                throw new IllegalArgumentException("Illegal event name");
            }
            b11.f17284b.f17888a = interfaceC1858s4B.zzc();
            return new C1926w4(interfaceC1858s4B.zzc());
        }
        if (b10 != 5) {
            return super.d(str, p10, arrayList);
        }
        C1828q7.a("setParamValue", 2, arrayList);
        String strZzc2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0)).zzc();
        InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
        C1566b c1566b = b11.f17284b;
        Object objI = C1828q7.i(interfaceC1858s4B2);
        HashMap map3 = c1566b.f17890c;
        if (objI == null) {
            map3.remove(strZzc2);
        } else {
            map3.put(strZzc2, C1566b.b(map3.get(strZzc2), objI, strZzc2));
        }
        return interfaceC1858s4B2;
    }
}
