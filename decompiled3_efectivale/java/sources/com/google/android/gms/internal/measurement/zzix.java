package com.google.android.gms.internal.measurement;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class zzix extends zzja {
    private final int zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzix(byte[] bArr, int i6, int i7) {
        super(bArr);
        zzjd.zzj(0, i7, bArr.length);
        this.zzc = i7;
    }

    @Override // com.google.android.gms.internal.measurement.zzja, com.google.android.gms.internal.measurement.zzjd
    public final byte zza(int i6) {
        int i7 = this.zzc;
        if (((i7 - (i6 + 1)) | i6) < 0) {
            if (i6 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i6);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i6 + ", " + i7);
        }
        return this.zza[i6];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.zzja, com.google.android.gms.internal.measurement.zzjd
    public final byte zzb(int i6) {
        return this.zza[i6];
    }

    @Override // com.google.android.gms.internal.measurement.zzja
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzja, com.google.android.gms.internal.measurement.zzjd
    public final int zzd() {
        return this.zzc;
    }
}
