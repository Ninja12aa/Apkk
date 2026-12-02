package com.google.android.gms.internal.mlkit_common;

import android.content.Context;

/* compiled from: com.google.mlkit:common@@17.2.0 */
/* loaded from: classes.dex */
public final class zzf {
    public static final zzf zza;
    public static final zzf zzb;
    private final boolean zzc;
    private final boolean zzd = false;
    private final zzaj<zzp> zze;

    static {
        zzd zzdVar = null;
        zze zzeVar = new zze(zzdVar);
        zzeVar.zza();
        zza = zzeVar.zzc();
        zze zzeVar2 = new zze(zzdVar);
        zzeVar2.zzb();
        zzb = zzeVar2.zzc();
    }

    public /* synthetic */ zzf(boolean z, boolean z2, zzaj zzajVar, zzd zzdVar) {
        this.zzc = z;
        this.zze = zzajVar;
    }

    public static /* synthetic */ boolean zza(zzf zzfVar) {
        return zzfVar.zzc;
    }

    public static /* synthetic */ boolean zzb(zzf zzfVar) {
        boolean z = zzfVar.zzd;
        return false;
    }

    public static /* synthetic */ int zzc(zzf zzfVar, Context context, zzo zzoVar) {
        zzaj<zzp> zzajVar = zzfVar.zze;
        int size = zzajVar.size();
        int i = 0;
        while (i < size) {
            zzp zzpVar = zzajVar.get(i);
            boolean z = zzfVar.zzc;
            int zza2 = zzpVar.zza();
            int i2 = zza2 - 1;
            if (zza2 == 0) {
                throw null;
            }
            i++;
            if (i2 == 0) {
                return 1;
            }
            if (i2 == 1) {
                return 2;
            }
        }
        return 3;
    }
}
