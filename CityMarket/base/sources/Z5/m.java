package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList arrayList = new ArrayList();
        String strG = null;
        String strG2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                strG2 = p291s5.b.g(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                arrayList = p291s5.b.k(parcel, i10, a.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new b(strG, strG2, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
