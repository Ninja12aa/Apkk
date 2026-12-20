package p259q5;

import U5.l;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.Objects;
import p227o5.C3125b;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;
import p275r5.N;
import p275r5.p0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J extends V {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N f34943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f34944c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k10, U u10, N n10, l lVar) {
        super(u10);
        this.f34943b = n10;
        this.f34944c = lVar;
        Objects.requireNonNull(k10);
    }

    @Override // p259q5.V
    public final void a() {
        InterfaceC3242k p0Var;
        N n10 = this.f34943b;
        if (n10.n(0)) {
            l lVar = this.f34944c;
            C3125b c3125b = lVar.f8329b;
            if (!c3125b.v()) {
                if (!n10.f34965l || c3125b.t()) {
                    n10.l(c3125b);
                    return;
                } else {
                    n10.k();
                    n10.h();
                    return;
                }
            }
            N n11 = lVar.f8330c;
            C3247p.h(n11);
            C3125b c3125b2 = n11.f35496c;
            if (!c3125b2.v()) {
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c3125b2)), new Exception());
                n10.l(c3125b2);
                return;
            }
            n10.f34967n = true;
            IBinder iBinder = n11.f35495b;
            if (iBinder == null) {
                p0Var = null;
            } else {
                int i10 = InterfaceC3242k.a.f35604e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                p0Var = iInterfaceQueryLocalInterface instanceof InterfaceC3242k ? (InterfaceC3242k) iInterfaceQueryLocalInterface : new p0(iBinder);
            }
            C3247p.h(p0Var);
            n10.f34968o = p0Var;
            n10.f34969p = n11.f35497d;
            n10.f34970q = n11.f35498e;
            n10.h();
        }
    }
}
