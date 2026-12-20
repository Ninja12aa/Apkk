package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ee, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1632ee extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ag f17993c;

    public C1632ee(ag agVar) {
        super("internal.registerCallback");
        this.f17993c = agVar;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        TreeMap treeMap;
        C1828q7.a(this.f17680a, 3, list);
        p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0)).zzc();
        InterfaceC1858s4 interfaceC1858s4 = (InterfaceC1858s4) list.get(1);
        A4 a10 = p10.f17634b;
        InterfaceC1858s4 interfaceC1858s4B = a10.b(p10, interfaceC1858s4);
        if (!(interfaceC1858s4B instanceof C1841r4)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC1858s4 interfaceC1858s4B2 = a10.b(p10, (InterfaceC1858s4) list.get(2));
        if (!(interfaceC1858s4B2 instanceof C1808p4)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C1808p4 c1808p4 = (C1808p4) interfaceC1858s4B2;
        if (!c1808p4.f18225a.containsKey(com.medallia.digital.mobilesdk.S0.f24292a)) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        String strZzc = c1808p4.b(com.medallia.digital.mobilesdk.S0.f24292a).zzc();
        int iG = c1808p4.f18225a.containsKey("priority") ? C1828q7.g(c1808p4.b("priority").zzd().doubleValue()) : 1000;
        C1841r4 c1841r4 = (C1841r4) interfaceC1858s4B;
        ag agVar = this.f17993c;
        agVar.getClass();
        if ("create".equals(strZzc)) {
            treeMap = agVar.f17886b;
        } else {
            if (!"edit".equals(strZzc)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(strZzc)));
            }
            treeMap = agVar.f17885a;
        }
        if (treeMap.containsKey(Integer.valueOf(iG))) {
            iG = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(iG), c1841r4);
        return InterfaceC1858s4.f18327X2;
    }
}
