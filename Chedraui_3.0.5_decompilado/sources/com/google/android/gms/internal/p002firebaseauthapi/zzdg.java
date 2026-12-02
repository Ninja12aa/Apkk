package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzdg extends zzbi<zzhd, zzhg> {
    private static final byte[] zza = new byte[0];

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdg() {
        super(zzhd.class, zzhg.class, new zzde(zzal.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzk(zzhl zzhlVar, zzhq zzhqVar, zzgr zzgrVar, zzaq zzaqVar, byte[] bArr, int i) {
        zzjk zzjkVar;
        zzgw zza2 = zzgx.zza();
        zzhi zza3 = zzhj.zza();
        zza3.zza(zzhlVar);
        zza3.zzb(zzhqVar);
        zza3.zzc(zzyu.zzn(bArr));
        zzhj zzk = zza3.zzk();
        zzii zza4 = zzij.zza();
        zza4.zzb(zzaqVar.zzb());
        zza4.zzc(zzyu.zzn(zzaqVar.zzc()));
        int zzd = zzaqVar.zzd() - 1;
        if (zzd == 0) {
            zzjkVar = zzjk.TINK;
        } else if (zzd == 1) {
            zzjkVar = zzjk.LEGACY;
        } else if (zzd != 2) {
            zzjkVar = zzjk.CRUNCHY;
        } else {
            zzjkVar = zzjk.RAW;
        }
        zza4.zza(zzjkVar);
        zzij zzk2 = zza4.zzk();
        zzgt zza5 = zzgu.zza();
        zza5.zza(zzk2);
        zzgu zzk3 = zza5.zzk();
        zzgz zzc = zzha.zzc();
        zzc.zzc(zzk);
        zzc.zza(zzk3);
        zzc.zzb(zzgrVar);
        zza2.zza(zzc.zzk());
        return new zzas(zza2.zzk(), i);
    }

    public static final void zzl(zzhd zzhdVar) throws GeneralSecurityException {
        if (zzhdVar.zzf().zzd() != 0) {
            zzli.zzc(zzhdVar.zza(), 0);
            zzdp.zzb(zzhdVar.zze().zzb());
            return;
        }
        throw new GeneralSecurityException("invalid ECIES private key");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<zzgx, zzhd> zza() {
        return new zzdf(this, zzgx.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzaaz zzc(zzyu zzyuVar) throws zzaae {
        return zzhd.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzaaz zzaazVar) throws GeneralSecurityException {
        zzl((zzhd) zzaazVar);
    }
}
