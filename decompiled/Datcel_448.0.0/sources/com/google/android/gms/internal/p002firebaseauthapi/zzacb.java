package com.google.android.gms.internal.p002firebaseauthapi;

import X4.F;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
final class zzacb implements zzafn<zzahn> {
    private final /* synthetic */ F zza;
    private final /* synthetic */ zzaeg zzb;
    private final /* synthetic */ zzaam zzc;

    public zzacb(zzaam zzaamVar, F f9, zzaeg zzaegVar) {
        this.zza = f9;
        this.zzb = zzaegVar;
        this.zzc = zzaamVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafk
    public final void zza(String str) {
        this.zzb.zza(AbstractC1195i.w(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafn
    public final void zza(zzahn zzahnVar) {
        zzahn zzahnVar2 = zzahnVar;
        zzaid zzaidVar = new zzaid();
        zzaidVar.zzd(zzahnVar2.zzc());
        F f9 = this.zza;
        if (f9.f7489c || f9.f7487a != null) {
            zzaidVar.zzb(f9.f7487a);
        }
        F f10 = this.zza;
        if (f10.f7490d || f10.f7491e != null) {
            zzaidVar.zzg(f10.f7488b);
        }
        zzaam.zza(this.zzc, this.zzb, zzahnVar2, zzaidVar, this);
    }
}
