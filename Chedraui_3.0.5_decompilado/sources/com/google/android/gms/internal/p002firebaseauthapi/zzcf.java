package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzcf extends zzav<zzfu> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcf() {
        super(zzfu.class, new zzcd(zzag.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzj(int i, int i2) {
        zzfw zzb = zzfx.zzb();
        zzb.zza(i);
        return new zzas(zzb.zzk(), i2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzfu> zza() {
        return new zzce(this, zzfx.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzfu zzc(zzyu zzyuVar) throws zzaae {
        return zzfu.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzfu zzfuVar) throws GeneralSecurityException {
        zzfu zzfuVar2 = zzfuVar;
        zzli.zzc(zzfuVar2.zza(), 0);
        zzli.zzb(zzfuVar2.zze().zzd());
    }
}
