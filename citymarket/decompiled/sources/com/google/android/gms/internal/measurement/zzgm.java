package com.google.android.gms.internal.measurement;

/* loaded from: classes.dex */
final class zzgm extends zzgp {
    private final int zzc;

    zzgm(byte[] bArr, int i10, int i11) {
        super(bArr);
        zzgr.zzn(0, i11, bArr.length);
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.measurement.zzgp, com.google.android.gms.internal.measurement.zzgr
    public final byte zza(int i10) {
        int i11 = this.zzc;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return ((zzgp) this).zza[i10];
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append("Index < 0: ");
            sb2.append(i10);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Index > length: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zzgp, com.google.android.gms.internal.measurement.zzgr
    final byte zzb(int i10) {
        return ((zzgp) this).zza[i10];
    }

    @Override // com.google.android.gms.internal.measurement.zzgp, com.google.android.gms.internal.measurement.zzgr
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzgp
    protected final int zzd() {
        return 0;
    }
}
