package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzdl implements zzbg<zzal, zzal> {
    private static final Logger zza = Logger.getLogger(zzdl.class.getName());

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzal> zza() {
        return zzal.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzal> zzb() {
        return zzal.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* bridge */ /* synthetic */ zzal zzc(zzbf<zzal> zzbfVar) throws GeneralSecurityException {
        return new zzdk(zzbfVar);
    }
}
