package F2;

import X2.AbstractC0359z;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* loaded from: classes.dex */
public final class v extends G2.a {
    public static final Parcelable.Creator<v> CREATOR = new e3.H(10);

    /* renamed from: S, reason: collision with root package name */
    public final int f1616S;

    /* renamed from: T, reason: collision with root package name */
    public final Account f1617T;

    /* renamed from: U, reason: collision with root package name */
    public final int f1618U;

    /* renamed from: V, reason: collision with root package name */
    public final GoogleSignInAccount f1619V;

    public v(int i5, Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this.f1616S = i5;
        this.f1617T = account;
        this.f1618U = i6;
        this.f1619V = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1616S);
        AbstractC0359z.g(parcel, 2, this.f1617T, i5);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f1618U);
        AbstractC0359z.g(parcel, 4, this.f1619V, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
