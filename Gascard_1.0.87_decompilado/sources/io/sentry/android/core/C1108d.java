package io.sentry.android.core;

import f5.C0984g;
import io.sentry.ITransaction;
import io.sentry.Instrumenter;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.j1;
import io.sentry.n1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1108d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityLifecycleIntegration f9099a;

    public /* synthetic */ C1108d(ActivityLifecycleIntegration activityLifecycleIntegration) {
        this.f9099a = activityLifecycleIntegration;
    }

    public V0.a a() {
        SentryAndroidOptions sentryAndroidOptions;
        TimeSpan timeSpan;
        ActivityLifecycleIntegration activityLifecycleIntegration = this.f9099a;
        if (activityLifecycleIntegration.f8828M != null && (sentryAndroidOptions = activityLifecycleIntegration.f8829Q) != null && activityLifecycleIntegration.f8830X && sentryAndroidOptions.isEnableStandaloneAppStartTracing()) {
            io.sentry.android.core.performance.g c6 = io.sentry.android.core.performance.g.c();
            if (c6.f9373Q.e()) {
                timeSpan = c6.f9373Q;
            } else {
                timeSpan = c6.f9374X;
            }
            j1 c7 = timeSpan.c();
            if (c7 != null) {
                TracesSamplingDecision tracesSamplingDecision = c6.f9380d0;
                c6.f9380d0 = null;
                ITransaction a6 = activityLifecycleIntegration.a(c7, tracesSamplingDecision, true);
                C0984g c0984g = new C0984g(1);
                c0984g.f7544d = "auto.ui.activity";
                AbstractC1122k.f9307a.getClass();
                return new V0.a(a6, 26, a6.c("app.start.extended", "Extended App Start", new n1(), Instrumenter.SENTRY, c0984g));
            }
        }
        return null;
    }
}
