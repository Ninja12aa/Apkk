package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes.dex */
public final class zzmg implements Parcelable.Creator<zzmf> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmf createFromParcel(Parcel parcel) {
        int validateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        Point[] pointArr = null;
        zzly zzlyVar = null;
        zzmb zzmbVar = null;
        zzmc zzmcVar = null;
        zzme zzmeVar = null;
        zzmd zzmdVar = null;
        zzlz zzlzVar = null;
        zzlv zzlvVar = null;
        zzlw zzlwVar = null;
        zzlx zzlxVar = null;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < validateObjectHeader) {
            int readHeader = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(readHeader)) {
                case 1:
                    i10 = SafeParcelReader.readInt(parcel, readHeader);
                    break;
                case 2:
                    str = SafeParcelReader.createString(parcel, readHeader);
                    break;
                case 3:
                    str2 = SafeParcelReader.createString(parcel, readHeader);
                    break;
                case 4:
                    bArr = SafeParcelReader.createByteArray(parcel, readHeader);
                    break;
                case 5:
                    pointArr = (Point[]) SafeParcelReader.createTypedArray(parcel, readHeader, Point.CREATOR);
                    break;
                case 6:
                    i11 = SafeParcelReader.readInt(parcel, readHeader);
                    break;
                case 7:
                    zzlyVar = (zzly) SafeParcelReader.createParcelable(parcel, readHeader, zzly.CREATOR);
                    break;
                case 8:
                    zzmbVar = (zzmb) SafeParcelReader.createParcelable(parcel, readHeader, zzmb.CREATOR);
                    break;
                case 9:
                    zzmcVar = (zzmc) SafeParcelReader.createParcelable(parcel, readHeader, zzmc.CREATOR);
                    break;
                case 10:
                    zzmeVar = (zzme) SafeParcelReader.createParcelable(parcel, readHeader, zzme.CREATOR);
                    break;
                case 11:
                    zzmdVar = (zzmd) SafeParcelReader.createParcelable(parcel, readHeader, zzmd.CREATOR);
                    break;
                case 12:
                    zzlzVar = (zzlz) SafeParcelReader.createParcelable(parcel, readHeader, zzlz.CREATOR);
                    break;
                case 13:
                    zzlvVar = (zzlv) SafeParcelReader.createParcelable(parcel, readHeader, zzlv.CREATOR);
                    break;
                case 14:
                    zzlwVar = (zzlw) SafeParcelReader.createParcelable(parcel, readHeader, zzlw.CREATOR);
                    break;
                case 15:
                    zzlxVar = (zzlx) SafeParcelReader.createParcelable(parcel, readHeader, zzlx.CREATOR);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, readHeader);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, validateObjectHeader);
        return new zzmf(i10, str, str2, bArr, pointArr, i11, zzlyVar, zzmbVar, zzmcVar, zzmeVar, zzmdVar, zzlzVar, zzlvVar, zzlwVar, zzlxVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ zzmf[] newArray(int i10) {
        return new zzmf[i10];
    }
}
