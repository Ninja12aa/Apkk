package p259q5;

import U5.l;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.Objects;
import java.util.Set;
import p227o5.C3125b;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;
import p275r5.N;
import p275r5.p0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f34910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B0 f34911b;

    public A0(B0 b10, l lVar) {
        this.f34910a = lVar;
        Objects.requireNonNull(b10);
        this.f34911b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC3242k p0Var;
        Set<Scope> set;
        B0 b10 = this.f34911b;
        b10.getClass();
        l lVar = this.f34910a;
        C3125b c3125b = lVar.f8329b;
        if (c3125b.v()) {
            N n10 = lVar.f8330c;
            C3247p.h(n10);
            C3125b c3125b2 = n10.f35496c;
            if (!c3125b2.v()) {
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c3125b2)), new Exception());
                b10.f34920k.b(c3125b2);
                b10.f34919j.disconnect();
                return;
            }
            C3196h0 c3196h0 = b10.f34920k;
            IBinder iBinder = n10.f35495b;
            if (iBinder == null) {
                p0Var = null;
            } else {
                int i10 = InterfaceC3242k.a.f35604e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                p0Var = iInterfaceQueryLocalInterface instanceof InterfaceC3242k ? (InterfaceC3242k) iInterfaceQueryLocalInterface : new p0(iBinder);
            }
            c3196h0.getClass();
            if (p0Var == null || (set = b10.f34917h) == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                c3196h0.b(new C3125b(4));
            } else {
                c3196h0.f35122c = p0Var;
                c3196h0.f35123d = set;
                if (c3196h0.f35124e) {
                    c3196h0.f35120a.o(p0Var, set);
                }
            }
        } else {
            b10.f34920k.b(c3125b);
        }
        b10.f34919j.disconnect();
    }
}
