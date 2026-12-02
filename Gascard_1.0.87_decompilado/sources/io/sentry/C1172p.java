package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1172p implements IScopesStorage {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f9990a = new ThreadLocal();

    @Override // io.sentry.IScopesStorage
    public final ISentryLifecycleToken a(IScopes iScopes) {
        IScopes iScopes2 = get();
        f9990a.set(iScopes);
        return new C1170o(iScopes2);
    }

    @Override // io.sentry.IScopesStorage
    public final void close() {
        f9990a.remove();
    }

    @Override // io.sentry.IScopesStorage
    public final IScopes get() {
        return (IScopes) f9990a.get();
    }
}
