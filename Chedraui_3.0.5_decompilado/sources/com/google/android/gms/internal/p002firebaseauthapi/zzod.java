package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzod implements zzuz<zzxx> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzod(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxx zzxxVar) {
        zzxx zzxxVar2 = zzxxVar;
        if (zzxxVar2.zzg()) {
            this.zza.zzf(new zzoa(zzxxVar2.zzd(), zzxxVar2.zzf(), null));
        } else {
            this.zzb.zzO(new zzwq(zzxxVar2.zze(), zzxxVar2.zzc(), Long.valueOf(zzxxVar2.zzb()), "Bearer"), null, null, false, null, this.zza, this);
        }
    }
}
