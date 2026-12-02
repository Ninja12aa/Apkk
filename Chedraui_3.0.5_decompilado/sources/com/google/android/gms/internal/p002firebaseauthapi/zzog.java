package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzog implements zzuz<zzwh> {
    final /* synthetic */ zzuy zza;
    final /* synthetic */ zztl zzb;
    final /* synthetic */ zzwq zzc;
    final /* synthetic */ zzxg zzd;
    final /* synthetic */ zzpt zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzog(zzpt zzptVar, zzuy zzuyVar, zztl zztlVar, zzwq zzwqVar, zzxg zzxgVar) {
        this.zze = zzptVar;
        this.zza = zzuyVar;
        this.zzb = zztlVar;
        this.zzc = zzwqVar;
        this.zzd = zzxgVar;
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
            zzpt.zzf(this.zze, this.zzb, this.zzc, zzb.get(0), this.zzd, this.zza);
        }
    }
}
