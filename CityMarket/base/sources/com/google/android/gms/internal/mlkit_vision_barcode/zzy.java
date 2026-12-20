package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzy implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        zzp zzpVar = null;
        String strG = null;
        String strG2 = null;
        zzq[] zzqVarArr = null;
        zzn[] zznVarArr = null;
        String[] strArrH = null;
        zzi[] zziVarArr = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    zzpVar = (zzp) b.f(parcel, i10, zzp.CREATOR);
                    break;
                case 3:
                    strG = b.g(parcel, i10);
                    break;
                case 4:
                    strG2 = b.g(parcel, i10);
                    break;
                case 5:
                    zzqVarArr = (zzq[]) b.j(parcel, i10, zzq.CREATOR);
                    break;
                case 6:
                    zznVarArr = (zzn[]) b.j(parcel, i10, zzn.CREATOR);
                    break;
                case 7:
                    strArrH = b.h(parcel, i10);
                    break;
                case '\b':
                    zziVarArr = (zzi[]) b.j(parcel, i10, zzi.CREATOR);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzl(zzpVar, strG, strG2, zzqVarArr, zznVarArr, strArrH, zziVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzl[i10];
    }
}
