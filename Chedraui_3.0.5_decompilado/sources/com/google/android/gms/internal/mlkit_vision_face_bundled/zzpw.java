package com.google.android.gms.internal.mlkit_vision_face_bundled;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.mlkit:face-detection@@16.1.2 */
/* loaded from: classes2.dex */
public final class zzpw {
    private static final zzpw zza = new zzpw(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzpw() {
        this(0, new int[8], new Object[8], true);
    }

    private zzpw(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zze = -1;
        this.zzb = i;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z;
    }

    public static zzpw zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzpw zzd(zzpw zzpwVar, zzpw zzpwVar2) {
        int i = zzpwVar.zzb + zzpwVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzpwVar.zzc, i);
        System.arraycopy(zzpwVar2.zzc, 0, copyOf, zzpwVar.zzb, zzpwVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzpwVar.zzd, i);
        System.arraycopy(zzpwVar2.zzd, 0, copyOf2, zzpwVar.zzb, zzpwVar2.zzb);
        return new zzpw(i, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzpw zze() {
        return new zzpw(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzpw)) {
            return false;
        }
        zzpw zzpwVar = (zzpw) obj;
        int i = this.zzb;
        if (i == zzpwVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzpwVar.zzc;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzpwVar.zzd;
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
        int i2 = (i + 527) * 31;
        int[] iArr = this.zzc;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.zzd;
        int i7 = this.zzb;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public final int zza() {
        int zzD;
        int zzE;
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
                    i = zzmy.zzD(i6 << 3) + 8;
                } else if (i7 == 2) {
                    zzmr zzmrVar = (zzmr) this.zzd[i4];
                    int zzD2 = zzmy.zzD(i6 << 3);
                    int zzd = zzmrVar.zzd();
                    i3 += zzD2 + zzmy.zzD(zzd) + zzd;
                } else if (i7 == 3) {
                    int zzC = zzmy.zzC(i6);
                    zzD = zzC + zzC;
                    zzE = ((zzpw) this.zzd[i4]).zza();
                } else if (i7 == 5) {
                    ((Integer) this.zzd[i4]).intValue();
                    i = zzmy.zzD(i6 << 3) + 4;
                } else {
                    throw new IllegalStateException(zzoa.zza());
                }
                i3 += i;
            } else {
                long longValue = ((Long) this.zzd[i4]).longValue();
                zzD = zzmy.zzD(i6 << 3);
                zzE = zzmy.zzE(longValue);
            }
            i = zzD + zzE;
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
            int i4 = this.zzc[i3];
            zzmr zzmrVar = (zzmr) this.zzd[i3];
            int zzD = zzmy.zzD(8);
            int zzd = zzmrVar.zzd();
            i2 += zzD + zzD + zzmy.zzD(16) + zzmy.zzD(i4 >>> 3) + zzmy.zzD(24) + zzmy.zzD(zzd) + zzd;
        }
        this.zze = i2;
        return i2;
    }

    public final void zzf() {
        this.zzf = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzg(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzox.zzb(sb, i, String.valueOf(this.zzc[i2] >>> 3), this.zzd[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzh(int i, Object obj) {
        if (this.zzf) {
            int i2 = this.zzb;
            int[] iArr = this.zzc;
            if (i2 == iArr.length) {
                int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
                this.zzc = Arrays.copyOf(iArr, i3);
                this.zzd = Arrays.copyOf(this.zzd, i3);
            }
            int[] iArr2 = this.zzc;
            int i4 = this.zzb;
            iArr2[i4] = i;
            this.zzd[i4] = obj;
            this.zzb = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzi(zzmz zzmzVar) throws IOException {
        for (int i = 0; i < this.zzb; i++) {
            zzmzVar.zzw(this.zzc[i] >>> 3, this.zzd[i]);
        }
    }

    public final void zzj(zzmz zzmzVar) throws IOException {
        if (this.zzb != 0) {
            for (int i = 0; i < this.zzb; i++) {
                int i2 = this.zzc[i];
                Object obj = this.zzd[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    zzmzVar.zzt(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzmzVar.zzm(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzmzVar.zzd(i3, (zzmr) obj);
                } else if (i4 == 3) {
                    zzmzVar.zzF(i3);
                    ((zzpw) obj).zzj(zzmzVar);
                    zzmzVar.zzh(i3);
                } else if (i4 == 5) {
                    zzmzVar.zzk(i3, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(zzoa.zza());
                }
            }
        }
    }
}
