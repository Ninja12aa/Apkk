package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "BarcodeParcelCreator")
/* loaded from: classes.dex */
public final class zzmf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzmf> CREATOR = new zzmg();

    @SafeParcelable.Field(getter = "getFormat", id = 1)
    private final int zza;

    @SafeParcelable.Field(getter = "getDisplayValue", id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getRawValue", id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getRawBytes", id = 4)
    private final byte[] zzd;

    @SafeParcelable.Field(getter = "getCornerPoints", id = 5)
    private final Point[] zze;

    @SafeParcelable.Field(getter = "getValueType", id = 6)
    private final int zzf;

    @SafeParcelable.Field(getter = "getEmailParcel", id = 7)
    private final zzly zzg;

    @SafeParcelable.Field(getter = "getPhoneParcel", id = 8)
    private final zzmb zzh;

    @SafeParcelable.Field(getter = "getSmsParcel", id = 9)
    private final zzmc zzi;

    @SafeParcelable.Field(getter = "getWiFiParcel", id = 10)
    private final zzme zzj;

    @SafeParcelable.Field(getter = "getUrlBookmarkParcel", id = 11)
    private final zzmd zzk;

    @SafeParcelable.Field(getter = "getGeoPointParcel", id = 12)
    private final zzlz zzl;

    @SafeParcelable.Field(getter = "getCalendarEventParcel", id = 13)
    private final zzlv zzm;

    @SafeParcelable.Field(getter = "getContactInfoParcel", id = 14)
    private final zzlw zzn;

    @SafeParcelable.Field(getter = "getDriverLicenseParcel", id = 15)
    private final zzlx zzo;

    @SafeParcelable.Constructor
    public zzmf(@SafeParcelable.Param(id = 1) int i10, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) byte[] bArr, @SafeParcelable.Param(id = 5) Point[] pointArr, @SafeParcelable.Param(id = 6) int i11, @SafeParcelable.Param(id = 7) zzly zzlyVar, @SafeParcelable.Param(id = 8) zzmb zzmbVar, @SafeParcelable.Param(id = 9) zzmc zzmcVar, @SafeParcelable.Param(id = 10) zzme zzmeVar, @SafeParcelable.Param(id = 11) zzmd zzmdVar, @SafeParcelable.Param(id = 12) zzlz zzlzVar, @SafeParcelable.Param(id = 13) zzlv zzlvVar, @SafeParcelable.Param(id = 14) zzlw zzlwVar, @SafeParcelable.Param(id = 15) zzlx zzlxVar) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = pointArr;
        this.zzf = i11;
        this.zzg = zzlyVar;
        this.zzh = zzmbVar;
        this.zzi = zzmcVar;
        this.zzj = zzmeVar;
        this.zzk = zzmdVar;
        this.zzl = zzlzVar;
        this.zzm = zzlvVar;
        this.zzn = zzlwVar;
        this.zzo = zzlxVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zza);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.writeByteArray(parcel, 4, this.zzd, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, this.zze, i10, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzf);
        SafeParcelWriter.writeParcelable(parcel, 7, this.zzg, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 8, this.zzh, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 9, this.zzi, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 10, this.zzj, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 11, this.zzk, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 12, this.zzl, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 13, this.zzm, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 14, this.zzn, i10, false);
        SafeParcelWriter.writeParcelable(parcel, 15, this.zzo, i10, false);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    public final int zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final byte[] zzd() {
        return this.zzd;
    }

    public final Point[] zze() {
        return this.zze;
    }

    public final int zzf() {
        return this.zzf;
    }

    public final zzly zzg() {
        return this.zzg;
    }

    public final zzmb zzh() {
        return this.zzh;
    }

    public final zzmc zzi() {
        return this.zzi;
    }

    public final zzme zzj() {
        return this.zzj;
    }

    public final zzmd zzk() {
        return this.zzk;
    }

    public final zzlz zzl() {
        return this.zzl;
    }

    public final zzlv zzm() {
        return this.zzm;
    }

    public final zzlw zzn() {
        return this.zzn;
    }

    public final zzlx zzo() {
        return this.zzo;
    }
}
