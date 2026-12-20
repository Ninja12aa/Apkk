package S5;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1693i7;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.RunnableC1625e7;
import com.google.android.gms.internal.measurement.RunnableC1642f7;
import com.google.android.gms.internal.measurement.RunnableC1659g7;
import com.google.android.gms.internal.measurement.RunnableC1676h7;
import com.google.android.gms.internal.measurement.RunnableC1709j7;
import com.google.android.gms.internal.measurement.RunnableC1726k7;
import com.google.android.gms.internal.measurement.V6;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E4 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R4 f6824a;

    public E4(R4 r10) {
        Objects.requireNonNull(r10);
        this.f6824a = r10;
    }

    public final void a(com.google.android.gms.internal.measurement.B5 b10, Bundle bundle) {
        Uri uri;
        R4 r10 = this.f6824a;
        try {
            try {
                C1178s3 c1178s3 = r10.f7124a;
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7003n.a("onActivityCreated");
                Intent intent = b10.f17296c;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                        uri = null;
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        C1178s3.k(c1178s3.f7583i);
                        String str = z6.o0(intent) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter("referrer");
                        boolean z10 = bundle == null;
                        V6 v10 = c1178s3.f7581g;
                        C1178s3.m(v10);
                        v10.q(new D4(this, z10, uri, str, queryParameter));
                    }
                }
            } catch (RuntimeException e10) {
                N2 n11 = r10.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6995f.b(e10, "Throwable caught in onActivityCreated");
            }
        } finally {
            C1693i7 c1693i7 = r10.f7124a.f7586l;
            C1178s3.l(c1693i7);
            c1693i7.q(b10, bundle);
        }
    }

    public final void b(com.google.android.gms.internal.measurement.B5 b10) {
        C1693i7 c1693i7 = this.f6824a.f7124a.f7586l;
        C1178s3.l(c1693i7);
        synchronized (c1693i7.f18075l) {
            try {
                if (Objects.equals(c1693i7.f18070g, b10)) {
                    c1693i7.f18070g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c1693i7.f7124a.f7578d.u()) {
            c1693i7.f18069f.remove(Integer.valueOf(b10.f17294a));
        }
    }

    public final void c(com.google.android.gms.internal.measurement.B5 b10) {
        C1178s3 c1178s3 = this.f6824a.f7124a;
        C1693i7 c1693i7 = c1178s3.f7586l;
        C1178s3.l(c1693i7);
        synchronized (c1693i7.f18075l) {
            c1693i7.f18074k = false;
            c1693i7.f18071h = true;
        }
        C1178s3 c1178s4 = c1693i7.f7124a;
        c1178s4.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c1178s4.f7578d.u()) {
            C1574b7 c1574b7M = c1693i7.m(b10);
            c1693i7.f18067d = c1693i7.f18066c;
            c1693i7.f18066c = null;
            V6 v10 = c1178s4.f7581g;
            C1178s3.m(v10);
            v10.q(new RunnableC1659g7(c1693i7, c1574b7M, jElapsedRealtime));
        } else {
            c1693i7.f18066c = null;
            V6 v11 = c1178s4.f7581g;
            C1178s3.m(v11);
            v11.q(new RunnableC1642f7(c1693i7, jElapsedRealtime));
        }
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        C1178s3 c1178s5 = c1743l7.f7124a;
        c1178s5.f7585k.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        V6 v12 = c1178s5.f7581g;
        C1178s3.m(v12);
        v12.q(new RunnableC1726k7(c1743l7, jElapsedRealtime2));
    }

    public final void d(com.google.android.gms.internal.measurement.B5 b10) {
        C1178s3 c1178s3 = this.f6824a.f7124a;
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        C1178s3 c1178s4 = c1743l7.f7124a;
        c1178s4.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        V6 v10 = c1178s4.f7581g;
        C1178s3.m(v10);
        v10.q(new RunnableC1709j7(c1743l7, jElapsedRealtime));
        C1693i7 c1693i7 = c1178s3.f7586l;
        C1178s3.l(c1693i7);
        Object obj = c1693i7.f18075l;
        synchronized (obj) {
            try {
                c1693i7.f18074k = true;
                if (!Objects.equals(b10, c1693i7.f18070g)) {
                    synchronized (obj) {
                        c1693i7.f18070g = b10;
                        c1693i7.f18071h = false;
                        C1178s3 c1178s5 = c1693i7.f7124a;
                        if (c1178s5.f7578d.u()) {
                            c1693i7.f18072i = null;
                            V6 v11 = c1178s5.f7581g;
                            C1178s3.m(v11);
                            v11.q(new RunnableC1676h7(c1693i7));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C1178s3 c1178s6 = c1693i7.f7124a;
        if (!c1178s6.f7578d.u()) {
            c1693i7.f18066c = c1693i7.f18072i;
            V6 v12 = c1178s6.f7581g;
            C1178s3.m(v12);
            v12.q(new RunnableC1625e7(c1693i7));
            return;
        }
        c1693i7.k(b10.f17295b, c1693i7.m(b10), false);
        E0 e10 = c1693i7.f7124a.f7588n;
        C1178s3.j(e10);
        C1178s3 c1178s7 = e10.f7124a;
        c1178s7.f7585k.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        V6 v13 = c1178s7.f7581g;
        C1178s3.m(v13);
        v13.q(new RunnableC1063d0(e10, jElapsedRealtime2));
    }

    public final void e(com.google.android.gms.internal.measurement.B5 b10, Bundle bundle) {
        C1574b7 c1574b7;
        C1693i7 c1693i7 = this.f6824a.f7124a.f7586l;
        C1178s3.l(c1693i7);
        if (!c1693i7.f7124a.f7578d.u() || bundle == null || (c1574b7 = (C1574b7) c1693i7.f18069f.get(Integer.valueOf(b10.f17294a))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", c1574b7.f17903c);
        bundle2.putString(Constants.NAME, c1574b7.f17901a);
        bundle2.putString("referrer_name", c1574b7.f17902b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        a(com.google.android.gms.internal.measurement.B5.t(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        b(com.google.android.gms.internal.measurement.B5.t(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        c(com.google.android.gms.internal.measurement.B5.t(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        d(com.google.android.gms.internal.measurement.B5.t(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        e(com.google.android.gms.internal.measurement.B5.t(activity), bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
