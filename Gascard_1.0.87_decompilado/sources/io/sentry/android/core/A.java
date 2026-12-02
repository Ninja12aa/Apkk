package io.sentry.android.core;

import io.sentry.transport.ITransportGate;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A implements ITransportGate {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f8811a;

    public A(SentryAndroidOptions sentryAndroidOptions) {
        this.f8811a = sentryAndroidOptions;
    }

    @Override // io.sentry.transport.ITransportGate
    public final boolean a() {
        int i6 = AbstractC1137z.f9461a[this.f8811a.getConnectionStatusProvider().i().ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return true;
        }
        return false;
    }
}
