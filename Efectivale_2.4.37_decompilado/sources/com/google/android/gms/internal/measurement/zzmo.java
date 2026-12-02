package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzmo {
    private static final zzmo zza = new zzmo(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzmo(int i6, int[] iArr, Object[] objArr, boolean z6) {
        this.zze = -1;
        this.zzb = i6;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z6;
    }

    public static zzmo zzc() {
        return zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmo zzd(zzmo zzmoVar, zzmo zzmoVar2) {
        int i6 = zzmoVar.zzb + zzmoVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzmoVar.zzc, i6);
        System.arraycopy(zzmoVar2.zzc, 0, copyOf, zzmoVar.zzb, zzmoVar2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzmoVar.zzd, i6);
        System.arraycopy(zzmoVar2.zzd, 0, copyOf2, zzmoVar.zzb, zzmoVar2.zzb);
        return new zzmo(i6, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzmo zze() {
        return new zzmo(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmo)) {
            return false;
        }
        zzmo zzmoVar = (zzmo) obj;
        int i6 = this.zzb;
        if (i6 == zzmoVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzmoVar.zzc;
            int i7 = 0;
            while (true) {
                if (i7 < i6) {
                    if (iArr[i7] != iArr2[i7]) {
                        break;
                    }
                    i7++;
                } else {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzmoVar.zzd;
                    int i8 = this.zzb;
                    for (int i9 = 0; i9 < i8; i9++) {
                        if (objArr[i9].equals(objArr2[i9])) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.zzb;
        int i7 = (i6 + 527) * 31;
        int[] iArr = this.zzc;
        int i8 = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i6; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = (i7 + i9) * 31;
        Object[] objArr = this.zzd;
        int i12 = this.zzb;
        for (int i13 = 0; i13 < i12; i13++) {
            i8 = (i8 * 31) + objArr[i13].hashCode();
        }
        return i11 + i8;
    }

    public final int zza() {
        int zzA;
        int zzB;
        int i6;
        int i7 = this.zze;
        if (i7 == -1) {
            int i8 = 0;
            for (int i9 = 0; i9 < this.zzb; i9++) {
                int i10 = this.zzc[i9];
                int i11 = i10 >>> 3;
                int i12 = i10 & 7;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                if (i12 == 5) {
                                    ((Integer) this.zzd[i9]).getClass();
                                    i6 = zzjl.zzA(i11 << 3) + 4;
                                } else {
                                    throw new IllegalStateException(zzko.zza());
                                }
                            } else {
                                int zzz = zzjl.zzz(i11);
                                zzA = zzz + zzz;
                                zzB = ((zzmo) this.zzd[i9]).zza();
                            }
                        } else {
                            zzjd zzjdVar = (zzjd) this.zzd[i9];
                            int zzA2 = zzjl.zzA(i11 << 3);
                            int zzd = zzjdVar.zzd();
                            i8 += zzA2 + zzjl.zzA(zzd) + zzd;
                        }
                    } else {
                        ((Long) this.zzd[i9]).getClass();
                        i6 = zzjl.zzA(i11 << 3) + 8;
                    }
                    i8 += i6;
                } else {
                    long longValue = ((Long) this.zzd[i9]).longValue();
                    zzA = zzjl.zzA(i11 << 3);
                    zzB = zzjl.zzB(longValue);
                }
                i6 = zzA + zzB;
                i8 += i6;
            }
            this.zze = i8;
            return i8;
        }
        return i7;
    }

    public final int zzb() {
        int i6 = this.zze;
        if (i6 == -1) {
            int i7 = 0;
            for (int i8 = 0; i8 < this.zzb; i8++) {
                int i9 = this.zzc[i8];
                zzjd zzjdVar = (zzjd) this.zzd[i8];
                int zzA = zzjl.zzA(8);
                int zzd = zzjdVar.zzd();
                i7 += zzA + zzA + zzjl.zzA(16) + zzjl.zzA(i9 >>> 3) + zzjl.zzA(24) + zzjl.zzA(zzd) + zzd;
            }
            this.zze = i7;
            return i7;
        }
        return i6;
    }

    public final void zzf() {
        this.zzf = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzg(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < this.zzb; i7++) {
            zzln.zzb(sb, i6, String.valueOf(this.zzc[i7] >>> 3), this.zzd[i7]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzh(int i6, Object obj) {
        int i7;
        if (this.zzf) {
            int i8 = this.zzb;
            int[] iArr = this.zzc;
            if (i8 == iArr.length) {
                if (i8 < 4) {
                    i7 = 8;
                } else {
                    i7 = i8 >> 1;
                }
                int i9 = i8 + i7;
                this.zzc = Arrays.copyOf(iArr, i9);
                this.zzd = Arrays.copyOf(this.zzd, i9);
            }
            int[] iArr2 = this.zzc;
            int i10 = this.zzb;
            iArr2[i10] = i6;
            this.zzd[i10] = obj;
            this.zzb = i10 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzi(zznf zznfVar) {
        if (this.zzb != 0) {
            for (int i6 = 0; i6 < this.zzb; i6++) {
                int i7 = this.zzc[i6];
                Object obj = this.zzd[i6];
                int i8 = i7 >>> 3;
                int i9 = i7 & 7;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                if (i9 == 5) {
                                    zznfVar.zzk(i8, ((Integer) obj).intValue());
                                } else {
                                    throw new RuntimeException(zzko.zza());
                                }
                            } else {
                                zznfVar.zzE(i8);
                                ((zzmo) obj).zzi(zznfVar);
                                zznfVar.zzh(i8);
                            }
                        } else {
                            zznfVar.zzd(i8, (zzjd) obj);
                        }
                    } else {
                        zznfVar.zzm(i8, ((Long) obj).longValue());
                    }
                } else {
                    zznfVar.zzt(i8, ((Long) obj).longValue());
                }
            }
        }
    }

    private zzmo() {
        this(0, new int[8], new Object[8], true);
    }
}
