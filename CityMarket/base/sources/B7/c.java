package B7;

import U4.i;
import U4.k;
import W5.C1246k;
import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.google.android.datatransport.Priority;
import com.google.firebase.crashlytics.internal.common.E;
import com.google.firebase.crashlytics.internal.common.S;
import com.google.firebase.crashlytics.internal.common.b0;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.settings.d;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p293s7.f;

/* JADX INFO: compiled from: ReportQueue.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i<CrashlyticsReport> f500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final S f501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f503k;

    /* JADX INFO: compiled from: ReportQueue.java */
    public final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1246k<E> f505b;

        private b(E e10, C1246k<E> c1246k) {
            this.f504a = e10;
            this.f505b = c1246k;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1246k<E> c1246k = this.f505b;
            c cVar = c.this;
            E e10 = this.f504a;
            cVar.b(e10, c1246k);
            cVar.f501i.f21539b.set(0);
            double dMin = Math.min(3600000.0d, Math.pow(cVar.f494b, cVar.a()) * (60000.0d / cVar.f493a));
            f.f35828b.b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + e10.c(), null);
            try {
                Thread.sleep((long) dMin);
            } catch (InterruptedException unused) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public c(double d10, double d11, long j10, i<CrashlyticsReport> iVar, S s10) {
        this.f493a = d10;
        this.f494b = d11;
        this.f495c = j10;
        this.f500h = iVar;
        this.f501i = s10;
        this.f496d = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.f497e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f498f = arrayBlockingQueue;
        this.f499g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f502j = 0;
        this.f503k = 0L;
    }

    public c(i<CrashlyticsReport> iVar, d dVar, S s10) {
        this(dVar.f22069d, dVar.f22070e, 1000 * ((long) dVar.f22071f), iVar, s10);
    }

    public final int a() {
        if (this.f503k == 0) {
            this.f503k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f503k) / this.f495c);
        int iMin = this.f498f.size() == this.f497e ? Math.min(100, this.f502j + iCurrentTimeMillis) : Math.max(0, this.f502j - iCurrentTimeMillis);
        if (this.f502j != iMin) {
            this.f502j = iMin;
            this.f503k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(final E e10, final C1246k<E> c1246k) {
        f.f35828b.b("Sending report through Google DataTransport: " + e10.c(), null);
        final boolean z10 = SystemClock.elapsedRealtime() - this.f496d < 2000;
        this.f500h.a(new U4.a(null, e10.a(), Priority.HIGHEST, null, null), new k() { // from class: B7.b
            @Override // U4.k
            public final void e(Exception exc) throws Throwable {
                c cVar = this.f489a;
                cVar.getClass();
                C1246k c1246k2 = c1246k;
                if (exc != null) {
                    c1246k2.c(exc);
                    return;
                }
                if (z10) {
                    boolean z11 = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new A3.f(2, cVar, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = b0.f21568a;
                    boolean z12 = false;
                    try {
                        long nanos = timeUnit.toNanos(2L);
                        long jNanoTime = System.nanoTime() + nanos;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (Throwable th) {
                                    th = th;
                                    if (z11) {
                                        Thread.currentThread().interrupt();
                                    }
                                    throw th;
                                }
                            } catch (InterruptedException unused) {
                                nanos = jNanoTime - System.nanoTime();
                                z12 = true;
                            }
                        }
                        if (z12) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z11 = z12;
                    }
                }
                c1246k2.d(e10);
            }
        });
    }
}
