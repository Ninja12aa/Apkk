package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzpb implements zzuz<zzxu> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpb(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzxu zzxuVar) {
        zzxu zzxuVar2 = zzxuVar;
        this.zzb.zzO(new zzwq(zzxuVar2.zzd(), zzxuVar2.zzc(), Long.valueOf(zzxuVar2.zzb()), "Bearer"), null, null, Boolean.valueOf(zzxuVar2.zze()), null, this.zza, this);
    }
}
