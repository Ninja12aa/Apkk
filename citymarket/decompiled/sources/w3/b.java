package w3;

import com.genexus.android.websockets.WebSocketClient;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import u3.g0;

/* loaded from: classes.dex */
public class b {

    /* renamed from: b, reason: collision with root package name */
    static b f35427b;

    /* renamed from: a, reason: collision with root package name */
    ThreadPoolExecutor f35428a = null;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.f35430a) {
                g0.f34465j.b("callOfflineReplicator (Sync.Send) from background NOT RUN, already Running ");
                return;
            }
            c.f35430a = true;
            if (g0.f34474s.i(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED).size() > 0) {
                g0.f34465j.b("callOfflineReplicator (Sync.Send) from background ");
                c.c();
            } else {
                g0.f34465j.b("callOfflineReplicator (Sync.Send) from background. No pending events ");
            }
            c.f35430a = false;
        }
    }

    public static b a() {
        if (f35427b == null) {
            f35427b = new b();
        }
        return f35427b;
    }

    private Runnable b() {
        return new a();
    }

    public void c() {
        ThreadPoolExecutor threadPoolExecutor;
        if (this.f35428a == null) {
            threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
            this.f35428a = threadPoolExecutor;
        } else {
            g0.f34465j.b("SynchronizationSendExecutor startProcess queue size " + this.f35428a.getQueue().size() + " active" + this.f35428a.getActiveCount());
            if (this.f35428a.getQueue().size() != 0) {
                return;
            }
            g0.f34465j.b("SynchronizationSendExecutor startProcess add runnable to execute");
            threadPoolExecutor = this.f35428a;
        }
        threadPoolExecutor.execute(b());
    }
}
