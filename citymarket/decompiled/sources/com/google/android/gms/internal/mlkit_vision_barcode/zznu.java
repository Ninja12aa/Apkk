package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
final class zznu extends zznv {
    private final byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zznu(byte[] bArr, int i10, int i11, boolean z10, zznt zzntVar) {
        super(null);
        this.zzd = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.zza = bArr;
        this.zzb = 0;
    }

    public final int zza(int i10) {
        int i11 = this.zzd;
        this.zzd = 0;
        int i12 = this.zzb + this.zzc;
        this.zzb = i12;
        if (i12 > 0) {
            this.zzc = i12;
            this.zzb = 0;
        } else {
            this.zzc = 0;
        }
        return i11;
    }
}
