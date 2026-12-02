package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
final class zzdk implements zzal {
    private final zzbf<zzal> zza;

    public zzdk(zzbf<zzal> zzbfVar) {
        this.zza = zzbfVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Logger logger;
        int length = bArr.length;
        if (length > 5) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 5);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 5, length);
            Iterator<zzbd<zzal>> it = this.zza.zzd(copyOfRange).iterator();
            while (it.hasNext()) {
                try {
                    return it.next().zzc().zza(copyOfRange2, null);
                } catch (GeneralSecurityException e) {
                    logger = zzdl.zza;
                    Level level = Level.INFO;
                    String valueOf = String.valueOf(e.toString());
                    logger.logp(level, "com.google.crypto.tink.hybrid.HybridDecryptWrapper$WrappedHybridDecrypt", "decrypt", valueOf.length() != 0 ? "ciphertext prefix matches a key, but cannot decrypt: ".concat(valueOf) : new String("ciphertext prefix matches a key, but cannot decrypt: "));
                }
            }
        }
        Iterator<zzbd<zzal>> it2 = this.zza.zzd(zzaj.zza).iterator();
        while (it2.hasNext()) {
            try {
                return it2.next().zzc().zza(bArr, null);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
