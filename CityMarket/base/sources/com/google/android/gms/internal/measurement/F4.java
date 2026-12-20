package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F4 extends AbstractC1977z4 {
    public F4() {
        this.f18522a.add(zzbk.AND);
        this.f18522a.add(zzbk.NOT);
        this.f18522a.add(zzbk.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = C1828q7.e(str).ordinal();
        if (iOrdinal == 1) {
            InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.AND, 2, arrayList, 0));
            if (!interfaceC1858s4B.zze().booleanValue()) {
                return interfaceC1858s4B;
            }
            return p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
        }
        if (iOrdinal == 47) {
            return new C1889u1(Boolean.valueOf(!p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.NOT, 1, arrayList, 0)).zze().booleanValue()));
        }
        if (iOrdinal != 50) {
            b(str);
            throw null;
        }
        InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.OR, 2, arrayList, 0));
        if (interfaceC1858s4B2.zze().booleanValue()) {
            return interfaceC1858s4B2;
        }
        return p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
    }
}
