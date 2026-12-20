package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class De extends S2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1761m8 f17365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17366d;

    public De(C1761m8 c1761m8) {
        super("require");
        this.f17366d = new HashMap();
        this.f17365c = c1761m8;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    public final InterfaceC1858s4 a(P6 p10, List list) {
        InterfaceC1858s4 interfaceC1858s4;
        C1828q7.a("require", 1, list);
        String strZzc = p10.f17634b.b(p10, (InterfaceC1858s4) list.get(0)).zzc();
        HashMap map = this.f17366d;
        if (map.containsKey(strZzc)) {
            return (InterfaceC1858s4) map.get(strZzc);
        }
        HashMap map2 = this.f17365c.f18159a;
        if (map2.containsKey(strZzc)) {
            try {
                interfaceC1858s4 = (InterfaceC1858s4) ((Callable) map2.get(strZzc)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strZzc)));
            }
        } else {
            interfaceC1858s4 = InterfaceC1858s4.f18327X2;
        }
        if (interfaceC1858s4 instanceof S2) {
            map.put(strZzc, (S2) interfaceC1858s4);
        }
        return interfaceC1858s4;
    }
}
