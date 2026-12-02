package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzpc implements zzuz<zzwb> {
    final /* synthetic */ zzpd zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpc(zzpd zzpdVar) {
        this.zza = zzpdVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwb zzwbVar) {
        zzwb zzwbVar2 = zzwbVar;
        this.zza.zzc.zzO(new zzwq(zzwbVar2.zzc(), zzwbVar2.zzb(), Long.valueOf(zzws.zza(zzwbVar2.zzb())), "Bearer"), null, null, false, null, this.zza.zzb, this);
    }
}
