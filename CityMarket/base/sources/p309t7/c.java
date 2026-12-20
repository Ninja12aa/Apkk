package p309t7;

import android.os.Bundle;
import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p293s7.f;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f36184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f36186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f36187d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CountDownLatch f36188e;

    public c(@NonNull e eVar, int i10, TimeUnit timeUnit) {
        this.f36184a = eVar;
        this.f36185b = i10;
        this.f36186c = timeUnit;
    }

    @Override // p309t7.b
    public final void b(@NonNull Bundle bundle, @NonNull String str) {
        CountDownLatch countDownLatch = this.f36188e;
        if (countDownLatch != null && Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str)) {
            countDownLatch.countDown();
        }
    }

    @Override // p309t7.a
    public final void g(Bundle bundle) {
        synchronized (this.f36187d) {
            try {
                f fVar = f.f35828b;
                fVar.f("Logging event _ae to Firebase Analytics with params " + bundle);
                this.f36188e = new CountDownLatch(1);
                this.f36184a.g(bundle);
                fVar.f("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f36188e.await(this.f36185b, this.f36186c)) {
                        fVar.f("App exception callback received from Analytics listener.");
                    } else {
                        fVar.g("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    f.f35828b.c("Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.f36188e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
