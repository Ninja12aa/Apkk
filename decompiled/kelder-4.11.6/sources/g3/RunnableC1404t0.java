package g3;

import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;

/* renamed from: g3.t0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1404t0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9764S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f9765T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f9766U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ long f9767V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f9768W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f9769X;

    public RunnableC1404t0(BinderC1413w0 binderC1413w0, String str, String str2, String str3, long j) {
        this.f9765T = str;
        this.f9766U = str2;
        this.f9768W = str3;
        this.f9767V = j;
        Objects.requireNonNull(binderC1413w0);
        this.f9769X = binderC1413w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9764S) {
            case 0:
                String str = (String) this.f9766U;
                BinderC1413w0 binderC1413w0 = (BinderC1413w0) this.f9769X;
                String str2 = (String) this.f9765T;
                if (str2 != null) {
                    C1352b1 c1352b1 = new C1352b1((String) this.f9768W, str2, this.f9767V);
                    N1 n12 = binderC1413w0.f9794c;
                    n12.k().C();
                    String str3 = n12.f9247y0;
                    if (str3 != null) {
                        str3.equals(str);
                    }
                    n12.f9247y0 = str;
                    n12.f9246x0 = c1352b1;
                    break;
                } else {
                    N1 n13 = binderC1413w0.f9794c;
                    n13.k().C();
                    String str4 = n13.f9247y0;
                    if (str4 == null || str4.equals(str)) {
                        n13.f9247y0 = str;
                        n13.f9246x0 = null;
                        break;
                    }
                }
                break;
            case 1:
                Object obj = this.f9768W;
                ((T0) this.f9769X).N(this.f9767V, obj, (String) this.f9765T, (String) this.f9766U);
                break;
            default:
                Bundle bundle = (Bundle) this.f9765T;
                bundle.remove(FirebaseAnalytics.Param.SCREEN_NAME);
                bundle.remove(FirebaseAnalytics.Param.SCREEN_CLASS);
                C1361e1 c1361e1 = (C1361e1) this.f9769X;
                T1 t12 = ((C1396q0) c1361e1.f2277S).f9716a0;
                C1396q0.g(t12);
                c1361e1.I((C1352b1) this.f9766U, (C1352b1) this.f9768W, this.f9767V, true, t12.M(FirebaseAnalytics.Event.SCREEN_VIEW, bundle, null, false));
                break;
        }
    }

    public RunnableC1404t0(T0 t02, String str, String str2, Object obj, long j) {
        this.f9765T = str;
        this.f9766U = str2;
        this.f9768W = obj;
        this.f9767V = j;
        Objects.requireNonNull(t02);
        this.f9769X = t02;
    }

    public RunnableC1404t0(C1361e1 c1361e1, Bundle bundle, C1352b1 c1352b1, C1352b1 c1352b12, long j) {
        this.f9765T = bundle;
        this.f9766U = c1352b1;
        this.f9768W = c1352b12;
        this.f9767V = j;
        Objects.requireNonNull(c1361e1);
        this.f9769X = c1361e1;
    }
}
