package com.google.android.gms.internal.p002firebaseauthapi;

import h.e;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* loaded from: classes.dex */
final class zzlk implements zzmb {
    private final int zza;

    public zzlk(int i9) {
        if (i9 != 16 && i9 != 32) {
            throw new InvalidAlgorithmParameterException(e.i(i9, "Unsupported key length: "));
        }
        this.zza = i9;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmb
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmb
    public final int zzb() {
        return 12;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmb
    public final byte[] zzc() {
        int i9 = this.zza;
        if (i9 == 16) {
            return zzmn.zzi;
        }
        if (i9 == 32) {
            return zzmn.zzj;
        }
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzmb
    public final byte[] zza(byte[] bArr, byte[] bArr2, byte[] bArr3, int i9, byte[] bArr4) {
        if (bArr.length == this.zza) {
            return new zzhr(bArr).zza(bArr2, bArr3, i9, bArr4);
        }
        throw new InvalidAlgorithmParameterException(e.i(bArr.length, "Unexpected key length: "));
    }
}
