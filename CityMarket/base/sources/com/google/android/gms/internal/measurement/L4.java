package com.google.android.gms.internal.measurement;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L4 extends AbstractC1977z4 {
    public L4() {
        this.f18522a.add(zzbk.ADD);
        this.f18522a.add(zzbk.DIVIDE);
        this.f18522a.add(zzbk.MODULUS);
        this.f18522a.add(zzbk.MULTIPLY);
        this.f18522a.add(zzbk.NEGATE);
        this.f18522a.add(zzbk.POST_DECREMENT);
        this.f18522a.add(zzbk.POST_INCREMENT);
        this.f18522a.add(zzbk.PRE_DECREMENT);
        this.f18522a.add(zzbk.PRE_INCREMENT);
        this.f18522a.add(zzbk.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = C1828q7.e(str).ordinal();
        if (iOrdinal == 0) {
            InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.ADD, 2, arrayList, 0));
            InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
            if (!(interfaceC1858s4B instanceof P3) && !(interfaceC1858s4B instanceof C1926w4) && !(interfaceC1858s4B2 instanceof P3) && !(interfaceC1858s4B2 instanceof C1926w4)) {
                return new C1839r2(Double.valueOf(interfaceC1858s4B2.zzd().doubleValue() + interfaceC1858s4B.zzd().doubleValue()));
            }
            return new C1926w4(String.valueOf(interfaceC1858s4B.zzc()).concat(String.valueOf(interfaceC1858s4B2.zzc())));
        }
        if (iOrdinal == 21) {
            return new C1839r2(Double.valueOf(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.DIVIDE, 2, arrayList, 0)).zzd().doubleValue() / p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue()));
        }
        if (iOrdinal == 59) {
            InterfaceC1858s4 interfaceC1858s4B3 = p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.SUBTRACT, 2, arrayList, 0));
            C1839r2 c1839r2 = new C1839r2(Double.valueOf(-p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue()));
            return new C1839r2(Double.valueOf(c1839r2.f18297a.doubleValue() + interfaceC1858s4B3.zzd().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            C1828q7.a(str, 2, arrayList);
            InterfaceC1858s4 interfaceC1858s4B4 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
            p10.a((InterfaceC1858s4) arrayList.get(1));
            return interfaceC1858s4B4;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            C1828q7.a(str, 1, arrayList);
            return p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
        }
        switch (iOrdinal) {
            case 44:
                return new C1839r2(Double.valueOf(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.MODULUS, 2, arrayList, 0)).zzd().doubleValue() % p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue()));
            case 45:
                return new C1839r2(Double.valueOf(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue() * p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.MULTIPLY, 2, arrayList, 0)).zzd().doubleValue()));
            case 46:
                return new C1839r2(Double.valueOf(-p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.NEGATE, 1, arrayList, 0)).zzd().doubleValue()));
            default:
                b(str);
                throw null;
        }
    }
}
