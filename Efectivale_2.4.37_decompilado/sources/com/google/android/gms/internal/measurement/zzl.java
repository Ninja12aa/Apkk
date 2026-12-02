package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzl extends zzam {
    private final zzab zzb;

    public zzl(zzab zzabVar) {
        this.zzb = zzabVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzam, com.google.android.gms.internal.measurement.zzap
    public final zzap zzbN(String str, zzg zzgVar, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    zzh.zzh("getEventName", 0, list);
                    return new zzat(this.zzb.zzb().zzd());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    zzh.zzh("getTimestamp", 0, list);
                    return new zzah(Double.valueOf(this.zzb.zzb().zza()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    zzh.zzh("getParamValue", 1, list);
                    return zzi.zzb(this.zzb.zzb().zzc(zzgVar.zzb((zzap) list.get(0)).zzi()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    zzh.zzh("getParams", 0, list);
                    Map zze = this.zzb.zzb().zze();
                    zzam zzamVar = new zzam();
                    for (String str2 : zze.keySet()) {
                        zzamVar.zzr(str2, zzi.zzb(zze.get(str2)));
                    }
                    return zzamVar;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    zzh.zzh("setParamValue", 2, list);
                    String zzi = zzgVar.zzb((zzap) list.get(0)).zzi();
                    zzap zzb = zzgVar.zzb((zzap) list.get(1));
                    this.zzb.zzb().zzg(zzi, zzh.zzf(zzb));
                    return zzb;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    zzh.zzh("setEventName", 1, list);
                    zzap zzb2 = zzgVar.zzb((zzap) list.get(0));
                    if (!zzap.zzf.equals(zzb2) && !zzap.zzg.equals(zzb2)) {
                        this.zzb.zzb().zzf(zzb2.zzi());
                        return new zzat(zzb2.zzi());
                    }
                    throw new IllegalArgumentException("Illegal event name");
                }
                break;
        }
        return super.zzbN(str, zzgVar, list);
    }
}
