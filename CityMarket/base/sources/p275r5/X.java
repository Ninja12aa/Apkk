package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = 0;
        boolean zM = false;
        boolean zM2 = false;
        int iS2 = 0;
        int iS3 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                zM = b.m(parcel, i10);
            } else if (c10 == 3) {
                zM2 = b.m(parcel, i10);
            } else if (c10 == 4) {
                iS2 = b.s(parcel, i10);
            } else if (c10 != 5) {
                b.w(parcel, i10);
            } else {
                iS3 = b.s(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new r(iS, zM, zM2, iS2, iS3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
