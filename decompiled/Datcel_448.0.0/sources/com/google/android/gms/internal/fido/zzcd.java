package com.google.android.gms.internal.fido;

import h.e;
import java.math.RoundingMode;
import java.util.Arrays;

/* loaded from: classes.dex */
final class zzcd {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzcd(String str, char[] cArr) {
        this(str, cArr, r1, false);
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i9 = 0; i9 < cArr.length; i9++) {
            char c3 = cArr[i9];
            boolean z8 = true;
            zzap.zzd(c3 < 128, "Non-ASCII character: %s", c3);
            if (bArr[c3] != -1) {
                z8 = false;
            }
            zzap.zzd(z8, "Duplicate character: %s", c3);
            bArr[c3] = (byte) i9;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzcd) {
            zzcd zzcdVar = (zzcd) obj;
            if (this.zzh == zzcdVar.zzh && Arrays.equals(this.zzf, zzcdVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzh ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    public final char zza(int i9) {
        return this.zzf[i9];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    public final zzcd zzb() {
        int i9;
        boolean z8;
        int i10 = 0;
        for (char c3 : this.zzf) {
            if (zzad.zza(c3)) {
                char[] cArr = this.zzf;
                int length = cArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        z8 = false;
                        break;
                    }
                    char c9 = cArr[i11];
                    if (c9 >= 'A' && c9 <= 'Z') {
                        z8 = true;
                        break;
                    }
                    i11++;
                }
                if (z8) {
                    throw new IllegalStateException("Cannot call upperCase() on a mixed-case alphabet");
                }
                char[] cArr2 = new char[this.zzf.length];
                while (true) {
                    char[] cArr3 = this.zzf;
                    if (i10 >= cArr3.length) {
                        break;
                    }
                    char c10 = cArr3[i10];
                    if (zzad.zza(c10)) {
                        c10 ^= 32;
                    }
                    cArr2[i10] = (char) c10;
                    i10++;
                }
                zzcd zzcdVar = new zzcd(this.zze.concat(".upperCase()"), cArr2);
                if (!this.zzh || zzcdVar.zzh) {
                    return zzcdVar;
                }
                byte[] bArr = zzcdVar.zzg;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                for (i9 = 65; i9 <= 90; i9++) {
                    int i12 = i9 | 32;
                    byte[] bArr2 = zzcdVar.zzg;
                    byte b9 = bArr2[i9];
                    byte b10 = bArr2[i12];
                    if (b9 == -1) {
                        copyOf[i9] = b10;
                    } else {
                        char c11 = (char) i9;
                        char c12 = (char) i12;
                        if (b10 != -1) {
                            throw new IllegalStateException(zzaq.zza("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c11), Character.valueOf(c12)));
                        }
                        copyOf[i12] = b9;
                    }
                }
                return new zzcd(zzcdVar.zze.concat(".ignoreCase()"), zzcdVar.zzf, copyOf, true);
            }
        }
        return this;
    }

    public final boolean zzc(char c3) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }

    private zzcd(String str, char[] cArr, byte[] bArr, boolean z8) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int zzb = zzcj.zzb(length, RoundingMode.UNNECESSARY);
            this.zzb = zzb;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(zzb);
            int i9 = 1 << (3 - numberOfTrailingZeros);
            this.zzc = i9;
            this.zzd = zzb >> numberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i9];
            for (int i10 = 0; i10 < this.zzd; i10++) {
                zArr[zzcj.zza(i10 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = z8;
        } catch (ArithmeticException e9) {
            throw new IllegalArgumentException(e.i(cArr.length, "Illegal alphabet length "), e9);
        }
    }
}
