package qa;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
final class l {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f33050b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static l f33051c;

    /* renamed from: a, reason: collision with root package name */
    private ThreadPoolExecutor f33052a;

    private l() {
        try {
            this.f33052a = new ThreadPoolExecutor(10, 10, 60000L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(256), new ThreadPoolExecutor.DiscardPolicy());
        } catch (Exception unused) {
        }
    }

    static l a() {
        l lVar;
        synchronized (f33050b) {
            try {
                if (f33051c == null) {
                    f33051c = new l();
                }
                lVar = f33051c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    void b(k kVar) {
        this.f33052a.execute(kVar);
    }
}
