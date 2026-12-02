package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzbt implements zzbg<zzag, zzag> {
    private static final Logger zza = Logger.getLogger(zzbt.class.getName());

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzag> zza() {
        return zzag.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzag> zzb() {
        return zzag.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* bridge */ /* synthetic */ zzag zzc(zzbf<zzag> zzbfVar) throws GeneralSecurityException {
        return new zzbs(zzbfVar, null);
    }
}
