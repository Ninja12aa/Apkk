package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzpg implements zzuz<zzwh> {
    final /* synthetic */ zzuz zza;
    final /* synthetic */ zzwq zzb;
    final /* synthetic */ zzph zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzpg(zzph zzphVar, zzuz zzuzVar, zzwq zzwqVar) {
        this.zzc = zzphVar;
        this.zza = zzuzVar;
        this.zzb = zzwqVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zza.zza(str);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwh zzwhVar) {
        List<zzwj> zzb = zzwhVar.zzb();
        if (zzb == null || zzb.isEmpty()) {
            this.zza.zza("No users");
        } else {
            this.zzc.zza.zzi(this.zzb, zzb.get(0));
        }
    }
}
