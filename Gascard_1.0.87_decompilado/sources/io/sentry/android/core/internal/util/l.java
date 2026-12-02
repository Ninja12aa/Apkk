package io.sentry.android.core.internal.util;

import android.os.Handler;
import android.view.Window;
import io.sentry.SentryLevel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9289H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ SentryFrameMetricsCollector f9290L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Window f9291M;

    public /* synthetic */ l(SentryFrameMetricsCollector sentryFrameMetricsCollector, Window window, int i6) {
        this.f9289H = i6;
        this.f9290L = sentryFrameMetricsCollector;
        this.f9291M = window;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9289H) {
            case 0:
                SentryFrameMetricsCollector sentryFrameMetricsCollector = this.f9290L;
                Window window = this.f9291M;
                if (sentryFrameMetricsCollector.f9231L.add(window)) {
                    try {
                        d dVar = sentryFrameMetricsCollector.f9238b0;
                        m mVar = sentryFrameMetricsCollector.f9239c0;
                        Handler handler = sentryFrameMetricsCollector.f9233Q;
                        dVar.getClass();
                        if (mVar != null) {
                            window.addOnFrameMetricsAvailableListener(mVar, handler);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        sentryFrameMetricsCollector.f9232M.E(SentryLevel.ERROR, "Failed to add frameMetricsAvailableListener", th);
                        return;
                    }
                }
                return;
            default:
                SentryFrameMetricsCollector sentryFrameMetricsCollector2 = this.f9290L;
                Window window2 = this.f9291M;
                int i6 = SentryFrameMetricsCollector.f9229k0;
                try {
                    if (sentryFrameMetricsCollector2.f9231L.remove(window2)) {
                        d dVar2 = sentryFrameMetricsCollector2.f9238b0;
                        m mVar2 = sentryFrameMetricsCollector2.f9239c0;
                        dVar2.getClass();
                        if (mVar2 != null) {
                            window2.removeOnFrameMetricsAvailableListener(mVar2);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    sentryFrameMetricsCollector2.f9232M.E(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", th2);
                    return;
                }
        }
    }
}
