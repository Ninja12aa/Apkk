package S5;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.Q6;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1159p4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f7487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7488b;

    public RunnableC1159p4(R4 r10, Bundle bundle) {
        this.f7487a = bundle;
        Objects.requireNonNull(r10);
        this.f7488b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f7488b;
        r10.g();
        r10.h();
        Bundle bundle = this.f7487a;
        C3247p.h(bundle);
        String string = bundle.getString(Constants.NAME);
        String string2 = bundle.getString("origin");
        C3247p.e(string);
        C3247p.e(string2);
        C3247p.h(bundle.get("value"));
        C1178s3 c1178s3 = r10.f7124a;
        if (!c1178s3.g()) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Conditional property not set since app measurement is disabled");
            return;
        }
        u6 u6Var = new u6(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        z6 z6Var = c1178s3.f7583i;
        C1191u2 c1191u2 = C1198v2.f7699S0;
        C1133m c1133m = c1178s3.f7578d;
        Q6 q6H = c1133m.q(null, c1191u2) ? r10.H() : Q6.f17649a;
        try {
            C1178s3.k(z6Var);
            C cQ = z6Var.Q(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, 0L, true, q6H);
            C cQ2 = z6Var.Q(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, 0L, true, q6H);
            C cQ3 = z6Var.Q(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, 0L, true, q6H);
            if (c1133m.q(null, c1191u2)) {
                r10.H().c();
            }
            c1178s3.q().B(new C1102i(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), string2, u6Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), cQ2, bundle.getLong("trigger_timeout"), cQ, bundle.getLong("time_to_live"), cQ3));
        } catch (IllegalArgumentException unused) {
        }
    }
}
