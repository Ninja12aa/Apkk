package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import java.util.UUID;
import java.util.function.Consumer;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@23.2.0 */
/* loaded from: classes3.dex */
final class zzwa extends zzwb {
    zzwa() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzwb
    public final zzwi zza(String str, zzxd zzxdVar) {
        zzws zzwsVar;
        boolean z;
        zzwq zzwqVar;
        zzws zzg;
        zzwl zzwlVar = zzwk.zza;
        Preconditions.checkNotNull(zzxdVar);
        zzwq zzd = zzvy.zzd();
        zzws zzwsVar2 = zzd.zzb;
        final Exception exc = null;
        if (zzwsVar2 == zzwg.zza) {
            zzvy.zzc(zzd, null);
            z = true;
            zzwsVar = null;
        } else {
            zzwsVar = zzwsVar2;
            z = false;
        }
        if (zzwsVar == null) {
            final UUID zzc = zzvz.zza().zzc();
            String zzcL = zzvn.zzcL(zzc);
            zzvq zzvqVar = zzwd.zza;
            ImmutableSet zza = zzvy.zza();
            if (!zza.isEmpty()) {
                zza.forEach(new Consumer(zzc, exc) { // from class: com.google.android.gms.internal.measurement.zzwe
                    @Override // java.util.function.Consumer
                    public final /* synthetic */ void accept(Object obj) {
                        ((zzwu) obj).zza();
                    }
                });
            }
            zzwqVar = zzd;
            zzg = new zzwf(zzc, zzcL, str, zzwlVar, zzvqVar, false, false, zzwqVar);
        } else {
            zzwqVar = zzd;
            zzg = zzwsVar instanceof zzvs ? ((zzvs) zzwsVar).zzg(str, zzwlVar, false, zzwqVar) : zzwsVar.zzj(str, "", "", 0, zzwlVar, zzwqVar);
        }
        zzvy.zzc(zzwqVar, zzg);
        return new zzwi(zzg, z);
    }
}
