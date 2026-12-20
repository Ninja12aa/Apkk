package p275r5;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        Account account = null;
        int iS = 0;
        int iS2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 2) {
                account = (Account) b.f(parcel, i10, Account.CREATOR);
            } else if (c10 == 3) {
                iS2 = b.s(parcel, i10);
            } else if (c10 != 4) {
                b.w(parcel, i10);
            } else {
                googleSignInAccount = (GoogleSignInAccount) b.f(parcel, i10, GoogleSignInAccount.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new L(iS, account, iS2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new L[i10];
    }
}
