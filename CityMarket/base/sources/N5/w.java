package N5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = -1;
        long jT2 = -1;
        int iS = 1;
        int iS2 = 1;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 2) {
                iS2 = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                jT = p291s5.b.t(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                jT2 = p291s5.b.t(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new v(iS, iS2, jT, jT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new v[i10];
    }
}
