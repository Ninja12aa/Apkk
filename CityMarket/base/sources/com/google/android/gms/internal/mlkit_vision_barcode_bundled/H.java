package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        U u10 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p291s5.b.w(parcel, i10);
            } else {
                u10 = (U) p291s5.b.f(parcel, i10, U.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new G(u10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new G[i10];
    }
}
