package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: classes.dex */
final class zzno {
    private final zznz zza;
    private final byte[] zzb;

    /* synthetic */ zzno(int i10, zznh zznhVar) {
        byte[] bArr = new byte[i10];
        this.zzb = bArr;
        this.zza = zznz.zzt(bArr);
    }

    public final zzns zza() {
        this.zza.zzE();
        return new zznq(this.zzb);
    }

    public final zznz zzb() {
        return this.zza;
    }
}
