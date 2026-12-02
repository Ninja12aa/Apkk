package io.sentry;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L0 implements SentryDateProvider {

    /* renamed from: a, reason: collision with root package name */
    public final SentryDateProvider f8590a;

    public L0() {
        if (!io.sentry.util.j.f10405a && io.sentry.util.j.f10406b) {
            this.f8590a = new C1146c1(0);
        } else {
            this.f8590a = new C1146c1(1);
        }
    }

    @Override // io.sentry.SentryDateProvider
    public final P0 a() {
        return this.f8590a.a();
    }
}
