package com.google.android.gms.internal.fido;

import h.e;

/* loaded from: classes.dex */
final class zzct extends zzcw {
    private final int zzc;
    private final int zzd;

    public zzct(byte[] bArr, int i9, int i10) {
        super(bArr);
        zzcz.zzj(i9, i9 + i10, bArr.length);
        this.zzc = i9;
        this.zzd = i10;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zza(int i9) {
        int i10 = this.zzd;
        if (((i10 - (i9 + 1)) | i9) >= 0) {
            return this.zza[this.zzc + i9];
        }
        if (i9 < 0) {
            throw new ArrayIndexOutOfBoundsException(e.i(i9, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(U4.e.f("Index > length: ", i9, i10, ", "));
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final byte zzb(int i9) {
        return this.zza[this.zzc + i9];
    }

    @Override // com.google.android.gms.internal.fido.zzcw
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.fido.zzcw, com.google.android.gms.internal.fido.zzcz
    public final void zze(byte[] bArr, int i9, int i10, int i11) {
        System.arraycopy(this.zza, this.zzc, bArr, 0, i11);
    }
}
