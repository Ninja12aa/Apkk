package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import com.google.firebase.auth.internal.zzai;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzpd implements zzuz<zzwq> {
    final /* synthetic */ zzwa zza;
    final /* synthetic */ zztl zzb;
    final /* synthetic */ zzpt zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpd(zzpt zzptVar, zzwa zzwaVar, Context context, zztl zztlVar) {
        this.zzc = zzptVar;
        this.zza = zzwaVar;
        this.zzb = zztlVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwq zzwqVar) {
        zzva zzvaVar;
        this.zza.zzc(zzwqVar.zze());
        zzvaVar = this.zzc.zza;
        zzvaVar.zzd(null, this.zza, new zzpc(this));
    }
}
