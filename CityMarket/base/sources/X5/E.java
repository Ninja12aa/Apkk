package X5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        String strG9 = null;
        String strG10 = null;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    strG5 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    strG6 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    strG7 = p291s5.b.g(parcel, i10);
                    break;
                case '\t':
                    strG8 = p291s5.b.g(parcel, i10);
                    break;
                case '\n':
                    strG9 = p291s5.b.g(parcel, i10);
                    break;
                case 11:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\f':
                    strG10 = p291s5.b.g(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new q(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, zM, strG10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new q[i10];
    }
}
