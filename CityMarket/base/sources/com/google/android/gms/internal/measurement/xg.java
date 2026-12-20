package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends C1786o {
    public xg(String str, Class cls, boolean z10) {
        super("tags", cls, false);
    }

    @Override // com.google.android.gms.internal.measurement.C1786o
    public final void b(Object obj, InterfaceC1769n interfaceC1769n) {
        G0 g10 = (G0) obj;
        if (g10 == null) {
            return;
        }
        E0 e10 = g10.f17418a.f17394c;
        e10.getClass();
        D0 d10 = new D0(e10);
        while (d10.hasNext()) {
            Map.Entry entry = (Map.Entry) d10.next();
            if (((Set) entry.getValue()).isEmpty()) {
                interfaceC1769n.a(null, (String) entry.getKey());
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    interfaceC1769n.a(it.next(), (String) entry.getKey());
                }
            }
        }
    }
}
