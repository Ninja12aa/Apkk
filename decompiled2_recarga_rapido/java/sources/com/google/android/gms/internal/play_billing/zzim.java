package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes3.dex */
public final class zzim {
    private static final zzim zza = new zzim(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzim() {
        this(0, new int[8], new Object[8], true);
    }

    private zzim(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzim zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzim zze(zzim zzimVar, zzim zzimVar2) {
        int i = zzimVar.zzb + zzimVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzimVar.zzc, i);
        System.arraycopy(zzimVar2.zzc, 0, copyOf, zzimVar.zzb, zzimVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzimVar.zzd, i);
        System.arraycopy(zzimVar2.zzd, 0, copyOf2, zzimVar.zzb, zzimVar2.zzb);
        return new zzim(i, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzim zzf() {
        return new zzim(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i) {
        int[] iArr = this.zzc;
        if (i > iArr.length) {
            int i2 = this.zzb;
            int i3 = i2 + (i2 / 2);
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i);
            this.zzd = Arrays.copyOf(this.zzd, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzim)) {
            return false;
        }
        zzim zzimVar = (zzim) obj;
        int i = this.zzb;
        if (i == zzimVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzimVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzimVar.zzd;
                    int i3 = this.zzb;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        int i2 = i + 527;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final int zza() {
        int zzy;
        int zzz;
        int i;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            int i5 = this.zzc[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.zzd[i4]).longValue();
                    i = zzfo.zzy(i6 << 3) + 8;
                } else if (i7 == 2) {
                    int i8 = i6 << 3;
                    zzfg zzfgVar = (zzfg) this.zzd[i4];
                    int zzy2 = zzfo.zzy(i8);
                    int zzd = zzfgVar.zzd();
                    i = zzy2 + zzfo.zzy(zzd) + zzd;
                } else if (i7 == 3) {
                    int zzy3 = zzfo.zzy(i6 << 3);
                    zzy = zzy3 + zzy3;
                    zzz = ((zzim) this.zzd[i4]).zza();
                } else if (i7 == 5) {
                    ((Integer) this.zzd[i4]).intValue();
                    i = zzfo.zzy(i6 << 3) + 4;
                } else {
                    throw new IllegalStateException(new zzgr("Protocol message tag had invalid wire type."));
                }
                i3 += i;
            } else {
                int i9 = i6 << 3;
                long longValue = ((Long) this.zzd[i4]).longValue();
                zzy = zzfo.zzy(i9);
                zzz = zzfo.zzz(longValue);
            }
            i = zzy + zzz;
            i3 += i;
        }
        this.zze = i3;
        return i3;
    }

    public final int zzb() {
        int i = this.zze;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzb; i3++) {
            int i4 = this.zzc[i3] >>> 3;
            zzfg zzfgVar = (zzfg) this.zzd[i3];
            int zzy = zzfo.zzy(8);
            int zzy2 = zzfo.zzy(16) + zzfo.zzy(i4);
            int zzy3 = zzfo.zzy(24);
            int zzd = zzfgVar.zzd();
            i2 += zzy + zzy + zzy2 + zzy3 + zzfo.zzy(zzd) + zzd;
        }
        this.zze = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzim zzd(zzim zzimVar) {
        if (zzimVar.equals(zza)) {
            return this;
        }
        zzg();
        int i = this.zzb + zzimVar.zzb;
        zzm(i);
        System.arraycopy(zzimVar.zzc, 0, this.zzc, this.zzb, zzimVar.zzb);
        System.arraycopy(zzimVar.zzd, 0, this.zzd, this.zzb, zzimVar.zzb);
        this.zzb = i;
        return this;
    }

    final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzi(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzho.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzj(int i, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i2 = this.zzb;
        iArr[i2] = i;
        this.zzd[i2] = obj;
        this.zzb = i2 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzk(zzjd zzjdVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzjdVar.zzx(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzl(zzjd zzjdVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    zzjdVar.zzt(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    zzjdVar.zzm(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    zzjdVar.zzd(i4, (zzfg) obj);
                } else if (i3 == 3) {
                    zzjdVar.zzG(i4);
                    ((zzim) obj).zzl(zzjdVar);
                    zzjdVar.zzh(i4);
                } else if (i3 == 5) {
                    zzjdVar.zzk(i4, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new zzgr("Protocol message tag had invalid wire type."));
                }
            }
        }
    }
}
