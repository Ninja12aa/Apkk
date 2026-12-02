package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1165l0 implements IScopesStorage {

    /* renamed from: a, reason: collision with root package name */
    public static final C1165l0 f9964a = new Object();

    @Override // io.sentry.IScopesStorage
    public final ISentryLifecycleToken a(IScopes iScopes) {
        return C1163k0.f9961H;
    }

    @Override // io.sentry.IScopesStorage
    public final IScopes get() {
        return C1161j0.f9956b;
    }

    @Override // io.sentry.IScopesStorage
    public final void close() {
    }
}
