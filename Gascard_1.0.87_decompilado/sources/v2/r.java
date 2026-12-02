package v2;

import O2.AbstractC0332r8;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC1868a {
    public static final Parcelable.Creator<r> CREATOR = new C1483f(18);

    /* renamed from: H, reason: collision with root package name */
    public final int f13813H;

    /* renamed from: L, reason: collision with root package name */
    public final Account f13814L;

    /* renamed from: M, reason: collision with root package name */
    public final int f13815M;

    /* renamed from: Q, reason: collision with root package name */
    public final GoogleSignInAccount f13816Q;

    public r(int i6, Account account, int i7, GoogleSignInAccount googleSignInAccount) {
        this.f13813H = i6;
        this.f13814L = account;
        this.f13815M = i7;
        this.f13816Q = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13813H);
        AbstractC0332r8.f(parcel, 2, this.f13814L, i6);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f13815M);
        AbstractC0332r8.f(parcel, 4, this.f13816Q, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
