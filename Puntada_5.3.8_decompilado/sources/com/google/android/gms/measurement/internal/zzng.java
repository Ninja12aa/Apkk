package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzng implements Callable {
    private final /* synthetic */ zzo zza;
    private final /* synthetic */ zznc zzb;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        if (!this.zzb.zzb((String) Preconditions.checkNotNull(this.zza.zza)).zzj() || !zzin.zzb(this.zza.zzt).zzj()) {
            this.zzb.zzj().zzp().zza("Analytics storage consent denied. Returning null app instance id");
            return null;
        }
        zzg zza = this.zzb.zza(this.zza);
        if (zza == null) {
            this.zzb.zzj().zzu().zza("App info was null when attempting to get app instance id");
            return null;
        }
        return zza.zzad();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzng(zznc zzncVar, zzo zzoVar) {
        this.zza = zzoVar;
        this.zzb = zzncVar;
    }
}
