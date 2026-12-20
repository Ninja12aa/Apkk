package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
abstract class zzrb {
    zzrb() {
    }

    final boolean zza(byte[] bArr, int i10, int i11) {
        return zzb(0, bArr, 0, i11) == 0;
    }

    abstract int zzb(int i10, byte[] bArr, int i11, int i12);

    abstract int zzc(CharSequence charSequence, byte[] bArr, int i10, int i11);
}
