package q2;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import p2.C1541c;
import t2.InterfaceC1708d;
import t2.InterfaceC1718n;
import u2.w;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1563g extends AbstractC1565i {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f12431k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ GoogleSignInOptions f12432l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1563g(w wVar, Context context, GoogleSignInOptions googleSignInOptions) {
        super(wVar);
        this.f12431k = context;
        this.f12432l = googleSignInOptions;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ InterfaceC1718n c(Status status) {
        return new C1541c(null, status);
    }

    @Override // q2.AbstractC1565i
    public final void g(InterfaceC1708d interfaceC1708d) {
        m mVar = (m) ((C1561e) interfaceC1708d).q();
        BinderC1562f binderC1562f = new BinderC1562f(0, this);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(mVar.f1416g);
        int i6 = H2.d.f1419a;
        obtain.writeStrongBinder(binderC1562f);
        GoogleSignInOptions googleSignInOptions = this.f12432l;
        if (googleSignInOptions == null) {
            obtain.writeInt(0);
        } else {
            obtain.writeInt(1);
            googleSignInOptions.writeToParcel(obtain, 0);
        }
        mVar.f(obtain, 101);
    }
}
