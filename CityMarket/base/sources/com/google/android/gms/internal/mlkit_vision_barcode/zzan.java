package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzan extends p291s5.a {
    public static final Parcelable.Creator<zzan> CREATOR = new zzao();
    public int zza;
    public int zzb;
    public int zzc;
    public long zzd;
    public int zze;

    public zzan() {
    }

    public zzan(int i10, int i11, int i12, long j10, int i13) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = j10;
        this.zze = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        int i11 = this.zza;
        c.o(parcel, 2, 4);
        parcel.writeInt(i11);
        int i12 = this.zzb;
        c.o(parcel, 3, 4);
        parcel.writeInt(i12);
        int i13 = this.zzc;
        c.o(parcel, 4, 4);
        parcel.writeInt(i13);
        long j10 = this.zzd;
        c.o(parcel, 5, 8);
        parcel.writeLong(j10);
        int i14 = this.zze;
        c.o(parcel, 6, 4);
        parcel.writeInt(i14);
        c.q(iP, parcel);
    }
}
