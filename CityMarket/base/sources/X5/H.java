package X5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        UserAddress userAddress = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 2) {
                strG2 = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                strG3 = p291s5.b.g(parcel, i10);
            } else if (c10 == 4) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                userAddress = (UserAddress) p291s5.b.f(parcel, i10, UserAddress.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1263c(strG, strG2, strG3, iS, userAddress);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1263c[i10];
    }
}
