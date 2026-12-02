package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzed extends zzau<zzbb, zzht> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzed(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzau
    public final /* bridge */ /* synthetic */ zzbb zzb(zzht zzhtVar) throws GeneralSecurityException {
        zzht zzhtVar2 = zzhtVar;
        zzhq zzb = zzhtVar2.zzf().zzb();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzhtVar2.zzg().zzs(), "HMAC");
        int zza = zzhtVar2.zzf().zza();
        zzhq zzhqVar = zzhq.UNKNOWN_HASH;
        int ordinal = zzb.ordinal();
        if (ordinal == 1) {
            return new zzle(new zzld("HMACSHA1", secretKeySpec), zza);
        }
        if (ordinal == 2) {
            return new zzle(new zzld("HMACSHA384", secretKeySpec), zza);
        }
        if (ordinal == 3) {
            return new zzle(new zzld("HMACSHA256", secretKeySpec), zza);
        }
        if (ordinal == 4) {
            return new zzle(new zzld("HMACSHA512", secretKeySpec), zza);
        }
        if (ordinal == 5) {
            return new zzle(new zzld("HMACSHA224", secretKeySpec), zza);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
