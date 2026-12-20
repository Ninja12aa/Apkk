package Q5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        byte[] bArrB = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                iS2 = p291s5.b.s(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                bArrB = p291s5.b.b(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new E(iS, iS2, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new E[i10];
    }
}
