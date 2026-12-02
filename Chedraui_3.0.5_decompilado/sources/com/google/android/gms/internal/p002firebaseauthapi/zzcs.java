package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzcs extends zzav<zzjf> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcs() {
        super(zzjf.class, new zzcq(zzag.class));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzjf> zza() {
        return new zzcr(this, zzji.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.REMOTE;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzjf zzc(zzyu zzyuVar) throws zzaae {
        return zzjf.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzjf zzjfVar) throws GeneralSecurityException {
        zzli.zzc(zzjfVar.zza(), 0);
    }
}
