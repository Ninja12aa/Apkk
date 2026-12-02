package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzaaz;
import java.security.GeneralSecurityException;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzao<KeyFormatProtoT extends zzaaz, KeyProtoT extends zzaaz> {
    final zzat<KeyFormatProtoT, KeyProtoT> zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzao(zzat<KeyFormatProtoT, KeyProtoT> zzatVar) {
        this.zza = zzatVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final KeyProtoT zza(zzyu zzyuVar) throws GeneralSecurityException, zzaae {
        KeyFormatProtoT zza = this.zza.zza(zzyuVar);
        this.zza.zze(zza);
        return this.zza.zzc(zza);
    }
}
