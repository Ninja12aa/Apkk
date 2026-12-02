package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzda extends zzav<zzgg> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzda() {
        super(zzgg.class, new zzcy(zzak.class));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzgg> zza() {
        return new zzcz(this, zzgj.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzgg zzc(zzyu zzyuVar) throws zzaae {
        return zzgg.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzgg zzggVar) throws GeneralSecurityException {
        zzgg zzggVar2 = zzggVar;
        zzli.zzc(zzggVar2.zza(), 0);
        if (zzggVar2.zze().zzd() == 64) {
            return;
        }
        int zzd = zzggVar2.zze().zzd();
        StringBuilder sb = new StringBuilder(61);
        sb.append("invalid key size: ");
        sb.append(zzd);
        sb.append(". Valid keys must have 64 bytes.");
        throw new InvalidKeyException(sb.toString());
    }
}
