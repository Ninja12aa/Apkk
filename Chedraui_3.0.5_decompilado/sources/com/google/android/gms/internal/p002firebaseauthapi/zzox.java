package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzox implements zzuz<zzwq> {
    final /* synthetic */ String zza;
    final /* synthetic */ zztl zzb;
    final /* synthetic */ zzpt zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzox(zzpt zzptVar, String str, zztl zztlVar) {
        this.zzc = zzptVar;
        this.zza = str;
        this.zzb = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwq zzwqVar) {
        zzva zzvaVar;
        zzwq zzwqVar2 = zzwqVar;
        zzwg zzwgVar = new zzwg(zzwqVar2.zze());
        zzvaVar = this.zzc.zza;
        zzvaVar.zzg(zzwgVar, new zzow(this, this, zzwqVar2));
    }
}
