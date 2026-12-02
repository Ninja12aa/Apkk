package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzof implements zzuz<zzvz> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzof(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzvz zzvzVar) {
        zzvz zzvzVar2 = zzvzVar;
        if (zzvzVar2.zzg()) {
            this.zza.zzf(new zzoa(zzvzVar2.zzd(), zzvzVar2.zzf(), null));
        } else {
            this.zzb.zzO(new zzwq(zzvzVar2.zze(), zzvzVar2.zzc(), Long.valueOf(zzvzVar2.zzb()), "Bearer"), null, null, Boolean.valueOf(zzvzVar2.zzh()), null, this.zza, this);
        }
    }
}
