package N5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationAvailability;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        v[] vVarArr = null;
        long jT = 0;
        int iS = 1;
        int iS2 = 1;
        int iS3 = 1000;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 2:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 3:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 4:
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                case 5:
                    vVarArr = (v[]) p291s5.b.j(parcel, i10, v.CREATOR);
                    break;
                case 6:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new LocationAvailability(iS3, iS, iS2, jT, vVarArr, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
