package io.sentry;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1169n0 implements ISentryExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public static final C1169n0 f9983a = new Object();

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // io.sentry.ISentryExecutorService
    public final Future b(Runnable runnable, long j) {
        return new Object();
    }

    @Override // io.sentry.ISentryExecutorService
    public final boolean isClosed() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // io.sentry.ISentryExecutorService
    public final Future submit(Runnable runnable) {
        return new Object();
    }

    @Override // io.sentry.ISentryExecutorService
    public final void a(long j) {
    }
}
