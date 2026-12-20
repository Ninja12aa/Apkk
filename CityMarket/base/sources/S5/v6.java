package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v6 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        Long lU = null;
        Float fQ = null;
        String strG2 = null;
        String strG3 = null;
        Double dValueOf = null;
        long jT = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 4:
                    lU = p291s5.b.u(parcel, i10);
                    break;
                case 5:
                    fQ = p291s5.b.q(parcel, i10);
                    break;
                case 6:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    int iV = p291s5.b.v(parcel, i10);
                    if (iV != 0) {
                        p291s5.b.z(parcel, iV, 8);
                        dValueOf = Double.valueOf(parcel.readDouble());
                    } else {
                        dValueOf = null;
                    }
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new u6(iS, strG, jT, lU, fQ, strG2, strG3, dValueOf);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new u6[i10];
    }
}
