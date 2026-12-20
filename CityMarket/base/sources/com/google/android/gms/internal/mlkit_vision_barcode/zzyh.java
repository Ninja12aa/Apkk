package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzyh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        zzxw zzxwVar = null;
        String strG = null;
        String strG2 = null;
        zzxx[] zzxxVarArr = null;
        zzxu[] zzxuVarArr = null;
        String[] strArrH = null;
        zzxp[] zzxpVarArr = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zzxwVar = (zzxw) b.f(parcel, i10, zzxw.CREATOR);
                    break;
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    zzxxVarArr = (zzxx[]) b.j(parcel, i10, zzxx.CREATOR);
                    break;
                case 5:
                    zzxuVarArr = (zzxu[]) b.j(parcel, i10, zzxu.CREATOR);
                    break;
                case 6:
                    strArrH = b.h(parcel, i10);
                    break;
                case 7:
                    zzxpVarArr = (zzxp[]) b.j(parcel, i10, zzxp.CREATOR);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new zzxs(zzxwVar, strG, strG2, zzxxVarArr, zzxuVarArr, strArrH, zzxpVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzxs[i10];
    }
}
