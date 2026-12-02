package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzlb implements zzek {
    private final SecretKey zza;
    private final byte[] zzb;
    private final byte[] zzc;

    public zzlb(byte[] bArr) throws GeneralSecurityException {
        zzli.zzb(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.zza = secretKeySpec;
        Cipher zzb = zzb();
        zzb.init(1, secretKeySpec);
        byte[] zzb2 = zzkc.zzb(zzb.doFinal(new byte[16]));
        this.zzb = zzb2;
        this.zzc = zzkc.zzb(zzb2);
    }

    private static Cipher zzb() throws GeneralSecurityException {
        return zzkp.zza.zza("AES/ECB/NoPadding");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzek
    public final byte[] zza(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] zzd;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher zzb = zzb();
        zzb.init(1, this.zza);
        int length = bArr.length;
        int max = Math.max(1, (int) Math.ceil(length / 16.0d));
        if (max * 16 == length) {
            zzd = zzkd.zze(bArr, (max - 1) * 16, this.zzb, 0, 16);
        } else {
            zzd = zzkd.zzd(zzkc.zza(Arrays.copyOfRange(bArr, (max - 1) * 16, length)), this.zzc);
        }
        byte[] bArr2 = new byte[16];
        for (int i2 = 0; i2 < max - 1; i2++) {
            bArr2 = zzb.doFinal(zzkd.zze(bArr2, 0, bArr, i2 * 16, 16));
        }
        return Arrays.copyOf(zzb.doFinal(zzkd.zzd(zzd, bArr2)), i);
    }
}
