package X5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        int iS = 0;
        String strG2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 != 3) {
                p291s5.b.w(parcel, i10);
            } else {
                strG2 = p291s5.b.g(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1275o(iS, strG, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1275o[i10];
    }
}
