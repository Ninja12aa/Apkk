package o3;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import n3.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* renamed from: a, reason: collision with root package name */
    private final c f14020a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14021b;

    /* renamed from: c, reason: collision with root package name */
    private final TimeUnit f14022c;

    /* renamed from: e, reason: collision with root package name */
    private CountDownLatch f14024e;

    /* renamed from: d, reason: collision with root package name */
    private final Object f14023d = new Object();

    /* renamed from: f, reason: collision with root package name */
    private boolean f14025f = false;

    public a(c cVar, int i6, TimeUnit timeUnit) {
        this.f14020a = cVar;
        this.f14021b = i6;
        this.f14022c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String str, Bundle bundle) {
        synchronized (this.f14023d) {
            try {
                e.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f14024e = new CountDownLatch(1);
                this.f14025f = false;
                this.f14020a.a(str, bundle);
                e.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f14024e.await(this.f14021b, this.f14022c)) {
                        this.f14025f = true;
                        e.f().i("App exception callback received from Analytics listener.");
                    } else {
                        e.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    e.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f14024e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f14024e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
