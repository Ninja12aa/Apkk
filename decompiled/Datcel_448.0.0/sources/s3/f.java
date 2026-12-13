package s3;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbb;
import com.google.android.gms.internal.p000authapi.zbc;

/* loaded from: classes.dex */
public final class f extends zbb implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16012a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f16013b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, int i9) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
        this.f16012a = i9;
        this.f16013b = iVar;
    }

    @Override // s3.l
    public void b(Status status) {
        switch (this.f16012a) {
            case 1:
                ((h) this.f16013b).setResult(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // s3.l
    public void i(Status status) {
        switch (this.f16012a) {
            case 2:
                ((h) this.f16013b).setResult(status);
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // s3.l
    public void j(GoogleSignInAccount googleSignInAccount, Status status) {
        switch (this.f16012a) {
            case 0:
                g gVar = (g) this.f16013b;
                if (googleSignInAccount != null) {
                    k Y3 = k.Y(gVar.f16014a);
                    GoogleSignInOptions googleSignInOptions = gVar.f16015b;
                    synchronized (Y3) {
                        ((b) Y3.f16021b).c(googleSignInAccount, googleSignInOptions);
                        Y3.f16022c = googleSignInAccount;
                        Y3.f16023d = googleSignInOptions;
                    }
                }
                gVar.setResult(new r3.c(googleSignInAccount, status));
                return;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i9, Parcel parcel, Parcel parcel2, int i10) {
        switch (i9) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) zbc.zba(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                j(googleSignInAccount, status);
                break;
            case 102:
                Status status2 = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                b(status2);
                break;
            case 103:
                Status status3 = (Status) zbc.zba(parcel, Status.CREATOR);
                zbc.zbb(parcel);
                i(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
