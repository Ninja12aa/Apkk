package io.sentry.flutter;

import G5.i;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SafeReplayRecorderCallbacks implements ReplayRecorderCallbacks {

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f9899c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final ReplayRecorderCallbacks f9900a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9901b = f9899c.get();

    public SafeReplayRecorderCallbacks(ReplayRecorderCallbacks replayRecorderCallbacks) {
        this.f9900a = replayRecorderCallbacks;
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayConfigChanged(int i6, int i7, int i8) {
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayConfigChanged(i6, i7, i8);
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayPaused() {
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayPaused();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayReset() {
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayReset();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayResumed() {
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayResumed();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayStarted(String str, boolean z3) {
        i.f("replayId", str);
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayStarted(str, z3);
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }

    @Override // io.sentry.flutter.ReplayRecorderCallbacks
    public final void replayStopped() {
        if (this.f9901b == f9899c.get()) {
            try {
                this.f9900a.replayStopped();
            } catch (Throwable th) {
                Log.w("Sentry", "Replay recorder callback failed", th);
            }
        }
    }
}
