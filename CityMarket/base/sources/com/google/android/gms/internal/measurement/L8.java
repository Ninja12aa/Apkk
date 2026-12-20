package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L8 extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f17545c;

    public L8(B b10) {
        super("internal.eventLogger");
        this.f17545c = b10;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        C1828q7.a(this.f17680a, 3, list);
        String strZzc = p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0)).zzc();
        InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) list.get(1);
        A4 a10 = p10.f17634b;
        long jH = (long) C1828q7.h(a10.b(p10, interfaceC1858s4).zzd().doubleValue());
        InterfaceC1858s4 interfaceC1858s4B = a10.b(p10, (InterfaceC1858s4) list.get(2));
        HashMap mapJ = interfaceC1858s4B instanceof C1808p4 ? C1828q7.j((C1808p4) interfaceC1858s4B) : new HashMap();
        B b10 = this.f17545c;
        b10.getClass();
        HashMap map = new HashMap();
        for (String str : mapJ.keySet()) {
            HashMap map2 = b10.f17283a.f17890c;
            map.put(str, C1566b.b(map2.containsKey(str) ? map2.get(str) : null, mapJ.get(str), str));
        }
        b10.f17285c.add(new C1566b(strZzc, jH, map));
        return InterfaceC1858s4.f18327X2;
    }
}
