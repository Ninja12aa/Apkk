package com.google.android.gms.internal.mlkit_vision_barcode;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        String strG2 = null;
        byte[] bArrB = null;
        Point[] pointArr = null;
        zzxu zzxuVar = null;
        zzxx zzxxVar = null;
        zzxy zzxyVar = null;
        zzya zzyaVar = null;
        zzxz zzxzVar = null;
        zzxv zzxvVar = null;
        zzxr zzxrVar = null;
        zzxs zzxsVar = null;
        zzxt zzxtVar = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = b.s(parcel, i10);
                    break;
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    bArrB = b.b(parcel, i10);
                    break;
                case 5:
                    pointArr = (Point[]) b.j(parcel, i10, Point.CREATOR);
                    break;
                case 6:
                    iS2 = b.s(parcel, i10);
                    break;
                case 7:
                    zzxuVar = (zzxu) b.f(parcel, i10, zzxu.CREATOR);
                    break;
                case '\b':
                    zzxxVar = (zzxx) b.f(parcel, i10, zzxx.CREATOR);
                    break;
                case '\t':
                    zzxyVar = (zzxy) b.f(parcel, i10, zzxy.CREATOR);
                    break;
                case '\n':
                    zzyaVar = (zzya) b.f(parcel, i10, zzya.CREATOR);
                    break;
                case 11:
                    zzxzVar = (zzxz) b.f(parcel, i10, zzxz.CREATOR);
                    break;
                case '\f':
                    zzxvVar = (zzxv) b.f(parcel, i10, zzxv.CREATOR);
                    break;
                case '\r':
                    zzxrVar = (zzxr) b.f(parcel, i10, zzxr.CREATOR);
                    break;
                case 14:
                    zzxsVar = (zzxs) b.f(parcel, i10, zzxs.CREATOR);
                    break;
                case 15:
                    zzxtVar = (zzxt) b.f(parcel, i10, zzxt.CREATOR);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzyb(iS, strG, strG2, bArrB, pointArr, iS2, zzxuVar, zzxxVar, zzxyVar, zzyaVar, zzxzVar, zzxvVar, zzxrVar, zzxsVar, zzxtVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzyb[i10];
    }
}
