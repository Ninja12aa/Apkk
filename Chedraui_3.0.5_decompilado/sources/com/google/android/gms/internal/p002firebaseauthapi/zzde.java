package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzde extends zzau<zzal, zzhd> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzde(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzau
    public final /* bridge */ /* synthetic */ zzal zzb(zzhd zzhdVar) throws GeneralSecurityException {
        zzhd zzhdVar2 = zzhdVar;
        zzha zzb = zzhdVar2.zze().zzb();
        zzhj zzf = zzb.zzf();
        int zzc = zzdp.zzc(zzf.zzd());
        byte[] zzs = zzhdVar2.zzf().zzs();
        return new zzkj((ECPrivateKey) zzkp.zzg.zza("EC").generatePrivate(new ECPrivateKeySpec(new BigInteger(1, zzs), zzkn.zzf(zzc))), zzf.zzf().zzs(), zzdp.zza(zzf.zze()), zzdp.zzd(zzb.zza()), new zzdq(zzb.zzb().zzd()));
    }
}
