package p181l5;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        Uri uri = null;
        String strG5 = null;
        String strG6 = null;
        ArrayList arrayListK = null;
        String strG7 = null;
        String strG8 = null;
        long jT = 0;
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
                    uri = (Uri) b.f(parcel, i10, Uri.CREATOR);
                    break;
                case 7:
                    strG5 = b.g(parcel, i10);
                    break;
                case '\b':
                    jT = b.t(parcel, i10);
                    break;
                case '\t':
                    strG6 = b.g(parcel, i10);
                    break;
                case '\n':
                    arrayListK = b.k(parcel, i10, Scope.CREATOR);
                    break;
                case 11:
                    strG7 = b.g(parcel, i10);
                    break;
                case '\f':
                    strG8 = b.g(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new GoogleSignInAccount(strG, strG2, strG3, strG4, uri, strG5, jT, strG6, arrayListK, strG7, strG8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
