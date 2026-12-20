package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        C2300o c2300o = null;
        C2300o c2300o2 = null;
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
                    c2300o = (C2300o) p291s5.b.f(parcel, i10, C2300o.CREATOR);
                    break;
                case 7:
                    c2300o2 = (C2300o) p291s5.b.f(parcel, i10, C2300o.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C2305p(strG, strG2, strG3, strG4, strG5, c2300o, c2300o2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C2305p[i10];
    }
}
