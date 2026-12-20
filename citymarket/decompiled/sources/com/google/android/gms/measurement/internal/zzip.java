package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzip extends zzal {
    final /* synthetic */ zzjf zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzip(zzjf zzjfVar, zzgk zzgkVar) {
        super(zzgkVar);
        this.zza = zzjfVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzal
    public final void zza() {
        zzjf zzjfVar = this.zza;
        zzjfVar.zzg();
        if (zzjfVar.zzh()) {
            zzjfVar.zzs.zzau().zzk().zza("Inactivity, disconnecting from the service");
            zzjfVar.zzF();
        }
    }
}
