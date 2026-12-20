package com.google.android.gms.internal.mlkit_common;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzf {
    public static final zzf zza;
    public static final zzf zzb;
    private final boolean zzc;
    private final boolean zzd = false;
    private final zzak<zzp> zze;

    static {
        zzd zzdVar = null;
        zze zzeVar = new zze(zzdVar);
        zzeVar.zzb();
        zza = zzeVar.zzc();
        zze zzeVar2 = new zze(zzdVar);
        zzeVar2.zza();
        zzb = zzeVar2.zzc();
    }

    /* synthetic */ zzf(boolean z10, boolean z11, zzak zzakVar, zzd zzdVar) {
        this.zzc = z10;
        this.zze = zzakVar;
    }

    static /* synthetic */ boolean zzb(zzf zzfVar) {
        boolean z10 = zzfVar.zzd;
        return false;
    }

    static /* synthetic */ int zzc(zzf zzfVar, Context context, zzo zzoVar) {
        zzak<zzp> zzakVar = zzfVar.zze;
        int size = zzakVar.size();
        int i10 = 0;
        while (i10 < size) {
            int zza2 = zzakVar.get(i10).zza();
            int i11 = zza2 - 1;
            if (zza2 == 0) {
                throw null;
            }
            i10++;
            if (i11 == 0) {
                return 1;
            }
            if (i11 == 1) {
                return 2;
            }
        }
        return 3;
    }
}
