package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        zzxq zzxqVar = null;
        zzxq zzxqVar2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = b.g(parcel, i10);
                    break;
                case 2:
                    strG2 = b.g(parcel, i10);
                    break;
                case 3:
                    strG3 = b.g(parcel, i10);
                    break;
                case 4:
                    strG4 = b.g(parcel, i10);
                    break;
                case 5:
                    strG5 = b.g(parcel, i10);
                    break;
                case 6:
                    zzxqVar = (zzxq) b.f(parcel, i10, zzxq.CREATOR);
                    break;
                case 7:
                    zzxqVar2 = (zzxq) b.f(parcel, i10, zzxq.CREATOR);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzxr(strG, strG2, strG3, strG4, strG5, zzxqVar, zzxqVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxr[i10];
    }
}
