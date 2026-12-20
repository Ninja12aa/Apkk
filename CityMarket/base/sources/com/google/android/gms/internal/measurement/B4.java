package com.google.android.gms.internal.measurement;

import com.appsflyer.attribution.RequestError;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B4 extends AbstractC1977z4 {
    public B4() {
        this.f18522a.add(zzbk.EQUALS);
        this.f18522a.add(zzbk.GREATER_THAN);
        this.f18522a.add(zzbk.GREATER_THAN_EQUALS);
        this.f18522a.add(zzbk.IDENTITY_EQUALS);
        this.f18522a.add(zzbk.IDENTITY_NOT_EQUALS);
        this.f18522a.add(zzbk.LESS_THAN);
        this.f18522a.add(zzbk.LESS_THAN_EQUALS);
        this.f18522a.add(zzbk.NOT_EQUALS);
    }

    public static boolean c(InterfaceC1858s4 interfaceC1858s4, InterfaceC1858s4 interfaceC1858s5) {
        if (interfaceC1858s4 instanceof P3) {
            interfaceC1858s4 = new C1926w4(interfaceC1858s4.zzc());
        }
        if (interfaceC1858s5 instanceof P3) {
            interfaceC1858s5 = new C1926w4(interfaceC1858s5.zzc());
        }
        if ((interfaceC1858s4 instanceof C1926w4) && (interfaceC1858s5 instanceof C1926w4)) {
            return ((C1926w4) interfaceC1858s4).f18440a.compareTo(((C1926w4) interfaceC1858s5).f18440a) < 0;
        }
        double dDoubleValue = interfaceC1858s4.zzd().doubleValue();
        double dDoubleValue2 = interfaceC1858s5.zzd().doubleValue();
        return (Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2) || (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || ((dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) || Double.compare(dDoubleValue, dDoubleValue2) >= 0)) ? false : true;
    }

    public static boolean d(InterfaceC1858s4 interfaceC1858s4, InterfaceC1858s4 interfaceC1858s5) {
        if (interfaceC1858s4.getClass().equals(interfaceC1858s5.getClass())) {
            if ((interfaceC1858s4 instanceof C1943x4) || (interfaceC1858s4 instanceof C1825q4)) {
                return true;
            }
            if (interfaceC1858s4 instanceof C1839r2) {
                return (Double.isNaN(interfaceC1858s4.zzd().doubleValue()) || Double.isNaN(interfaceC1858s5.zzd().doubleValue()) || interfaceC1858s4.zzd().doubleValue() != interfaceC1858s5.zzd().doubleValue()) ? false : true;
            }
            if (interfaceC1858s4 instanceof C1926w4) {
                return interfaceC1858s4.zzc().equals(interfaceC1858s5.zzc());
            }
            if (interfaceC1858s4 instanceof C1889u1) {
                return interfaceC1858s4.zze().equals(interfaceC1858s5.zze());
            }
            return interfaceC1858s4 == interfaceC1858s5;
        }
        if (((interfaceC1858s4 instanceof C1943x4) || (interfaceC1858s4 instanceof C1825q4)) && ((interfaceC1858s5 instanceof C1943x4) || (interfaceC1858s5 instanceof C1825q4))) {
            return true;
        }
        boolean z10 = interfaceC1858s4 instanceof C1839r2;
        if (z10 && (interfaceC1858s5 instanceof C1926w4)) {
            return d(interfaceC1858s4, new C1839r2(interfaceC1858s5.zzd()));
        }
        boolean z11 = interfaceC1858s4 instanceof C1926w4;
        if ((!z11 || !(interfaceC1858s5 instanceof C1839r2)) && !(interfaceC1858s4 instanceof C1889u1)) {
            if (interfaceC1858s5 instanceof C1889u1) {
                return d(interfaceC1858s4, new C1839r2(interfaceC1858s5.zzd()));
            }
            if ((z11 || z10) && (interfaceC1858s5 instanceof P3)) {
                return d(interfaceC1858s4, new C1926w4(interfaceC1858s5.zzc()));
            }
            if ((interfaceC1858s4 instanceof P3) && ((interfaceC1858s5 instanceof C1926w4) || (interfaceC1858s5 instanceof C1839r2))) {
                return d(new C1926w4(interfaceC1858s4.zzc()), interfaceC1858s5);
            }
            return false;
        }
        return d(new C1839r2(interfaceC1858s4.zzd()), interfaceC1858s5);
    }

    public static boolean e(InterfaceC1858s4 interfaceC1858s4, InterfaceC1858s4 interfaceC1858s5) {
        if (interfaceC1858s4 instanceof P3) {
            interfaceC1858s4 = new C1926w4(interfaceC1858s4.zzc());
        }
        if (interfaceC1858s5 instanceof P3) {
            interfaceC1858s5 = new C1926w4(interfaceC1858s5.zzc());
        }
        return (((interfaceC1858s4 instanceof C1926w4) && (interfaceC1858s5 instanceof C1926w4)) || !(Double.isNaN(interfaceC1858s4.zzd().doubleValue()) || Double.isNaN(interfaceC1858s5.zzd().doubleValue()))) && !c(interfaceC1858s5, interfaceC1858s4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1977z4
    public final InterfaceC1858s4 a(String str, P6 p10, ArrayList arrayList) {
        boolean zD;
        boolean zD2;
        C1828q7.a(C1828q7.e(str).name(), 2, arrayList);
        InterfaceC1858s4 interfaceC1858s4B = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(0));
        InterfaceC1858s4 interfaceC1858s4B2 = p10.f17634b.b(p10, (InterfaceC1858s4) arrayList.get(1));
        int iOrdinal = C1828q7.e(str).ordinal();
        if (iOrdinal != 23) {
            if (iOrdinal == 48) {
                zD2 = d(interfaceC1858s4B, interfaceC1858s4B2);
            } else if (iOrdinal == 42) {
                zD = c(interfaceC1858s4B, interfaceC1858s4B2);
            } else if (iOrdinal != 43) {
                switch (iOrdinal) {
                    case 37:
                        zD = c(interfaceC1858s4B2, interfaceC1858s4B);
                        break;
                    case 38:
                        zD = e(interfaceC1858s4B2, interfaceC1858s4B);
                        break;
                    case 39:
                        zD = C1828q7.f(interfaceC1858s4B, interfaceC1858s4B2);
                        break;
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        zD2 = C1828q7.f(interfaceC1858s4B, interfaceC1858s4B2);
                        break;
                    default:
                        b(str);
                        throw null;
                }
            } else {
                zD = e(interfaceC1858s4B, interfaceC1858s4B2);
            }
            zD = !zD2;
        } else {
            zD = d(interfaceC1858s4B, interfaceC1858s4B2);
        }
        return zD ? InterfaceC1858s4.f18332c3 : InterfaceC1858s4.f18333d3;
    }
}
