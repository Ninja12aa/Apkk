package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1170o implements ISentryLifecycleToken {

    /* renamed from: H, reason: collision with root package name */
    public final IScopes f9986H;

    public C1170o(IScopes iScopes) {
        this.f9986H = iScopes;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C1172p.f9990a.set(this.f9986H);
    }
}
