package com.google.android.gms.internal.p002firebaseauthapi;

import r2.AbstractC1195i;

/* loaded from: classes.dex */
final class zzabh implements zzafn<zzahn> {
    final /* synthetic */ zzaam zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ zzaeg zzc;

    public zzabh(zzaam zzaamVar, String str, zzaeg zzaegVar) {
        this.zzb = str;
        this.zzc = zzaegVar;
        this.zza = zzaamVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafk
    public final void zza(String str) {
        this.zzc.zza(AbstractC1195i.w(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafn
    public final /* synthetic */ void zza(zzahn zzahnVar) {
        zzafl zzaflVar;
        zzahn zzahnVar2 = zzahnVar;
        zzaha zzahaVar = new zzaha(zzahnVar2.zzc());
        zzaflVar = this.zza.zza;
        zzaflVar.zza(zzahaVar, new zzabk(this, this, zzahnVar2, this.zzb, this.zzc));
    }
}
