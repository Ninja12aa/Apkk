package q2;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import p2.C1541c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1562f extends H2.c implements l {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f12429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC1565i f12430g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1562f(int i6, AbstractC1565i abstractC1565i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 0);
        this.f12429f = i6;
        this.f12430g = abstractC1565i;
    }

    @Override // q2.l
    public void b(Status status) {
        switch (this.f12429f) {
            case 1:
                ((C1564h) this.f12430g).f(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // q2.l
    public void j(Status status) {
        switch (this.f12429f) {
            case 2:
                ((C1564h) this.f12430g).f(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // q2.l
    public void l(GoogleSignInAccount googleSignInAccount, Status status) {
        switch (this.f12429f) {
            case 0:
                C1563g c1563g = (C1563g) this.f12430g;
                if (googleSignInAccount != null) {
                    C1567k J6 = C1567k.J(c1563g.f12431k);
                    GoogleSignInOptions googleSignInOptions = c1563g.f12432l;
                    synchronized (J6) {
                        ((C1558b) J6.f12438L).c(googleSignInAccount, googleSignInOptions);
                        J6.f12439M = googleSignInAccount;
                        J6.f12440Q = googleSignInOptions;
                    }
                }
                c1563g.f(new C1541c(googleSignInAccount, status));
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // H2.c
    public final boolean o(int i6, Parcel parcel, Parcel parcel2) {
        switch (i6) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) H2.d.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) H2.d.a(parcel, Status.CREATOR);
                H2.d.b(parcel);
                l(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) H2.d.a(parcel, Status.CREATOR);
                H2.d.b(parcel);
                b(status2);
                break;
            case 103:
                Status status3 = (Status) H2.d.a(parcel, Status.CREATOR);
                H2.d.b(parcel);
                j(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
