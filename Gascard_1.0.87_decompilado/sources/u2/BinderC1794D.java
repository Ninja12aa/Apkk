package u2;

import O2.RunnableC0225h0;
import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;
import q2.C1558b;
import t2.InterfaceC1712h;
import t2.InterfaceC1713i;
import u.f0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1794D extends Z2.c implements InterfaceC1712h, InterfaceC1713i {

    /* renamed from: m, reason: collision with root package name */
    public static final A2.g f13486m = Y2.b.f5283a;

    /* renamed from: f, reason: collision with root package name */
    public final Context f13487f;

    /* renamed from: g, reason: collision with root package name */
    public final Handler f13488g;

    /* renamed from: h, reason: collision with root package name */
    public final A2.g f13489h;

    /* renamed from: i, reason: collision with root package name */
    public final Set f13490i;
    public final f0 j;

    /* renamed from: k, reason: collision with root package name */
    public Z2.a f13491k;

    /* renamed from: l, reason: collision with root package name */
    public v f13492l;

    public BinderC1794D(Context context, I2.e eVar, f0 f0Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 1);
        this.f13487f = context;
        this.f13488g = eVar;
        this.j = f0Var;
        this.f13490i = (Set) f0Var.f13239H;
        this.f13489h = f13486m;
    }

    @Override // t2.InterfaceC1712h
    public final void c(int i6) {
        v vVar = this.f13492l;
        t tVar = (t) vVar.f13574f.j.get(vVar.f13570b);
        if (tVar != null) {
            if (tVar.f13562m) {
                tVar.p(new s2.b(17, null, null));
            } else {
                tVar.c(i6);
            }
        }
    }

    @Override // t2.InterfaceC1712h
    public final void f() {
        GoogleSignInAccount googleSignInAccount;
        Z2.a aVar = this.f13491k;
        aVar.getClass();
        try {
            aVar.f5336z.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = C1558b.a(aVar.f13761c).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = aVar.f5334B;
            v2.v.g(num);
            v2.r rVar = new v2.r(2, account, num.intValue(), googleSignInAccount);
            Z2.d dVar = (Z2.d) aVar.q();
            Z2.f fVar = new Z2.f(1, rVar);
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(dVar.f1416g);
            I2.a.c(obtain, fVar);
            obtain.writeStrongBinder(this);
            dVar.c(obtain, 12);
        } catch (RemoteException e5) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f13488g.post(new RunnableC0225h0(this, new Z2.g(1, new s2.b(8, null, null), null), 11, false));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e5);
            }
        }
    }

    @Override // t2.InterfaceC1713i
    public final void k(s2.b bVar) {
        this.f13492l.b(bVar);
    }
}
