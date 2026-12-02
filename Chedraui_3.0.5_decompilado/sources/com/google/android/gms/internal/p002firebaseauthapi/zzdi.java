package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzdi extends zzav<zzhg> {
    public zzdi() {
        super(zzhg.class, new zzdh(zzam.class));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.ASYMMETRIC_PUBLIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzhg zzc(zzyu zzyuVar) throws zzaae {
        return zzhg.zzf(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzhg zzhgVar) throws GeneralSecurityException {
        zzhg zzhgVar2 = zzhgVar;
        zzli.zzc(zzhgVar2.zza(), 0);
        zzdp.zzb(zzhgVar2.zzb());
    }
}
