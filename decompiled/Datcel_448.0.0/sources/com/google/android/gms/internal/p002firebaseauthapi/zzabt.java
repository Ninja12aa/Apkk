package com.google.android.gms.internal.p002firebaseauthapi;

import r2.AbstractC1195i;

/* loaded from: classes.dex */
final class zzabt implements zzafn<zzahn> {
    private final /* synthetic */ zzaeg zza;
    private final /* synthetic */ zzaam zzb;

    public zzabt(zzaam zzaamVar, zzaeg zzaegVar) {
        this.zza = zzaegVar;
        this.zzb = zzaamVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafk
    public final void zza(String str) {
        this.zza.zza(AbstractC1195i.w(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafn
    public final /* synthetic */ void zza(zzahn zzahnVar) {
        zzafl zzaflVar;
        zzahn zzahnVar2 = zzahnVar;
        zzaha zzahaVar = new zzaha(zzahnVar2.zzc());
        zzaflVar = this.zzb.zza;
        zzaflVar.zza(zzahaVar, new zzabw(this, this, this.zza, zzahnVar2));
    }
}
