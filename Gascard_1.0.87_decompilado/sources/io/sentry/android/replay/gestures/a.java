package io.sentry.android.replay.gestures;

import G5.i;
import android.view.MotionEvent;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.util.d;
import io.sentry.rrweb.RRWebOptionsEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: L, reason: collision with root package name */
    public final SentryOptions f9605L;

    /* renamed from: M, reason: collision with root package name */
    public volatile ReplayIntegration f9606M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SentryOptions sentryOptions, ReplayIntegration replayIntegration, Window.Callback callback) {
        super(callback);
        i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9605L = sentryOptions;
        this.f9606M = replayIntegration;
    }

    @Override // io.sentry.android.replay.util.d, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            i.e("obtainNoHistory(...)", obtainNoHistory);
            try {
                ReplayIntegration replayIntegration = this.f9606M;
                if (replayIntegration != null) {
                    replayIntegration.onTouchEvent(obtainNoHistory);
                }
            } catch (Throwable th) {
                try {
                    this.f9605L.getLogger().E(SentryLevel.ERROR, "Error dispatching touch event", th);
                } finally {
                    obtainNoHistory.recycle();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
