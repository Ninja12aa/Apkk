package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class H implements G {

    /* renamed from: a, reason: collision with root package name */
    public final Runtime f8558a = Runtime.getRuntime();

    @Override // io.sentry.G
    public final void a(C1186w0 c1186w0) {
        Runtime runtime = this.f8558a;
        c1186w0.f10456c = runtime.totalMemory() - runtime.freeMemory();
        c1186w0.f10457d = true;
    }

    @Override // io.sentry.G
    public final void b() {
    }
}
