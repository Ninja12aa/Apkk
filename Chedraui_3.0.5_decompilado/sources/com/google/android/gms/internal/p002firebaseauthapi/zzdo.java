package com.google.android.gms.internal.p002firebaseauthapi;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
@Deprecated
/* loaded from: classes.dex */
public final class zzdo {
    public static final zzij zza;
    public static final zzij zzb;
    public static final zzij zzc;
    private static final byte[] zzd;

    static {
        byte[] bArr = new byte[0];
        zzd = bArr;
        zza = zza(zzhl.NIST_P256, zzhq.SHA256, zzgr.UNCOMPRESSED, zzbq.zza, zzjk.TINK, bArr);
        zzb = zza(zzhl.NIST_P256, zzhq.SHA256, zzgr.COMPRESSED, zzbq.zza, zzjk.RAW, bArr);
        zzc = zza(zzhl.NIST_P256, zzhq.SHA256, zzgr.UNCOMPRESSED, zzbq.zze, zzjk.TINK, bArr);
    }

    public static zzij zza(zzhl zzhlVar, zzhq zzhqVar, zzgr zzgrVar, zzij zzijVar, zzjk zzjkVar, byte[] bArr) {
        zzgw zza2 = zzgx.zza();
        zzhi zza3 = zzhj.zza();
        zza3.zza(zzhlVar);
        zza3.zzb(zzhqVar);
        zza3.zzc(zzyu.zzn(bArr));
        zzhj zzk = zza3.zzk();
        zzgt zza4 = zzgu.zza();
        zza4.zza(zzijVar);
        zzgu zzk2 = zza4.zzk();
        zzgz zzc2 = zzha.zzc();
        zzc2.zzc(zzk);
        zzc2.zza(zzk2);
        zzc2.zzb(zzgrVar);
        zza2.zza(zzc2.zzk());
        zzgx zzk3 = zza2.zzk();
        zzii zza5 = zzij.zza();
        new zzdg();
        zza5.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zza5.zza(zzjkVar);
        zza5.zzc(zzk3.zzo());
        return zza5.zzk();
    }
}
