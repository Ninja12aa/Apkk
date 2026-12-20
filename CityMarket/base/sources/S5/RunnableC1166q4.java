package S5;

import android.os.Bundle;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1166q4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f7537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7538b;

    public RunnableC1166q4(R4 r10, Bundle bundle) {
        this.f7537a = bundle;
        Objects.requireNonNull(r10);
        this.f7538b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R4 r10 = this.f7538b;
        r10.g();
        r10.h();
        Bundle bundle = this.f7537a;
        C3247p.h(bundle);
        String string = bundle.getString(Constants.NAME);
        C3247p.e(string);
        C1178s3 c1178s3 = r10.f7124a;
        if (!c1178s3.g()) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        u6 u6Var = new u6(string, 0L, null, "");
        try {
            z6 z6Var = c1178s3.f7583i;
            C1178s3.k(z6Var);
            C cQ = z6Var.Q(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), 0L, true, r10.H());
            if (c1178s3.f7578d.q(null, C1198v2.f7699S0)) {
                r10.H().c();
            }
            c1178s3.q().B(new C1102i(bundle.getString(HiAnalyticsConstant.BI_KEY_APP_ID), "", u6Var, bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), cQ));
        } catch (IllegalArgumentException unused) {
        }
    }
}
