package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyu extends p291s5.a {
    public static final Parcelable.Creator<zzyu> CREATOR = new zzyv();
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final long zze;

    public zzyu(int i10, int i11, int i12, int i13, long j10) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int i11 = this.zza;
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(i11);
        int i12 = this.zzb;
        c.o(parcel, 2, 4);
        parcel.writeInt(i12);
        int i13 = this.zzc;
        c.o(parcel, 3, 4);
        parcel.writeInt(i13);
        int i14 = this.zzd;
        c.o(parcel, 4, 4);
        parcel.writeInt(i14);
        long j10 = this.zze;
        c.o(parcel, 5, 8);
        parcel.writeLong(j10);
        c.q(iP, parcel);
    }
}
