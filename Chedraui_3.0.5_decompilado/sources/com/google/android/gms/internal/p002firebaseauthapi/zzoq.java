package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzoq implements zzuz<zzwq> {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zztl zzc;
    final /* synthetic */ zzpt zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoq(zzpt zzptVar, String str, String str2, zztl zztlVar) {
        this.zzd = zzptVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zzc.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwq zzwqVar) {
        zzwq zzwqVar2 = zzwqVar;
        zzxg zzxgVar = new zzxg();
        zzxgVar.zze(zzwqVar2.zze());
        zzxgVar.zzd(this.zza);
        zzxgVar.zzg(this.zzb);
        zzpt.zzd(this.zzd, this.zzc, zzwqVar2, zzxgVar, this);
    }
}
