package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.firebase.auth.internal.zzai;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzow implements zzuz<zzwh> {
    final /* synthetic */ zzuz zza;
    final /* synthetic */ zzwq zzb;
    final /* synthetic */ zzox zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzow(zzox zzoxVar, zzuz zzuzVar, zzwq zzwqVar) {
        this.zzc = zzoxVar;
        this.zza = zzuzVar;
        this.zzb = zzwqVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuy
    public final void zza(String str) {
        this.zzc.zzb.zzh(zzai.zza(str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzuz
    public final /* bridge */ /* synthetic */ void zzb(zzwh zzwhVar) {
        List<zzwj> zzb = zzwhVar.zzb();
        if (zzb == null || zzb.isEmpty()) {
            this.zza.zza("No users.");
            return;
        }
        zzwj zzwjVar = zzb.get(0);
        zzxg zzxgVar = new zzxg();
        zzxgVar.zze(this.zzb.zze());
        zzxgVar.zzb(this.zzc.zza);
        zzox zzoxVar = this.zzc;
        zzpt.zzf(zzoxVar.zzc, zzoxVar.zzb, this.zzb, zzwjVar, zzxgVar, this.zza);
    }
}
