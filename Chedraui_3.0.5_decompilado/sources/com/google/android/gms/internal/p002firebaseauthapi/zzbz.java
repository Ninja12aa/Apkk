package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzbz extends zzav<zzfc> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbz() {
        super(zzfc.class, new zzbx(zzkz.class));
    }

    public static final void zzk(zzfc zzfcVar) throws GeneralSecurityException {
        zzli.zzc(zzfcVar.zza(), 0);
        zzli.zzb(zzfcVar.zzg().zzd());
        zzl(zzfcVar.zzf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzl(zzfi zzfiVar) throws GeneralSecurityException {
        if (zzfiVar.zza() < 12 || zzfiVar.zza() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzfc> zza() {
        return new zzby(this, zzff.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzfc zzc(zzyu zzyuVar) throws zzaae {
        return zzfc.zze(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzfc zzfcVar) throws GeneralSecurityException {
        zzk(zzfcVar);
    }
}
