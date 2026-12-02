package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzbw extends zzav<zzew> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbw() {
        super(zzew.class, new zzbu(zzag.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ zzas zzj(int i, int i2, int i3, int i4, zzhq zzhqVar, int i5) {
        zzfe zzb = zzff.zzb();
        zzfh zzb2 = zzfi.zzb();
        zzb2.zza(16);
        zzb.zzb(zzb2.zzk());
        zzb.zza(i);
        zzff zzk = zzb.zzk();
        zzhv zzb3 = zzhw.zzb();
        zzhy zzc = zzhz.zzc();
        zzc.zza(zzhqVar);
        zzc.zzb(i4);
        zzb3.zzb(zzc.zzk());
        zzb3.zza(32);
        zzhw zzk2 = zzb3.zzk();
        zzey zza = zzez.zza();
        zza.zza(zzk);
        zza.zzb(zzk2);
        return new zzas(zza.zzk(), i5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzat<?, zzew> zza() {
        return new zzbv(this, zzez.class);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final zzid zzb() {
        return zzid.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ zzew zzc(zzyu zzyuVar) throws zzaae {
        return zzew.zzd(zzyuVar, zzzj.zza());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final String zzg() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzav
    public final /* bridge */ /* synthetic */ void zzi(zzew zzewVar) throws GeneralSecurityException {
        zzew zzewVar2 = zzewVar;
        zzli.zzc(zzewVar2.zza(), 0);
        new zzbz();
        zzbz.zzk(zzewVar2.zze());
        new zzef();
        zzef.zzl(zzewVar2.zzf());
    }
}
