package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzqq {
    private static final zzqq zza = new zzqq(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;

    private zzqq() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzqq zza() {
        return zza;
    }

    static zzqq zzb(zzqq zzqqVar, zzqq zzqqVar2) {
        int i10 = zzqqVar.zzb;
        int i11 = zzqqVar2.zzb;
        int[] copyOf = Arrays.copyOf(zzqqVar.zzc, 0);
        System.arraycopy(zzqqVar2.zzc, 0, copyOf, 0, 0);
        Object[] copyOf2 = Arrays.copyOf(zzqqVar.zzd, 0);
        System.arraycopy(zzqqVar2.zzd, 0, copyOf2, 0, 0);
        return new zzqq(0, copyOf, copyOf2, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzqq)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    public final int zzc() {
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        this.zze = 0;
        return 0;
    }

    public final int zzd() {
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        this.zze = 0;
        return 0;
    }

    final void zze(StringBuilder sb2, int i10) {
    }

    private zzqq(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = 0;
        this.zzc = iArr;
        this.zzd = objArr;
    }
}
