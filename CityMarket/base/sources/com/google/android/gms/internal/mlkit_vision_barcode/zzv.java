package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        double dO = 0.0d;
        int iS = 0;
        int iS2 = 0;
        boolean zM = false;
        String strG = null;
        String strG2 = null;
        Point[] pointArr = null;
        zzn zznVar = null;
        zzq zzqVar = null;
        zzr zzrVar = null;
        zzt zztVar = null;
        zzs zzsVar = null;
        zzo zzoVar = null;
        zzk zzkVar = null;
        zzl zzlVar = null;
        zzm zzmVar = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iS = b.s(parcel, i10);
                    break;
                case 3:
                    strG = b.g(parcel, i10);
                    break;
                case 4:
                    strG2 = b.g(parcel, i10);
                    break;
                case 5:
                    iS2 = b.s(parcel, i10);
                    break;
                case 6:
                    pointArr = (Point[]) b.j(parcel, i10, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) b.f(parcel, i10, zzn.CREATOR);
                    break;
                case '\b':
                    zzqVar = (zzq) b.f(parcel, i10, zzq.CREATOR);
                    break;
                case '\t':
                    zzrVar = (zzr) b.f(parcel, i10, zzr.CREATOR);
                    break;
                case '\n':
                    zztVar = (zzt) b.f(parcel, i10, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (zzs) b.f(parcel, i10, zzs.CREATOR);
                    break;
                case '\f':
                    zzoVar = (zzo) b.f(parcel, i10, zzo.CREATOR);
                    break;
                case '\r':
                    zzkVar = (zzk) b.f(parcel, i10, zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (zzl) b.f(parcel, i10, zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (zzm) b.f(parcel, i10, zzm.CREATOR);
                    break;
                case 16:
                    bArrB = b.b(parcel, i10);
                    break;
                case 17:
                    zM = b.m(parcel, i10);
                    break;
                case 18:
                    dO = b.o(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzu(iS, strG, strG2, iS2, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArrB, zM, dO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzu[i10];
    }
}
