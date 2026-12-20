package Z5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = -1;
        long jT = 0;
        String strG = null;
        String strG2 = null;
        double dO = 0.0d;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 3:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    dO = p291s5.b.o(parcel, i10);
                    break;
                case 5:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 7:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new d(iS2, strG, dO, strG2, jT, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
