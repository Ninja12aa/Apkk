package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzbo {
    public static final Charset zza = Charset.forName("UTF-8");

    public static zziw zza(zzir zzirVar) {
        zzit zza2 = zziw.zza();
        zza2.zzb(zzirVar.zzb());
        for (zziq zziqVar : zzirVar.zzg()) {
            zziu zzb = zziv.zzb();
            zzb.zzd(zziqVar.zzb().zzf());
            zzb.zzc(zziqVar.zzc());
            zzb.zzb(zziqVar.zzf());
            zzb.zza(zziqVar.zza());
            zza2.zza(zzb.zzk());
        }
        return zza2.zzk();
    }

    public static void zzb(zzir zzirVar) throws GeneralSecurityException {
        int zzb = zzirVar.zzb();
        int i = 0;
        boolean z = false;
        boolean z2 = true;
        for (zziq zziqVar : zzirVar.zzg()) {
            if (zziqVar.zzc() == zzig.ENABLED) {
                if (zziqVar.zzl()) {
                    if (zziqVar.zzf() != zzjk.UNKNOWN_PREFIX) {
                        if (zziqVar.zzc() != zzig.UNKNOWN_STATUS) {
                            if (zziqVar.zza() == zzb) {
                                if (z) {
                                    throw new GeneralSecurityException("keyset contains multiple primary keys");
                                }
                                z = true;
                            }
                            z2 &= zziqVar.zzb().zzb() == zzid.ASYMMETRIC_PUBLIC;
                            i++;
                        } else {
                            throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zziqVar.zza())));
                        }
                    } else {
                        throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zziqVar.zza())));
                    }
                } else {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zziqVar.zza())));
                }
            }
        }
        if (i == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z && !z2) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
