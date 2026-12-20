package p227o5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        long jT = -1;
        boolean zM = false;
        int iS = 0;
        int iS2 = 0;
        String strG = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                zM = b.m(parcel, i10);
            } else if (c10 == 2) {
                strG = b.g(parcel, i10);
            } else if (c10 == 3) {
                iS = b.s(parcel, i10);
            } else if (c10 == 4) {
                iS2 = b.s(parcel, i10);
            } else if (c10 != 5) {
                b.w(parcel, i10);
            } else {
                jT = b.t(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new C(zM, strG, iS, iS2, jT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C[i10];
    }
}
