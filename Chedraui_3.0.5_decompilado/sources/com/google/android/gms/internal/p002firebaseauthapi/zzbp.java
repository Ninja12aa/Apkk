package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzbp {
    public static final String zza;
    public static final String zzb;

    @Deprecated
    public static final zzjn zzc;

    @Deprecated
    public static final zzjn zzd;

    @Deprecated
    public static final zzjn zze;

    static {
        new zzbw();
        zza = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        new zzcf();
        zzb = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        new zzci();
        new zzcc();
        new zzco();
        new zzcs();
        new zzcl();
        new zzcv();
        zzjn zzb2 = zzjn.zzb();
        zzc = zzb2;
        zzd = zzb2;
        zze = zzb2;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzbn.zzn(new zzbt());
        zzeg.zza();
        zzbn.zzm(new zzbw(), true);
        zzbn.zzm(new zzcf(), true);
        zzbn.zzm(new zzcc(), true);
        zzci.zzj(true);
        zzbn.zzm(new zzcl(), true);
        zzbn.zzm(new zzco(), true);
        zzbn.zzm(new zzcs(), true);
        zzbn.zzm(new zzcv(), true);
    }
}
