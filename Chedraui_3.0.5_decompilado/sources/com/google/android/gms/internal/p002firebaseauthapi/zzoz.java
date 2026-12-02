package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzoz implements zzuz<zzwq> {
    final /* synthetic */ String zza;
    final /* synthetic */ zztl zzb;
    final /* synthetic */ zzpt zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoz(zzpt zzptVar, String str, zztl zztlVar) {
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
        zzya zzyaVar = new zzya(zzwqVar.zze(), this.zza);
        zzvaVar = this.zzc.zza;
        zzvaVar.zzu(zzyaVar, new zzoy(this));
    }
}
