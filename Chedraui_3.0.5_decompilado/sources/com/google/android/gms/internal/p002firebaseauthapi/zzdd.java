package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzdd implements zzbg<zzak, zzak> {
    private static final Logger zza = Logger.getLogger(zzdd.class.getName());

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzak> zza() {
        return zzak.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzak> zzb() {
        return zzak.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* bridge */ /* synthetic */ zzak zzc(zzbf<zzak> zzbfVar) throws GeneralSecurityException {
        return new zzdc(zzbfVar);
    }
}
