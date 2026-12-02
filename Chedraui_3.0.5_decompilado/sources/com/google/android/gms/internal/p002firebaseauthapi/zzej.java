package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.logging.Logger;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzej implements zzbg<zzbb, zzbb> {
    private static final Logger zza = Logger.getLogger(zzej.class.getName());

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzbb> zza() {
        return zzbb.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Class<zzbb> zzb() {
        return zzbb.class;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* bridge */ /* synthetic */ zzbb zzc(zzbf<zzbb> zzbfVar) throws GeneralSecurityException {
        return new zzei(zzbfVar, null);
    }
}
