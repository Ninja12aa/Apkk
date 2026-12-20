package p275r5;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends a {
    public static final Parcelable.Creator<L> CREATOR = new M();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f35491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f35493d;

    public L(int i10, Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this.f35490a = i10;
        this.f35491b = account;
        this.f35492c = i11;
        this.f35493d = googleSignInAccount;
    }

    public L(Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i10, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35490a);
        c.i(parcel, 2, this.f35491b, i10);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f35492c);
        c.i(parcel, 4, this.f35493d, i10);
        c.q(iP, parcel);
    }
}
