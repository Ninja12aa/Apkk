package io.sentry.cache;

import io.sentry.IOptionsObserver;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements IOptionsObserver {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f9822a;

    public d(SentryAndroidOptions sentryAndroidOptions) {
        this.f9822a = sentryAndroidOptions;
    }

    @Override // io.sentry.IOptionsObserver
    public final void a(Map map) {
        i("tags.json", map);
    }

    @Override // io.sentry.IOptionsObserver
    public final void b(String str) {
        if (str == null) {
            h("environment.json");
        } else {
            i("environment.json", str);
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void c(String str) {
        if (str == null) {
            h("proguard-uuid.json");
        } else {
            i("proguard-uuid.json", str);
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void d(SdkVersion sdkVersion) {
        if (sdkVersion == null) {
            h("sdk-version.json");
        } else {
            i("sdk-version.json", sdkVersion);
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void e(String str) {
        if (str == null) {
            h("release.json");
        } else {
            i("release.json", str);
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void f(String str) {
        if (str == null) {
            h("dist.json");
        } else {
            i("dist.json", str);
        }
    }

    @Override // io.sentry.IOptionsObserver
    public final void g(Double d6) {
        if (d6 == null) {
            h("replay-error-sample-rate.json");
        } else {
            i("replay-error-sample-rate.json", d6.toString());
        }
    }

    public final void h(String str) {
        b.a(this.f9822a, ".options-cache", str);
    }

    public final void i(String str, Object obj) {
        b.d(this.f9822a, obj, ".options-cache", str);
    }
}
