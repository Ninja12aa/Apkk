package io.sentry.android.replay;

import io.sentry.android.core.H;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class RootViewsSpy implements Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f9507H = new AtomicBoolean(false);

    /* renamed from: L, reason: collision with root package name */
    public final AutoClosableReentrantLock f9508L = new Object();

    /* renamed from: M, reason: collision with root package name */
    public final H f9509M = new H(1, this);

    /* renamed from: Q, reason: collision with root package name */
    public final q f9510Q = new q(this);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9507H.set(true);
        this.f9509M.clear();
    }
}
