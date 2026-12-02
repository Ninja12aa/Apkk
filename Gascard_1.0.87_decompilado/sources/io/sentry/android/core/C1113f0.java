package io.sentry.android.core;

import io.sentry.Breadcrumb;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1113f0 implements G {

    /* renamed from: L, reason: collision with root package name */
    public final long f9116L;

    /* renamed from: M, reason: collision with root package name */
    public Future f9117M;

    /* renamed from: X, reason: collision with root package name */
    public final IScopes f9119X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f9120Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f9121Z;

    /* renamed from: H, reason: collision with root package name */
    public final AtomicLong f9115H = new AtomicLong(0);

    /* renamed from: Q, reason: collision with root package name */
    public final AutoClosableReentrantLock f9118Q = new Object();

    /* renamed from: a0, reason: collision with root package name */
    public final io.sentry.transport.d f9122a0 = io.sentry.transport.d.f10359H;

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1113f0(IScopes iScopes, long j, boolean z3, boolean z4) {
        this.f9116L = j;
        this.f9120Y = z3;
        this.f9121Z = z4;
        this.f9119X = iScopes;
    }

    public final void a(String str) {
        if (this.f9121Z) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.setType("navigation");
            breadcrumb.setData("state", str);
            breadcrumb.setCategory("app.lifecycle");
            breadcrumb.setLevel(SentryLevel.INFO);
            this.f9119X.addBreadcrumb(breadcrumb);
        }
    }

    @Override // io.sentry.android.core.G
    public final void b() {
        boolean z3;
        c();
        this.f9122a0.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Z z4 = new Z(2, this);
        IScopes iScopes = this.f9119X;
        iScopes.configureScope(z4);
        AtomicLong atomicLong = this.f9115H;
        long j = atomicLong.get();
        if (j != 0 && j + this.f9116L > currentTimeMillis) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3 && this.f9120Y) {
            iScopes.startSession();
        }
        iScopes.getOptions().getReplayController().onAppForegrounded(z3);
        atomicLong.set(currentTimeMillis);
        a("foreground");
    }

    public final void c() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9118Q;
        autoClosableReentrantLock.a();
        try {
            Future future = this.f9117M;
            if (future != null) {
                future.cancel(false);
                this.f9117M = null;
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

    @Override // io.sentry.android.core.G
    public final void o() {
        this.f9122a0.getClass();
        this.f9115H.set(System.currentTimeMillis());
        IScopes iScopes = this.f9119X;
        iScopes.getOptions().getReplayController().onAppBackgrounded();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9118Q;
        autoClosableReentrantLock.a();
        try {
            c();
            androidx.lifecycle.G g6 = new androidx.lifecycle.G(13, this);
            try {
                this.f9117M = iScopes.getOptions().getTimerExecutorService().b(g6, this.f9116L);
            } catch (Throwable th) {
                iScopes.getOptions().getLogger().E(SentryLevel.WARNING, "Failed to schedule end of session. Ending it now.", th);
                g6.run();
            }
            autoClosableReentrantLock.close();
            a("background");
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
