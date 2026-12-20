package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.datatransport.Priority;

/* loaded from: classes.dex */
public abstract class zzhf {
    public static zzhe zzf(String str) {
        zzhc zzhcVar = new zzhc();
        zzhcVar.zza("vision-common");
        zzhcVar.zzb(false);
        zzhcVar.zzc(true);
        zzhcVar.zzd(Priority.VERY_LOW);
        zzhcVar.zze(0);
        return zzhcVar;
    }

    public abstract String zza();

    public abstract boolean zzb();

    public abstract boolean zzc();

    public abstract Priority zzd();

    public abstract int zze();
}
