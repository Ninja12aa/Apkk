package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzco extends zzav<zziz> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzco() {
        super(zziz.class, new zzcm(zzag.class));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zziz> zza() {
        return new zzcn(this, zzjc.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.REMOTE;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zziz zzc(zzyu zzyuVar) throws zzaae {
        return zziz.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zziz zzizVar) throws GeneralSecurityException {
        zzli.zzc(zzizVar.zza(), 0);
    }
}
