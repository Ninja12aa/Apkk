package E2;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import i3.C1452a;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import u.o0;

/* loaded from: classes.dex */
public final class z extends i3.c implements D2.h, D2.i {

    /* renamed from: k, reason: collision with root package name */
    public static final H2.d f1409k = h3.b.f9906a;

    /* renamed from: d, reason: collision with root package name */
    public final Context f1410d;

    /* renamed from: e, reason: collision with root package name */
    public final R2.f f1411e;

    /* renamed from: f, reason: collision with root package name */
    public final H2.d f1412f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f1413g;

    /* renamed from: h, reason: collision with root package name */
    public final o0 f1414h;

    /* renamed from: i, reason: collision with root package name */
    public C1452a f1415i;
    public p j;

    public z(Context context, R2.f fVar, o0 o0Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.f1410d = context;
        this.f1411e = fVar;
        this.f1414h = o0Var;
        this.f1413g = (Set) o0Var.f12061a;
        this.f1412f = f1409k;
    }

    @Override // D2.h
    public final void d(int i5) {
        p pVar = this.j;
        n nVar = (n) ((C0123d) pVar.f1384f).j.get((C0120a) pVar.f1381c);
        if (nVar != null) {
            if (nVar.f1372k) {
                nVar.n(new C2.b(17, null, null));
            } else {
                nVar.d(i5);
            }
        }
    }

    @Override // D2.i
    public final void e(C2.b bVar) {
        this.j.e(bVar);
    }

    @Override // D2.h
    public final void f() {
        GoogleSignInAccount googleSignInAccount;
        C1452a c1452a = this.f1415i;
        c1452a.getClass();
        try {
            c1452a.f9997B.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = c1452a.f1535c;
                ReentrantLock reentrantLock = A2.a.f26c;
                F2.C.h(context);
                ReentrantLock reentrantLock2 = A2.a.f26c;
                reentrantLock2.lock();
                try {
                    if (A2.a.f27d == null) {
                        A2.a.f27d = new A2.a(context.getApplicationContext());
                    }
                    A2.a aVar = A2.a.f27d;
                    reentrantLock2.unlock();
                    String a3 = aVar.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(a3)) {
                        StringBuilder sb = new StringBuilder(20 + String.valueOf(a3).length());
                        sb.append("googleSignInAccount:");
                        sb.append(a3);
                        String a6 = aVar.a(sb.toString());
                        if (a6 != null) {
                            try {
                                googleSignInAccount = GoogleSignInAccount.a(a6);
                            } catch (JSONException unused) {
                            }
                            Integer num = c1452a.f9999D;
                            F2.C.h(num);
                            F2.v vVar = new F2.v(2, account, num.intValue(), googleSignInAccount);
                            i3.d dVar = (i3.d) c1452a.n();
                            i3.f fVar = new i3.f(1, vVar);
                            Parcel obtain = Parcel.obtain();
                            obtain.writeInterfaceToken(dVar.f2991e);
                            R2.c.b(obtain, fVar);
                            R2.c.c(obtain, this);
                            dVar.d(obtain, 12);
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            }
            googleSignInAccount = null;
            Integer num2 = c1452a.f9999D;
            F2.C.h(num2);
            F2.v vVar2 = new F2.v(2, account, num2.intValue(), googleSignInAccount);
            i3.d dVar2 = (i3.d) c1452a.n();
            i3.f fVar2 = new i3.f(1, vVar2);
            Parcel obtain2 = Parcel.obtain();
            obtain2.writeInterfaceToken(dVar2.f2991e);
            R2.c.b(obtain2, fVar2);
            R2.c.c(obtain2, this);
            dVar2.d(obtain2, 12);
        } catch (RemoteException e6) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f1411e.post(new H.k(this, new i3.g(1, new C2.b(8, null, null), null)));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e6);
            }
        }
    }
}
