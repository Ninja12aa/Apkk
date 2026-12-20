package com.google.android.gms.internal.location;

/* loaded from: classes.dex */
final class zzk implements zzbi<zzal> {
    private final /* synthetic */ zzh zza;

    zzk(zzh zzhVar) {
        this.zza = zzhVar;
    }

    @Override // com.google.android.gms.internal.location.zzbi
    public final void zza() {
        this.zza.checkConnected();
    }

    @Override // com.google.android.gms.internal.location.zzbi
    public final /* synthetic */ zzal zzb() {
        return (zzal) this.zza.getService();
    }
}
