package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzoc implements zzuz<zzxj> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoc(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxj zzxjVar) {
        zzxj zzxjVar2 = zzxjVar;
        this.zzb.zzO(new zzwq(zzxjVar2.zzd(), zzxjVar2.zzc(), Long.valueOf(zzxjVar2.zzb()), "Bearer"), null, null, true, null, this.zza, this);
    }
}
