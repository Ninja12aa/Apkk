package X5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class I implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        boolean zM2 = true;
        ArrayList<Integer> arrayListE = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                arrayListE = p291s5.b.e(parcel, i10);
            } else if (c10 == 2) {
                zM2 = p291s5.b.m(parcel, i10);
            } else if (c10 == 3) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                iS = p291s5.b.s(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1264d(arrayListE, zM2, zM, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1264d[i10];
    }
}
