package io.sentry.android.core;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B implements io.sentry.hints.a, io.sentry.hints.l {

    /* renamed from: H, reason: collision with root package name */
    public final boolean f8864H;

    public B(boolean z3) {
        this.f8864H = z3;
    }

    @Override // io.sentry.hints.a
    public final Long a() {
        return null;
    }

    @Override // io.sentry.hints.a
    public final boolean b() {
        return true;
    }

    @Override // io.sentry.hints.a
    public final String d() {
        if (this.f8864H) {
            return "anr_background";
        }
        return "anr_foreground";
    }
}
