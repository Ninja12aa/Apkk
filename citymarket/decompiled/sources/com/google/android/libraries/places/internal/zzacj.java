package com.google.android.libraries.places.internal;

/* loaded from: classes2.dex */
final class zzacj extends zzacm {
    private final int zzc;

    zzacj(byte[] bArr, int i10, int i11) {
        super(bArr);
        zzacp.zzj(0, i11, bArr.length);
        this.zzc = i11;
    }

    @Override // com.google.android.libraries.places.internal.zzacm, com.google.android.libraries.places.internal.zzacp
    public final byte zza(int i10) {
        int i11 = this.zzc;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.zza[i10];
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

    @Override // com.google.android.libraries.places.internal.zzacm, com.google.android.libraries.places.internal.zzacp
    final byte zzb(int i10) {
        return this.zza[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzacm
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzacm, com.google.android.libraries.places.internal.zzacp
    public final int zzd() {
        return this.zzc;
    }
}
