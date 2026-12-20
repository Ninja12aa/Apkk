package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyd extends p291s5.a {
    public static final Parcelable.Creator<zzyd> CREATOR = new zzye();
    private final int zza;
    private final boolean zzb;

    public zzyd(int i10, boolean z10) {
        this.zza = i10;
        this.zzb = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        boolean z10 = this.zzb;
        c.o(parcel, 2, 4);
        parcel.writeInt(z10 ? 1 : 0);
        c.q(iP, parcel);
    }
}
