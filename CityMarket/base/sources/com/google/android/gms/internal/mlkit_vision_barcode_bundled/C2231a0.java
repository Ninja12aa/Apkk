package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2231a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 2:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG4 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    strG5 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    strG6 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    strG7 = p291s5.b.g(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2329u(strG, strG2, strG3, strG4, strG5, strG6, strG7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2329u[i10];
    }
}
