package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzkj implements zzal {
    private static final byte[] zza = new byte[0];
    private final ECPrivateKey zzb;
    private final zzkl zzc;
    private final String zzd;
    private final byte[] zze;
    private final zzki zzf;
    private final int zzg;

    public zzkj(ECPrivateKey eCPrivateKey, byte[] bArr, String str, int i, zzki zzkiVar) throws GeneralSecurityException {
        this.zzb = eCPrivateKey;
        this.zzc = new zzkl(eCPrivateKey);
        this.zze = bArr;
        this.zzd = str;
        this.zzg = i;
        this.zzf = zzkiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzal
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int length;
        EllipticCurve curve = this.zzb.getParams().getCurve();
        int i2 = this.zzg;
        int zza2 = zzkn.zza(curve);
        int i3 = i2 - 1;
        if (i3 == 0) {
            zza2 += zza2;
        } else if (i3 == 2) {
            i = zza2 + zza2;
            length = bArr.length;
            if (length >= i) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            return this.zzf.zzb(this.zzc.zza(Arrays.copyOfRange(bArr, 0, i), this.zzd, this.zze, null, this.zzf.zza(), this.zzg)).zza(Arrays.copyOfRange(bArr, i, length), zza);
        }
        i = zza2 + 1;
        length = bArr.length;
        if (length >= i) {
        }
    }
}
