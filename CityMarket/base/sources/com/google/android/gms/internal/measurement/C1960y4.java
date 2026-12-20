package com.google.android.gms.internal.measurement;

import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1960y4 extends AbstractC1977z4 {
    public C1960y4() {
        this.f18522a.add(zzbk.BITWISE_AND);
        this.f18522a.add(zzbk.BITWISE_LEFT_SHIFT);
        this.f18522a.add(zzbk.BITWISE_NOT);
        this.f18522a.add(zzbk.BITWISE_OR);
        this.f18522a.add(zzbk.BITWISE_RIGHT_SHIFT);
        this.f18522a.add(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f18522a.add(zzbk.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        zzbk zzbkVar = zzbk.ADD;
        switch (C1828q7.e(str).ordinal()) {
            case 4:
                return new C1839r2(Double.valueOf(C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_AND, 2, arrayList, 0)).zzd().doubleValue()) & C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())));
            case 5:
                return new C1839r2(Double.valueOf(C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_LEFT_SHIFT, 2, arrayList, 0)).zzd().doubleValue()) << ((int) (((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())) & 31))));
            case 6:
                return new C1839r2(Double.valueOf(~C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_NOT, 1, arrayList, 0)).zzd().doubleValue())));
            case 7:
                return new C1839r2(Double.valueOf(C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_OR, 2, arrayList, 0)).zzd().doubleValue()) | C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())));
            case 8:
                return new C1839r2(Double.valueOf(C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_RIGHT_SHIFT, 2, arrayList, 0)).zzd().doubleValue()) >> ((int) (((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())) & 31))));
            case 9:
                return new C1839r2(Double.valueOf((((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, arrayList, 0)).zzd().doubleValue())) & KeyboardMap.kValueMask) >>> ((int) (((long) C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())) & 31))));
            case 10:
                return new C1839r2(Double.valueOf(C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) android.support.v4.media.session.c.d(zzbk.BITWISE_XOR, 2, arrayList, 0)).zzd().doubleValue()) ^ C1828q7.g(p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1)).zzd().doubleValue())));
            default:
                b(str);
                throw null;
        }
    }
}
