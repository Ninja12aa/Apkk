package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzby extends zzat<zzff, zzfc> {
    final /* synthetic */ zzbz zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzby(zzbz zzbzVar, Class cls) {
        super(cls);
        this.zza = zzbzVar;
    }

    public static final zzfc zzg(zzff zzffVar) throws GeneralSecurityException {
        zzfb zzb = zzfc.zzb();
        zzb.zzb(zzffVar.zzf());
        zzb.zza(zzyu.zzn(zzlg.zza(zzffVar.zza())));
        zzb.zzc(0);
        return zzb.zzk();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzff zza(zzyu zzyuVar) throws zzaae {
        return zzff.zze(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    public final /* bridge */ /* synthetic */ zzfc zzc(zzff zzffVar) throws GeneralSecurityException {
        return zzg(zzffVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzat
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final void zze(zzff zzffVar) throws GeneralSecurityException {
        zzli.zzb(zzffVar.zza());
        zzbz zzbzVar = this.zza;
        zzbz.zzl(zzffVar.zzf());
    }
}
