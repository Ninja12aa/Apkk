package p227o5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = 0;
        boolean zM = false;
        long jT = -1;
        String strG = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = b.g(parcel, i10);
            } else if (c10 == 2) {
                iS = b.s(parcel, i10);
            } else if (c10 == 3) {
                jT = b.t(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                zM = b.m(parcel, i10);
            }
        }
        b.l(parcel, iX);
        return new C3127d(strG, iS, jT, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3127d[i10];
    }
}
