package X5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        C1263c c1263c = null;
        UserAddress userAddress = null;
        C1271k c1271k = null;
        String strG2 = null;
        Bundle bundleA = null;
        String strG3 = null;
        Bundle bundleA2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 2:
                    c1263c = (C1263c) p291s5.b.f(parcel, i10, C1263c.CREATOR);
                    break;
                case 3:
                    userAddress = (UserAddress) p291s5.b.f(parcel, i10, UserAddress.CREATOR);
                    break;
                case 4:
                    c1271k = (C1271k) p291s5.b.f(parcel, i10, C1271k.CREATOR);
                    break;
                case 5:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    bundleA = p291s5.b.a(parcel, i10);
                    break;
                case 7:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    bundleA2 = p291s5.b.a(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1269i(strG, c1263c, userAddress, c1271k, strG2, bundleA, strG3, bundleA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1269i[i10];
    }
}
