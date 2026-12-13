package com.google.android.recaptcha.internal;

import h.e;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzkd {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzkd(String str, char[] cArr) {
        this(str, cArr, r1, false);
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i9 = 0; i9 < cArr.length; i9++) {
            char c3 = cArr[i9];
            boolean z8 = true;
            zzjf.zzc(c3 < 128, "Non-ASCII character: %s", c3);
            if (bArr[c3] != -1) {
                z8 = false;
            }
            zzjf.zzc(z8, "Duplicate character: %s", c3);
            bArr[c3] = (byte) i9;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzkd) {
            zzkd zzkdVar = (zzkd) obj;
            boolean z8 = zzkdVar.zzi;
            if (Arrays.equals(this.zzf, zzkdVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + 1237;
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i9) {
        return this.zzf[i9];
    }

    public final int zzb(char c3) {
        if (c3 > 127) {
            throw new zzkf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        byte b9 = this.zzg[c3];
        if (b9 != -1) {
            return b9;
        }
        if (c3 <= ' ' || c3 == 127) {
            throw new zzkf("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        throw new zzkf("Unrecognized character: " + c3);
    }

    public final boolean zzc(int i9) {
        return this.zzh[i9 % this.zzc];
    }

    public final boolean zzd(char c3) {
        return this.zzg[61] != -1;
    }

    private zzkd(String str, char[] cArr, byte[] bArr, boolean z8) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int zzb = zzkj.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = zzb;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(zzb);
            int i9 = 1 << (3 - numberOfTrailingZeros);
            this.zzc = i9;
            this.zzd = zzb >> numberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i9];
            for (int i10 = 0; i10 < this.zzd; i10++) {
                zArr[zzkj.zza(i10 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = zArr;
            this.zzi = false;
        } catch (ArithmeticException e9) {
            throw new IllegalArgumentException(e.i(cArr.length, "Illegal alphabet length "), e9);
        }
    }
}
