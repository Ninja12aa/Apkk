package io.sentry.backpressure;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.ScopesAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements IBackpressureMonitor, Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9794H;

    /* renamed from: L, reason: collision with root package name */
    public final IScopes f9795L;

    /* renamed from: M, reason: collision with root package name */
    public int f9796M = 0;

    /* renamed from: Q, reason: collision with root package name */
    public volatile Future f9797Q = null;

    /* renamed from: X, reason: collision with root package name */
    public final AutoClosableReentrantLock f9798X = new Object();

    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public a(SentryOptions sentryOptions, ScopesAdapter scopesAdapter) {
        this.f9794H = sentryOptions;
        this.f9795L = scopesAdapter;
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final int a() {
        return this.f9796M;
    }

    public final void b(int i6) {
        ISentryExecutorService executorService = this.f9794H.getExecutorService();
        if (!executorService.isClosed()) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9798X;
            autoClosableReentrantLock.a();
            try {
                try {
                    this.f9797Q = executorService.b(this, i6);
                } catch (RejectedExecutionException e5) {
                    this.f9794H.getLogger().E(SentryLevel.WARNING, "Backpressure monitor reschedule task rejected", e5);
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final void close() {
        Future future = this.f9797Q;
        if (future != null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9798X;
            autoClosableReentrantLock.a();
            try {
                future.cancel(true);
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean isHealthy = this.f9795L.isHealthy();
        SentryOptions sentryOptions = this.f9794H;
        if (isHealthy) {
            if (this.f9796M > 0) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f9796M = 0;
        } else {
            int i6 = this.f9796M;
            if (i6 < 10) {
                this.f9796M = i6 + 1;
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f9796M));
            }
        }
        b(ModuleDescriptor.MODULE_VERSION);
    }

    @Override // io.sentry.backpressure.IBackpressureMonitor
    public final void start() {
        b(500);
    }
}
