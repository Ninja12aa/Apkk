package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        int iS = -1;
        int iS2 = 0;
        int iS3 = 0;
        int iS4 = 0;
        int iS5 = 0;
        String strG = null;
        String strG2 = null;
        long jT = 0;
        long jT2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    iS2 = b.s(parcel, i10);
                    break;
                case 2:
                    iS3 = b.s(parcel, i10);
                    break;
                case 3:
                    iS4 = b.s(parcel, i10);
                    break;
                case 4:
                    jT = b.t(parcel, i10);
                    break;
                case 5:
                    jT2 = b.t(parcel, i10);
                    break;
                case 6:
                    strG = b.g(parcel, i10);
                    break;
                case 7:
                    strG2 = b.g(parcel, i10);
                    break;
                case '\b':
                    iS5 = b.s(parcel, i10);
                    break;
                case '\t':
                    iS = b.s(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new C3245n(iS2, iS3, iS4, jT, jT2, strG, strG2, iS5, iS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3245n[i10];
    }
}
