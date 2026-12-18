package o3;

import android.os.Bundle;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import n3.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements AnalyticsEventReceiver, AnalyticsEventLogger {

    /* renamed from: a, reason: collision with root package name */
    private final c f14017a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14018b;

    /* renamed from: c, reason: collision with root package name */
    private final TimeUnit f14019c;

    /* renamed from: e, reason: collision with root package name */
    private CountDownLatch f14021e;

    /* renamed from: d, reason: collision with root package name */
    private final Object f14020d = new Object();

    /* renamed from: f, reason: collision with root package name */
    private boolean f14022f = false;

    public a(c cVar, int i6, TimeUnit timeUnit) {
        this.f14017a = cVar;
        this.f14018b = i6;
        this.f14019c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventLogger
    public void a(String str, Bundle bundle) {
        synchronized (this.f14020d) {
            try {
                e.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f14021e = new CountDownLatch(1);
                this.f14022f = false;
                this.f14017a.a(str, bundle);
                e.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f14021e.await(this.f14018b, this.f14019c)) {
                        this.f14022f = true;
                        e.f().i("App exception callback received from Analytics listener.");
                    } else {
                        e.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    e.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f14021e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f14021e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
