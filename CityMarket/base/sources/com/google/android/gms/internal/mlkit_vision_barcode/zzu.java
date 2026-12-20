package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzu extends p291s5.a {
    public static final Parcelable.Creator<zzu> CREATOR = new zzv();
    public int zza;
    public String zzb;
    public String zzc;
    public int zzd;
    public Point[] zze;
    public zzn zzf;
    public zzq zzg;
    public zzr zzh;
    public zzt zzi;
    public zzs zzj;
    public zzo zzk;
    public zzk zzl;
    public zzl zzm;
    public zzm zzn;
    public byte[] zzo;
    public boolean zzp;
    public double zzq;

    public zzu() {
    }

    public zzu(int i10, String str, String str2, int i11, Point[] pointArr, zzn zznVar, zzq zzqVar, zzr zzrVar, zzt zztVar, zzs zzsVar, zzo zzoVar, zzk zzkVar, zzl zzlVar, zzm zzmVar, byte[] bArr, boolean z10, double d10) {
        this.zza = i10;
        this.zzb = str;
        this.zzo = bArr;
        this.zzc = str2;
        this.zzd = i11;
        this.zze = pointArr;
        this.zzp = z10;
        this.zzq = d10;
        this.zzf = zznVar;
        this.zzg = zzqVar;
        this.zzh = zzrVar;
        this.zzi = zztVar;
        this.zzj = zzsVar;
        this.zzk = zzoVar;
        this.zzl = zzkVar;
        this.zzm = zzlVar;
        this.zzn = zzmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        int i11 = this.zza;
        c.o(parcel, 2, 4);
        parcel.writeInt(i11);
        c.j(parcel, 3, this.zzb);
        c.j(parcel, 4, this.zzc);
        int i12 = this.zzd;
        c.o(parcel, 5, 4);
        parcel.writeInt(i12);
        c.m(parcel, 6, this.zze, i10);
        c.i(parcel, 7, this.zzf, i10);
        c.i(parcel, 8, this.zzg, i10);
        c.i(parcel, 9, this.zzh, i10);
        c.i(parcel, 10, this.zzi, i10);
        c.i(parcel, 11, this.zzj, i10);
        c.i(parcel, 12, this.zzk, i10);
        c.i(parcel, 13, this.zzl, i10);
        c.i(parcel, 14, this.zzm, i10);
        c.i(parcel, 15, this.zzn, i10);
        c.b(parcel, 16, this.zzo);
        boolean z10 = this.zzp;
        c.o(parcel, 17, 4);
        parcel.writeInt(z10 ? 1 : 0);
        double d10 = this.zzq;
        c.o(parcel, 18, 8);
        parcel.writeDouble(d10);
        c.q(iP, parcel);
    }
}
