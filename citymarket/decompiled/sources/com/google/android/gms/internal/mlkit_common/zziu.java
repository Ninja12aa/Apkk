package com.google.android.gms.internal.mlkit_common;

import com.google.android.datatransport.Priority;

/* loaded from: classes.dex */
public abstract class zziu {
    public static zzit zzf(String str) {
        zzin zzinVar = new zzin();
        zzinVar.zza("common");
        zzinVar.zzb(false);
        zzinVar.zzc(true);
        zzinVar.zzd(Priority.VERY_LOW);
        zzinVar.zze(0);
        return zzinVar;
    }

    public abstract String zza();

    public abstract boolean zzb();

    public abstract boolean zzc();

    public abstract Priority zzd();

    public abstract int zze();
}
