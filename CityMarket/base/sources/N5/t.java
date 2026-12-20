package N5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        boolean zM5 = false;
        boolean zM6 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 2:
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case 3:
                    zM3 = p291s5.b.m(parcel, i10);
                    break;
                case 4:
                    zM4 = p291s5.b.m(parcel, i10);
                    break;
                case 5:
                    zM5 = p291s5.b.m(parcel, i10);
                    break;
                case 6:
                    zM6 = p291s5.b.m(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new m(zM, zM2, zM3, zM4, zM5, zM6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new m[i10];
    }
}
