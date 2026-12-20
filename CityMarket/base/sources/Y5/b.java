package Y5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = 0;
        String strG = null;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 3) {
                p291s5.b.w(parcel, i10);
            } else {
                zM = p291s5.b.m(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new a(strG, iS, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new a[i10];
    }
}
