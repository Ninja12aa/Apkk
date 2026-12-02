package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzph implements zzuz<zzwq> {
    final /* synthetic */ zztl zza;
    final /* synthetic */ zzpt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzph(zzpt zzptVar, zztl zztlVar) {
        this.zzb = zzptVar;
        this.zza = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwq zzwqVar) {
        zzva zzvaVar;
        zzwq zzwqVar2 = zzwqVar;
        zzwg zzwgVar = new zzwg(zzwqVar2.zze());
        zzvaVar = this.zzb.zza;
        zzvaVar.zzg(zzwgVar, new zzpg(this, this, zzwqVar2));
    }
}
