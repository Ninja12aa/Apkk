package G;

import F2.C0137m;
import W2.q;
import X2.M4;
import Y2.T7;
import com.google.android.gms.internal.measurement.C0808d5;
import g3.BinderC1413w0;
import g3.C1351b0;
import g3.C1378k0;
import g3.C1406u;
import g3.N1;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1667a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1668b;

    public /* synthetic */ c(int i5, Object obj) {
        this.f1667a = i5;
        this.f1668b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1667a) {
            case 0:
                ((Runnable) this.f1668b).run();
                return null;
            case 1:
                q qVar = (q) this.f1668b;
                qVar.getClass();
                return C0137m.f1583c.a(qVar.f3605a);
            case 2:
                M4 m42 = (M4) this.f1668b;
                m42.getClass();
                return C0137m.f1583c.a(m42.f3693g);
            case 3:
                T7 t7 = (T7) this.f1668b;
                t7.getClass();
                return C0137m.f1583c.a(t7.f4597g);
            case 4:
                return new C0808d5(((C1378k0) this.f1668b).f9626d0);
            default:
                BinderC1413w0 binderC1413w0 = (BinderC1413w0) this.f1668b;
                binderC1413w0.f9794c.V();
                C1351b0 c1351b0 = binderC1413w0.f9794c.f9225Z;
                N1.T(c1351b0);
                c1351b0.C();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public c(BinderC1413w0 binderC1413w0, C1406u c1406u, String str) {
        this.f1667a = 5;
        Objects.requireNonNull(binderC1413w0);
        this.f1668b = binderC1413w0;
    }
}
