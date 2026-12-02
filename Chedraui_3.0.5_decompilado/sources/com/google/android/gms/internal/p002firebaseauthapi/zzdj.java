package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzdj {

    @Deprecated
    public static final zzjn zza;

    @Deprecated
    public static final zzjn zzb;

    @Deprecated
    public static final zzjn zzc;

    static {
        new zzdi();
        new zzdg();
        zza = zzjn.zzb();
        zzb = zzjn.zzb();
        zzc = zzjn.zzb();
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzbn.zzn(new zzdl());
        zzbn.zzn(new zzdn());
        zzbp.zza();
        zzbn.zzl(new zzdg(), new zzdi(), true);
    }
}
