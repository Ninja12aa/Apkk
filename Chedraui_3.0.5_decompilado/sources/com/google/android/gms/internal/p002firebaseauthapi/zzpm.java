package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzpm implements zzuz<zzxs> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpm(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxs zzxsVar) {
        zzxs zzxsVar2 = zzxsVar;
        if (!zzxsVar2.zzm()) {
            zzpt.zzc(this.zzb, zzxsVar2, this.zza, this);
        } else {
            this.zza.zzf(new zzoa(zzxsVar2.zzg(), zzxsVar2.zzl(), zzxsVar2.zzc()));
        }
    }
}
