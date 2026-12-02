package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzoe implements zzuz<zzwq> {
    final /* synthetic */ EmailAuthCredential zza;
    final /* synthetic */ zztl zzb;
    final /* synthetic */ zzpt zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzoe(zzpt zzptVar, EmailAuthCredential emailAuthCredential, zztl zztlVar) {
        this.zzc = zzptVar;
        this.zza = emailAuthCredential;
        this.zzb = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwq zzwqVar) {
        this.zzc.zzN(new zzvy(this.zza, zzwqVar.zze()), this.zzb);
    }
}
