package C5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-identity@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator<UserAddress> {
    @Override // android.os.Parcelable.Creator
    public final UserAddress createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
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
        String strG11 = null;
        String strG12 = null;
        String strG13 = null;
        String strG14 = null;
        boolean zM = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = b.g(parcel, i10);
                    break;
                case 6:
                    strG5 = b.g(parcel, i10);
                    break;
                case 7:
                    strG6 = b.g(parcel, i10);
                    break;
                case '\b':
                    strG7 = b.g(parcel, i10);
                    break;
                case '\t':
                    strG8 = b.g(parcel, i10);
                    break;
                case '\n':
                    strG9 = b.g(parcel, i10);
                    break;
                case 11:
                    strG10 = b.g(parcel, i10);
                    break;
                case '\f':
                    strG11 = b.g(parcel, i10);
                    break;
                case '\r':
                    strG12 = b.g(parcel, i10);
                    break;
                case 14:
                    zM = b.m(parcel, i10);
                    break;
                case 15:
                    strG13 = b.g(parcel, i10);
                    break;
                case 16:
                    strG14 = b.g(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new UserAddress(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, strG11, strG12, zM, strG13, strG14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ UserAddress[] newArray(int i10) {
        return new UserAddress[i10];
    }
}
