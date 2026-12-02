package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzcc extends zzav<zzfl> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcc() {
        super(zzfl.class, new zzca(zzag.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzj(int i, int i2, int i3) {
        zzfn zzb = zzfo.zzb();
        zzb.zza(i);
        zzfq zzb2 = zzfr.zzb();
        zzb2.zza(16);
        zzb.zzb(zzb2.zzk());
        return new zzas(zzb.zzk(), i3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzfl> zza() {
        return new zzcb(this, zzfo.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzfl zzc(zzyu zzyuVar) throws zzaae {
        return zzfl.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzfl zzflVar) throws GeneralSecurityException {
        zzfl zzflVar2 = zzflVar;
        zzli.zzc(zzflVar2.zza(), 0);
        zzli.zzb(zzflVar2.zzf().zzd());
        if (zzflVar2.zze().zza() != 12 && zzflVar2.zze().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
