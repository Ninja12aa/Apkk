package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzcr extends zzat<zzji, zzjf> {
    final /* synthetic */ zzcs zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcr(zzcs zzcsVar, Class cls) {
        super(cls);
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzji zza(zzyu zzyuVar) throws zzaae {
        return zzji.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzjf zzc(zzji zzjiVar) throws GeneralSecurityException {
        zzje zzb = zzjf.zzb();
        zzb.zza(zzjiVar);
        zzb.zzb(0);
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ void zze(zzji zzjiVar) throws GeneralSecurityException {
        zzji zzjiVar2 = zzjiVar;
        if (zzjiVar2.zze().isEmpty() || !zzjiVar2.zzf()) {
            throw new GeneralSecurityException("invalid key format: missing KEK URI or DEK template");
        }
    }
}
