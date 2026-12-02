package q2;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import t2.AbstractC1714j;
import t2.InterfaceC1708d;
import t2.InterfaceC1718n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1564h extends AbstractC1565i {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12433k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1564h(AbstractC1714j abstractC1714j, int i6) {
        super(abstractC1714j);
        this.f12433k = i6;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ InterfaceC1718n c(Status status) {
        int i6 = this.f12433k;
        return status;
    }

    @Override // q2.AbstractC1565i
    public final void g(InterfaceC1708d interfaceC1708d) {
        switch (this.f12433k) {
            case 0:
                C1561e c1561e = (C1561e) interfaceC1708d;
                m mVar = (m) c1561e.q();
                BinderC1562f binderC1562f = new BinderC1562f(1, this);
                GoogleSignInOptions googleSignInOptions = c1561e.f12428y;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mVar.f1416g);
                int i6 = H2.d.f1419a;
                obtain.writeStrongBinder(binderC1562f);
                if (googleSignInOptions == null) {
                    obtain.writeInt(0);
                } else {
                    obtain.writeInt(1);
                    googleSignInOptions.writeToParcel(obtain, 0);
                }
                mVar.f(obtain, 102);
                return;
            default:
                C1561e c1561e2 = (C1561e) interfaceC1708d;
                m mVar2 = (m) c1561e2.q();
                BinderC1562f binderC1562f2 = new BinderC1562f(2, this);
                GoogleSignInOptions googleSignInOptions2 = c1561e2.f12428y;
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(mVar2.f1416g);
                int i7 = H2.d.f1419a;
                obtain2.writeStrongBinder(binderC1562f2);
                if (googleSignInOptions2 == null) {
                    obtain2.writeInt(0);
                } else {
                    obtain2.writeInt(1);
                    googleSignInOptions2.writeToParcel(obtain2, 0);
                }
                mVar2.f(obtain2, 103);
                return;
        }
    }
}
