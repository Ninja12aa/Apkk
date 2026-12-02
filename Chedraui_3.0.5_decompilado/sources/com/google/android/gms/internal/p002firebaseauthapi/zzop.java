package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzop implements zzuz<zzxz> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzop(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxz zzxzVar) {
        zzxz zzxzVar2 = zzxzVar;
        this.zzb.zzO(new zzwq(zzxzVar2.zze(), zzxzVar2.zzc(), Long.valueOf(zzxzVar2.zzb()), "Bearer"), null, null, Boolean.valueOf(zzxzVar2.zzg()), null, this.zza, this);
    }
}
