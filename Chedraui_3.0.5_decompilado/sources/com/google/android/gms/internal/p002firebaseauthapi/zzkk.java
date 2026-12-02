package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzkk implements zzam {
    private final zzkm zza;
    private final String zzb;
    private final byte[] zzc;
    private final zzki zzd;

    public zzkk(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, zzki zzkiVar) throws GeneralSecurityException {
        zzkn.zzd(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
        this.zza = new zzkm(eCPublicKey);
        this.zzc = bArr;
        this.zzb = str;
        this.zzd = zzkiVar;
    }
}
