package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzj extends p291s5.a {
    public static final Parcelable.Creator<zzj> CREATOR = new zzw();
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public boolean zzg;
    public String zzh;

    public zzj() {
    }

    public zzj(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = i14;
        this.zzf = i15;
        this.zzg = z10;
        this.zzh = str;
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
        int i14 = this.zzd;
        c.o(parcel, 5, 4);
        parcel.writeInt(i14);
        int i15 = this.zze;
        c.o(parcel, 6, 4);
        parcel.writeInt(i15);
        int i16 = this.zzf;
        c.o(parcel, 7, 4);
        parcel.writeInt(i16);
        boolean z10 = this.zzg;
        c.o(parcel, 8, 4);
        parcel.writeInt(z10 ? 1 : 0);
        c.j(parcel, 9, this.zzh);
        c.q(iP, parcel);
    }
}
