package g3;

import U2.C0184d;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Iterator;
import java.util.Objects;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class N0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9213S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T0 f9214T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Bundle f9215U;

    public N0(T0 t02, Bundle bundle, int i5) {
        this.f9213S = i5;
        switch (i5) {
            case 1:
                this.f9214T = t02;
                this.f9215U = bundle;
                break;
            default:
                this.f9215U = bundle;
                Objects.requireNonNull(t02);
                this.f9214T = t02;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9213S) {
            case 0:
                T0 t02 = this.f9214T;
                t02.C();
                t02.D();
                Bundle bundle = this.f9215U;
                String string = bundle.getString(Constants.NAME);
                String string2 = bundle.getString(FirebaseAnalytics.Param.ORIGIN);
                F2.C.e(string);
                F2.C.e(string2);
                F2.C.h(bundle.get("value"));
                C1396q0 c1396q0 = (C1396q0) t02.f2277S;
                if (!c1396q0.a()) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9403f0.a("Conditional property not set since app measurement is disabled");
                    break;
                } else {
                    Q1 q12 = new Q1(bundle.getLong("triggered_timestamp"), bundle.get("value"), string, string2);
                    try {
                        T1 t12 = c1396q0.f9716a0;
                        C1396q0.g(t12);
                        bundle.getString("app_id");
                        C1406u j02 = t12.j0(bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true);
                        C1396q0.g(t12);
                        bundle.getString("app_id");
                        C1406u j03 = t12.j0(bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true);
                        bundle.getString("app_id");
                        c1396q0.m().V(new C1359e(bundle.getString("app_id"), string2, q12, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), j03, bundle.getLong("trigger_timeout"), j02, bundle.getLong("time_to_live"), t12.j0(bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true)));
                        break;
                    } catch (IllegalArgumentException unused) {
                        return;
                    }
                }
            default:
                T0 t03 = this.f9214T;
                t03.getClass();
                Bundle bundle2 = this.f9215U;
                boolean isEmpty = bundle2.isEmpty();
                C1396q0 c1396q02 = (C1396q0) t03.f2277S;
                if (!isEmpty) {
                    C1366g0 c1366g0 = c1396q02.f9712W;
                    C1396q0.g(c1366g0);
                    Bundle bundle3 = new Bundle(c1366g0.q0.x());
                    Iterator<String> it = bundle2.keySet().iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        C0184d c0184d = t03.f9327n0;
                        C1365g c1365g = c1396q02.f9711V;
                        X x7 = c1396q02.f9713X;
                        T1 t13 = c1396q02.f9716a0;
                        if (hasNext) {
                            String next = it.next();
                            Object obj = bundle2.get(next);
                            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                                C1396q0.g(t13);
                                if (T1.O0(obj)) {
                                    T1.U(c0184d, null, 27, null, null, 0);
                                }
                                C1396q0.i(x7);
                                x7.f9400c0.c(next, "Invalid default event parameter type. Name, value", obj);
                            } else if (T1.g0(next)) {
                                C1396q0.i(x7);
                                x7.f9400c0.b(next, "Invalid default event parameter name. Name");
                            } else if (obj == null) {
                                bundle3.remove(next);
                            } else {
                                C1396q0.g(t13);
                                c1365g.getClass();
                                if (t13.G("param", next, 500, obj)) {
                                    t13.T(bundle3, next, obj);
                                }
                            }
                        } else {
                            C1396q0.g(t13);
                            T1 t14 = ((C1396q0) c1365g.f2277S).f9716a0;
                            C1396q0.g(t14);
                            int i5 = t14.m0(201500000) ? 100 : 25;
                            if (bundle3.size() > i5) {
                                Iterator it2 = new TreeSet(bundle3.keySet()).iterator();
                                int i6 = 0;
                                while (it2.hasNext()) {
                                    String str = (String) it2.next();
                                    i6++;
                                    if (i6 > i5) {
                                        bundle3.remove(str);
                                    }
                                }
                                C1396q0.g(t13);
                                T1.U(c0184d, null, 26, null, null, 0);
                                C1396q0.i(x7);
                                x7.f9400c0.a("Too many default event parameters set. Discarding beyond event parameter limit");
                            }
                            bundle2 = bundle3;
                        }
                    }
                }
                C1366g0 c1366g02 = c1396q02.f9712W;
                C1396q0.g(c1366g02);
                c1366g02.q0.y(bundle2);
                c1396q02.m().H(bundle2);
                break;
        }
    }
}
