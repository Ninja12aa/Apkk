package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M4 extends AbstractC1977z4 {
    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        if (str == null || str.isEmpty() || !p10.d(str)) {
            throw new IllegalArgumentException(B.l.k("Command not found: ", str));
        }
        InterfaceC1858s4 interfaceC1858s4G = p10.g(str);
        if (interfaceC1858s4G instanceof S2) {
            return ((S2) interfaceC1858s4G).a(p10, arrayList);
        }
        throw new IllegalArgumentException(android.support.v4.media.session.c.k("Function ", str, " is not defined"));
    }
}
