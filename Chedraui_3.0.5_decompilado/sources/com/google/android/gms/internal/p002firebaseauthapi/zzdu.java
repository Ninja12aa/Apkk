package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzdu {
    public static final /* synthetic */ int zza = 0;
    private static final String zzb = "zzdu";
    private final zzay zzc;
    private final zzag zzd;
    private final zzax zze;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzdu(zzdt zzdtVar, zzds zzdsVar) throws GeneralSecurityException, IOException {
        this.zzc = zzdt.zzc(zzdtVar);
        this.zzd = zzdt.zza(zzdtVar);
        this.zze = zzdt.zzb(zzdtVar);
    }

    public final synchronized zzaw zza() throws GeneralSecurityException {
        return this.zze.zzb();
    }
}
