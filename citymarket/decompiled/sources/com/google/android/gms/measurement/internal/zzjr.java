package com.google.android.gms.measurement.internal;

/* loaded from: classes2.dex */
final class zzjr extends zzal {
    final /* synthetic */ zzjs zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzjr(zzjs zzjsVar, zzgk zzgkVar) {
        super(zzgkVar);
        this.zza = zzjsVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzal
    public final void zza() {
        zzjs zzjsVar = this.zza;
        zzjsVar.zzc.zzg();
        zzjsVar.zzd(false, false, zzjsVar.zzc.zzs.zzay().elapsedRealtime());
        zzjsVar.zzc.zzs.zzB().zzc(zzjsVar.zzc.zzs.zzay().elapsedRealtime());
    }
}
