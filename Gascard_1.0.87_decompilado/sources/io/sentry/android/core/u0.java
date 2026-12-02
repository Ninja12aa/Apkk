package io.sentry.android.core;

import io.sentry.IOptionsObserver;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u0 implements IOptionsObserver {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f9420a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9421b;

    public u0(SentryAndroidOptions sentryAndroidOptions, long j) {
        this.f9420a = sentryAndroidOptions;
        this.f9421b = j;
    }

    @Override // io.sentry.IOptionsObserver
    public final void e(String str) {
        io.sentry.cache.b.d(this.f9420a, Long.toString(this.f9421b), ".options-cache", "app-last-update-time.json");
    }

    @Override // io.sentry.IOptionsObserver
    public final void a(Map map) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void b(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void c(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void d(SdkVersion sdkVersion) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void f(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public final void g(Double d6) {
    }
}
