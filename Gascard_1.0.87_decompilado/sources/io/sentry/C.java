package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C {

    /* renamed from: i, reason: collision with root package name */
    public static volatile C f8479i;

    /* renamed from: a, reason: collision with root package name */
    public final long f8480a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f8481b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f8482c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f8483d;

    /* renamed from: e, reason: collision with root package name */
    public final A f8484e;

    /* renamed from: f, reason: collision with root package name */
    public final ThreadPoolExecutor f8485f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f8477g = TimeUnit.HOURS.toMillis(5);

    /* renamed from: h, reason: collision with root package name */
    public static final long f8478h = TimeUnit.SECONDS.toMillis(1);
    public static final AutoClosableReentrantLock j = new Object();

    public C() {
        A a6 = new A(0);
        this.f8483d = new AtomicBoolean(false);
        this.f8480a = f8477g;
        this.f8484e = a6;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new U4.a(1));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f8485f = threadPoolExecutor;
        a();
    }

    public final void a() {
        try {
            this.f8485f.submit(new B(0, this)).get(f8478h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f8482c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            this.f8482c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        }
    }
}
